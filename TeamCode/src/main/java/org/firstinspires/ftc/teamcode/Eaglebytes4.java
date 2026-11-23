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
    DcMotorEx flywheelMotor;
    CRServo windmillServo;
    double flmPower;
    double frmPower;
    double blmPower;
    double brmPower;
   // double num = -1;

    double shootTime = 7;
    double moveTime1 = 1.2;
    double moveTime2 = 3.4;
    double moveTime3 = 2.7;
    double moveTime4 = 2.5;
    private Timer timer;

    public final int LAUNCHER_TARGET_VELOCITY = 1300;
    public final int LAUNCHER_MIN_VELOCITY = 1300;



    public void setToZero() {
        flmPower = 0;
        frmPower = 0;
        blmPower = 0;
        brmPower = 0;

    }


    @Override
    public void init() {

        flm = hardwareMap.get(DcMotorEx.class, "flm");
        frm = hardwareMap.get(DcMotorEx.class, "frm");
        brm = hardwareMap.get(DcMotorEx.class, "brm");
        blm = hardwareMap.get(DcMotorEx.class, "blm");
        flywheelMotor = hardwareMap.get(DcMotorEx.class, "shooter");
        windmillServo = hardwareMap.get(CRServo.class, "windMillServo");


        flm.setZeroPowerBehavior(BRAKE);
        frm.setZeroPowerBehavior(BRAKE);
        brm.setZeroPowerBehavior(BRAKE);
        blm.setZeroPowerBehavior(BRAKE);


        flm.setDirection(DcMotorSimple.Direction.REVERSE);
        frm.setDirection(DcMotorSimple.Direction.REVERSE);
        blm.setDirection(DcMotorSimple.Direction.FORWARD);
        brm.setDirection(DcMotorSimple.Direction.FORWARD);

        flywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(40, 0, 0, 12.5));






        timer = new Timer();

    }
    @Override
    public void start() {

        timer.reset();

    }
    @Override
    public void loop() {

        if (timer.seconds() < shootTime) {
            flywheelMotor.setVelocity(LAUNCHER_TARGET_VELOCITY);
        } else {
            flywheelMotor.setVelocity(0);
        }
        if (timer.seconds() < shootTime && flywheelMotor.getVelocity() > LAUNCHER_MIN_VELOCITY) {
            windmillServo.setPower(-1);

        } else {
            windmillServo.setPower(0);
        }

        if (timer.seconds() > shootTime && timer.seconds() < (shootTime + moveTime1)) {
            flmPower = 0.5;
            frmPower = -0.5;
            blmPower = -0.5;
            brmPower = 0.5;
        }

       else if (timer.seconds() > (shootTime + moveTime1) && timer.seconds() < (shootTime + moveTime1 + moveTime2)) {
            flmPower = -0.5;
            frmPower = -0.5;
            blmPower = -0.5;
            brmPower = -0.5;
        }

        else if (timer.seconds() > (shootTime + moveTime1 + moveTime2) && timer.seconds() < (shootTime + moveTime1 + moveTime2 + moveTime3)) {
            flmPower = 0.5;
            frmPower = -0.5;
            blmPower = -0.5;
            brmPower = 0.5;
        }

        else if (timer.seconds() > (shootTime + moveTime1 + moveTime2 + moveTime3) && timer.seconds() < (shootTime + moveTime1 + moveTime2 + moveTime3 + moveTime4)) {
            flmPower = -0.5;
            frmPower = -0.5;
            blmPower = -0.5;
            brmPower = -0.5;
        }
        else {

           setToZero();

        }





        flm.setPower(flmPower);
        frm.setPower(frmPower);
        blm.setPower(blmPower);
        brm.setPower(brmPower);

        telemetry.addData("elapsed time", timer.seconds());
        telemetry.addData("6",7);
        telemetry.update();

    }

    @Override
    public void stop() {

        flywheelMotor.setVelocity(0);
        windmillServo.setPower(0);

        flm.setPower(0);
        frm.setPower(0);
        blm.setPower(0);
        brm.setPower(0);

    }
}
