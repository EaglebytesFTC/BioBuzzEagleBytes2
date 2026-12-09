package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorImplEx;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

@TeleOp
@Disabled
public class PedroTeleOp extends OpMode {
    AprilTagProcessor aprilTags;
    DcMotorEx flm; // Front Left Motor
    DcMotorEx frm; // Front Right Motor
    DcMotorEx blm;
    DcMotorEx brm;
    DcMotorEx IntakeMotor;
    DcMotorEx flywheelMotor;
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
    double flywheelVelocity = 1;
    double rpm;
    double tps;
    boolean autoDrive = false;
    LLResult llResult;
    double scale = 0.3;
    @Override
    public void init() {
        flm = hardwareMap.get(DcMotorImplEx.class, "motor");
        frm = hardwareMap.get(DcMotorImplEx.class, "motor2");
        brm = hardwareMap.get(DcMotorImplEx.class, "motor3");
        blm = hardwareMap.get(DcMotorImplEx.class, "motor4");
        IntakeMotor = hardwareMap.get(DcMotorImplEx.class,"motor5");
        flywheelMotor = hardwareMap.get(DcMotorImplEx.class,"motor6");

        ll = hardwareMap.get(Limelight3A.class, "limeLight");
        ll.start();
        ll.pipelineSwitch(1);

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
        llResult = ll.getLatestResult();
        /*
        tx = llResult.getTx();
        ty = llResult.getTy();
        ta = llResult.getTa();

         */

        //Updates the positon of the camera relative to the april tag
        Pose3D botPose = llResult.getBotpose();
        yaw = botPose.getOrientation().getYaw(AngleUnit.DEGREES);
        intakePower = -gamepad1.left_trigger + gamepad1.right_trigger;

        if (gamepad1.xWasPressed()) {
            autoDrive = !autoDrive;
        }

        if (!autoDrive) {
            LYinput = -gamepad1.left_stick_y;
            LXinput = -gamepad1.left_stick_x;
            rotate = gamepad1.right_stick_x;
        }
        /*
        if (autoDrive) {
            if (tx < -10) {
                rotate = -scale * Math.abs(tx) / 10;
            }
            if (tx > 10) {
                rotate = scale * Math.abs(tx) / 10;
            }
        }

         */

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



        if (gamepad2.dpadDownWasPressed()) {
            rpm -= 50;
        }
        if (gamepad2.dpadUpWasPressed()) {
            rpm += 50;
        }
        tps = rpm * 7 / 15;

        flm.setPower((LYinput - LXinput - rotate) * speedMod);
        blm.setPower((LYinput + LXinput - rotate) * speedMod);
        frm.setPower(-(LYinput + LXinput + rotate) * speedMod);
        brm.setPower(-(LYinput - LXinput + rotate) * speedMod);

        flywheelMotor.setVelocity(tps);

        IntakeMotor.setPower(intakePower);

        telemetry.addData("rpm is", rpm);

        telemetry.addData("Intake power is", intakePower);

        telemetry.addData("speed", speedMod);

        telemetry.addData("tps is", tps);

        telemetry.addData("velocity", flywheelMotor.getVelocity());

        telemetry.addData("yaw", yaw);
    }
}
