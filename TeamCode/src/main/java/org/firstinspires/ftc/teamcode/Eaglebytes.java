package org.firstinspires.ftc.teamcode;


import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;
import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.FORWARD;
import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.REVERSE;

//import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
//import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorImplEx;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import org.firstinspires.ftc.robotcontroller.external.samples.BasicOpMode_Iterative;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@TeleOp
public class Eaglebytes extends OpMode {
    AprilTagProcessor aprilTags;
    DcMotorEx flm; // Front Left Motor
    DcMotorEx frm; // Front Right Motor
    DcMotorEx blm; // Back Left Motor
    DcMotorEx brm; // Back Right Motor
    DcMotorEx intakeMotor;
    DcMotorEx flywheelMotor;
    CRServo leftIntakeServo;
    CRServo rightIntakeServo;
    CRServo windmillServo;

    double leftFrontPower;
    double rightFrontPower;
    double leftBackPower;
    double rightBackPower;

    Limelight3A ll;
    double LYinput;
    double rotate;
    double LXinput;
    double speedMod = 1.0;
    double tx;
    double yaw;
    double ty;
    double ta;
    double intakePower;
    double flyWlMod;
    double proportional = 40;
    double feedForward = 12.5;

    boolean autoDrive = false;
    // LLResult llResult;

    public final int LAUNCHER_TARGET_VELOCITY = 1250; //2678 RPM
    public final int LAUNCHER_MIN_VELOCITY = 1200; //2571 RPM
    double scale = 0.3;

    @Override
    public void init() {
        flm = hardwareMap.get(DcMotorImplEx.class, "flm");
        frm = hardwareMap.get(DcMotorImplEx.class, "frm");
        brm = hardwareMap.get(DcMotorImplEx.class, "brm");
        blm = hardwareMap.get(DcMotorImplEx.class, "blm");
        intakeMotor = hardwareMap.get(DcMotorImplEx.class, "intake");
        flywheelMotor = hardwareMap.get(DcMotorImplEx.class, "shooter");
        windmillServo = hardwareMap.get(CRServo.class, "windMillServo");
        leftIntakeServo = hardwareMap.get(CRServo.class, "leftIntakeServo");
        rightIntakeServo = hardwareMap.get(CRServo.class, "rightIntakeServo");

        flm.setZeroPowerBehavior(BRAKE);
        frm.setZeroPowerBehavior(BRAKE);
        brm.setZeroPowerBehavior(BRAKE);
        blm.setZeroPowerBehavior(BRAKE);
        intakeMotor.setZeroPowerBehavior(BRAKE);

        flywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(proportional, 0, 0, feedForward));

        flyWlMod = 0;

        frm.setDirection(FORWARD);
        flm.setDirection(REVERSE);
        brm.setDirection(REVERSE);
        blm.setDirection(FORWARD);

      /*  ll = hardwareMap.get(Limelight3A.class, "limeLight");
        ll.start();
        ll.pipelineSwitch(1);*/

    }

    @Override
    public void loop() {
        /*
        Inputs -



        Gamepad 1
        Left joystick - forward/back driving, strafing
        Right joystick - rotating robot

        X button toggles autoDrive mode

        dpad up/down - increases and decreases drive speed
        dpad left/right - increases and decreases scale factor for autoDrive


        Gamepad 2
        Left joystick - controls intake from -1 to 1
        dpad left/right - controls flywheel velocity
         */

        //Update the limelight
        //  llResult = ll.getLatestResult();
        /*
        tx = llResult.getTx();
        ty = llResult.getTy();
        ta = llResult.getTa();

         */

        //Updates the positon of the camera relative to the april tag
       /* Pose3D botPose = llResult.getBotpose();
        yaw = botPose.getOrientation().getYaw(AngleUnit.DEGREES);*/
        intakePower = -gamepad1.left_trigger + gamepad1.right_trigger;


        if (gamepad1.xWasPressed()) {
            autoDrive = !autoDrive;
        }

        if (!autoDrive) {
            LYinput = -gamepad1.left_stick_y;
            LXinput = -gamepad1.left_stick_x;
            rotate = gamepad1.right_stick_x;
        }

        if (gamepad1.dpadUpWasPressed()) {
            speedMod += 0.1;
        }
        if (gamepad1.dpadDownWasPressed()) {
            speedMod -= 0.1;
        }
        if (gamepad1.dpadRightWasPressed()) {
            scale += 0.1;
        }
        if (gamepad1.dpadLeftWasPressed()) {
            scale -= 0.1;
        }
        if (gamepad2.dpadUpWasPressed()) {
            proportional += 1;
        }
        if (gamepad2.dpadDownWasPressed()) {
            proportional -= 1;
        }
        if (gamepad2.dpadLeftWasPressed()) {
            feedForward += 0.1;
        }
        if (gamepad2.dpadRightWasPressed()) {
            feedForward -= 0.1;
        }
        //Test github push
        //Test github push and commit 2

       /* if (gamepad2.dpadDownWasPressed()) {
            flyWlMod -= 50;
        }
        if (gamepad2.dpadUpWasPressed()) {
            flyWlMod += 50;


        }
        */

        leftFrontPower = ((LYinput - LXinput - rotate) * speedMod);
        leftBackPower = ((LYinput + LXinput - rotate) * speedMod);
        rightFrontPower = (-(LYinput + LXinput + rotate) * speedMod);
        rightBackPower = (-(LYinput - LXinput + rotate) * speedMod);
        /*
        double max = Math.max(Math.abs(leftFrontPower), Math.abs(rightFrontPower));
        max = Math.max(max, Math.abs(leftBackPower));
        max = Math.max(max, Math.abs(rightBackPower));

        if (max > 1.0) {
            leftFrontPower /= max;
            rightFrontPower /= max;
            leftBackPower /= max;
            rightBackPower /= max;
        }

         */

        flm.setPower(leftFrontPower);
        frm.setPower(rightFrontPower);
        blm.setPower(leftBackPower);
        brm.setPower(rightBackPower);

        intakeMotor.setPower(intakePower);
        leftIntakeServo.setPower(intakePower);
        rightIntakeServo.setPower(-intakePower);

        if (gamepad1.right_bumper) {
            flywheelMotor.setVelocity(LAUNCHER_TARGET_VELOCITY + flyWlMod);
        } else {
            flywheelMotor.setVelocity(0);
            }
        if (gamepad1.right_bumper && flywheelMotor.getVelocity() > LAUNCHER_MIN_VELOCITY) {
            windmillServo.setPower(-1);
            intakePower += 0.5;
        } else {
            windmillServo.setPower(0);
        }

        telemetry.addData("Intake power is", intakePower);

        telemetry.addData("speed", speedMod);


        telemetry.addData("velocity", flywheelMotor.getVelocity());

        telemetry.addData("yaw", yaw);

        telemetry.addData("FlywheelModifier", flyWlMod);

        telemetry.addData("feedForward", feedForward);

        telemetry.addData("proportional", proportional);

        telemetry.update();


    }

}