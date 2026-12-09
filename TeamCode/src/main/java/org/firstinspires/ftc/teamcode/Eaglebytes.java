package org.firstinspires.ftc.teamcode;


import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;
import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.FORWARD;
import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.REVERSE;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorImplEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.limelightvision.LLResult;

@TeleOp
public class Eaglebytes extends OpMode {

    DcMotorEx flm; // Front Left Motor
    DcMotorEx frm; // Front Right MotorB
    DcMotorEx blm; // Back Left Motor
    DcMotorEx brm; // Back Right Motor
    DcMotorEx intakeMotor;
    DcMotorEx flywheelMotor;
    CRServo leftIntakeServo;
    CRServo rightIntakeServo;
    CRServo windmillServo;

    Servo flowerSystem;


    double leftFrontPower;
    double rightFrontPower;
    double leftBackPower;
    double rightBackPower;

    double LYinput;
    double rotate;
    double LXinput;
    double speedMod = 1.0;
    double intakePower;
    double flyWlMod;
    double proportional = 40;
    double feedForward = 12.5;
    double num;
    double rampPosition = 0.41;
    double LAUNCHER_HEIGHT = 15.0; // Example: inches

    boolean ynot = false;
    boolean miscBool = false;


    int num2 = 1;
    int step = 0;

    public final int LAUNCHER_TARGET_VELOCITY = 1300;
    public final int LAUNCHER_MIN_VELOCITY = 1275;

  /*  private Limelight3A limelight;

    // Measurements (example values)
    double CAMERA_HEIGHT = 20.0; // inches
    double TARGET_HEIGHT = 60.0; // inches
    double CAMERA_ANGLE = 25.0;  // degrees

    public double getDistance() {

        LLResult result = limelight.getLatestResult();

        if (result == null || !result.isValid()) {
            return -1;
        }

        double ty = result.getTy();

        double angle = Math.toRadians(CAMERA_ANGLE + ty);

        double heightDifference = TARGET_HEIGHT - CAMERA_HEIGHT;

        return heightDifference / Math.tan(angle);
    }

    public double calculateVelocity(
            double distance,
            double heightDifference,
            double angle) {

        double g = 9.81;

        double numerator = g * distance * distance;

        double denominator = 2 * Math.pow(Math.cos(angle), 2)
                * (distance * Math.tan(angle) - heightDifference);

                if (denominator <= 0) {
        return -1;
    }

        return Math.sqrt(numerator / denominator);
    }
    */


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
        flowerSystem = hardwareMap.get(Servo.class,"flowerIntake");
       // limelight = hardwareMap.get(Limelight3A.class, "limelight");
        //limelight.start();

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
        blm.setDirection(REVERSE);



    }
    @Override
    public void start() {
        flowerSystem.setPosition(rampPosition);
    }

    @Override
    public void loop() {

       // double distance = getDistance();


       /* if (distance > 0) {

            // Convert inches to meters
    double distanceMeters = distance * 0.0254;

    double heightDifferenceMeters =
            (TARGET_HEIGHT - LAUNCHER_HEIGHT) * 0.0254;

    double requiredVelocity = calculateVelocity(
            distanceMeters,
            heightDifferenceMeters,
            Math.toRadians(LAUNCH_ANGLE)
    );

    telemetry.addData("Distance (in)", distance);
    telemetry.addData("Required Velocity (m/s)", requiredVelocity);

} else {
    telemetry.addData("Limelight", "Target not detected");
        } */

        intakePower = -gamepad2.left_trigger + gamepad2.right_trigger;

        LYinput = -gamepad1.left_stick_y;
        LXinput = -gamepad1.left_stick_x;
        rotate = -gamepad1.right_stick_x;

        if (gamepad1.dpadUpWasPressed()) {
            speedMod += 0.1;
        }
        if (gamepad1.dpadDownWasPressed()) {
            speedMod -= 0.1;
        }

        /*
        }
        if (gamepad2.dpadDownWasPressed()) {
            flyWlMod -= 50;
        }
        if (gamepad2.dpadUpWasPressed()) {
            flyWlMod += 50;
        } */


        leftFrontPower = ((LYinput - LXinput - rotate) * speedMod);
        leftBackPower = ((LYinput + LXinput - rotate) * speedMod);
        rightFrontPower = (-(LYinput + LXinput + rotate) * speedMod);
        rightBackPower = (-(LYinput - LXinput + rotate) * speedMod);

        double max = Math.max(Math.abs(leftFrontPower), Math.abs(rightFrontPower));
        max = Math.max(max, Math.abs(leftBackPower));
        max = Math.max(max, Math.abs(rightBackPower));

        if (max > 1.0) {
            leftFrontPower /= max;
            rightFrontPower /= max;
            leftBackPower /= max;
            rightBackPower /= max;
        }


        flm.setPower(leftFrontPower);
        frm.setPower(rightFrontPower);
        blm.setPower(leftBackPower);
        brm.setPower(rightBackPower);

        intakeMotor.setPower(intakePower);
        leftIntakeServo.setPower(intakePower);
        rightIntakeServo.setPower(-intakePower);

        if (ynot) {
            num2 += 1;
            num = Math.sin(num2);
            flm.setPower(num);
            frm.setPower(num);
            blm.setPower(num);
            brm.setPower(num);
        }

        if (gamepad2.right_bumper) {
            flywheelMotor.setVelocity(LAUNCHER_TARGET_VELOCITY + flyWlMod);
        } else {
            flywheelMotor.setVelocity(0);
        }
        if (gamepad2.right_bumper) {
            intakePower += 0.5;
        }
        if (gamepad2.xWasPressed()){
            miscBool = !miscBool;
        }
        if (gamepad2.left_bumper && flywheelMotor.getVelocity() > LAUNCHER_MIN_VELOCITY) {
            windmillServo.setPower(-1);
        } else {
            if (miscBool){
                windmillServo.setPower(1);
            }else {
                windmillServo.setPower(0);
            }
        }


        // up: 0.41 , middle: 0.46 , down: 0.52

        if (gamepad2.dpadLeftWasPressed()) {
            step -= 1;
        }
        if (gamepad2.dpadRightWasPressed()){
            step += 1;
        }

        step = Math.abs(step % 3);

        if(step == 0){
            rampPosition = 0.41;
        } else if (step == 1){
            rampPosition = 0.46;
        } else{
            rampPosition = 0.52;
        }

        flowerSystem.setPosition(rampPosition);

        telemetry.addData("speed", speedMod);

        telemetry.addData("velocity", flywheelMotor.getVelocity());

        //telemetry.addData("FlywheelModifier", flyWlMod);

        //telemetry.addData("feedForward", feedForward);

        //telemetry.addData("proportional", proportional);

        telemetry.addData("ramp position is", flowerSystem.getPosition());

        telemetry.update();

    }

}
