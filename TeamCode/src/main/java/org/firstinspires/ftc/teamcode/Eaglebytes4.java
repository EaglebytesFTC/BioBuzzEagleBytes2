package org.firstinspires.ftc.teamcode;

import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;

import com.pedropathing.utils.Timer;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorImplEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;


@Autonomous
public class Eaglebytes4 extends OpMode {

    DcMotorEx flm;
    DcMotorEx frm;
    DcMotorEx blm;
    DcMotorEx brm;
   // DcMotorEx flywheelMotor;
   // CRServo windmillServo;
    double motorPower;
    private Timer timer;
   // public final int LAUNCHER_TARGET_VELOCITY = 1300; //2678 RPM
   // public final int LAUNCHER_MIN_VELOCITY = 1200; //2571 RPM

    @Override
    public void init() {

        flm = hardwareMap.get(DcMotorEx.class, "flm");
        frm = hardwareMap.get(DcMotorEx.class, "frm");
        brm = hardwareMap.get(DcMotorEx.class, "brm");
        blm = hardwareMap.get(DcMotorEx.class, "blm");
       // flywheelMotor = hardwareMap.get(DcMotorEx.class,"shooter");
      //  windmillServo = hardwareMap.get(CRServo.class, "windMillServo");

        flm.setZeroPowerBehavior(BRAKE);
        frm.setZeroPowerBehavior(BRAKE);
        brm.setZeroPowerBehavior(BRAKE);
        blm.setZeroPowerBehavior(BRAKE);


        flm.setDirection(DcMotorSimple.Direction.REVERSE);
        frm.setDirection(DcMotorSimple.Direction.FORWARD);
        blm.setDirection(DcMotorSimple.Direction.REVERSE);
        brm.setDirection(DcMotorSimple.Direction.FORWARD);

        //windmillServo.setDirection(DcMotorSimple.Direction.REVERSE);

       // flywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
       // flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(42, 0, 0, 12.5));

        timer = new Timer();

    }
    @Override
    public void start() {

        timer.reset();

    }
    @Override
    public void loop() {

        if (timer.seconds() < 4 ) {
            motorPower = -.25;
        }
        else {
            motorPower = 0;
        }

      /*  if (timer.seconds() > 2 && timer.seconds() < 10) {
            flywheelMotor.setVelocity(LAUNCHER_TARGET_VELOCITY);
        }
        else {
            flywheelMotor.setVelocity(0);
        }

        if (timer.seconds() > 2 && timer.seconds() < 10 && flywheelMotor.getVelocity() > LAUNCHER_MIN_VELOCITY) {
            windmillServo.setPower(1);
        }
        else {
            windmillServo.setPower(0);
        }
        */

        flm.setPower(motorPower);
        frm.setPower(motorPower);
        blm.setPower(motorPower);
        brm.setPower(motorPower);

        telemetry.addData("elapsed time", timer.seconds());

        telemetry.update();

    }
}
