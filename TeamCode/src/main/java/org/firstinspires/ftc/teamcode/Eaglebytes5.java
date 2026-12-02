package org.firstinspires.ftc.teamcode;

import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;

import com.pedropathing.utils.Timer;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorImplEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@Autonomous
@Disabled

public class Eaglebytes5 extends OpMode {

    // Sup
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

    private Timer timer;

    public final int LAUNCHER_TARGET_VELOCITY = 1300; //2678 RPM
    public final int LAUNCHER_MIN_VELOCITY = 1250; //2571 RPM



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
        flywheelMotor = hardwareMap.get(DcMotorImplEx.class, "shooter");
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

        if (timer.seconds() > 8 && timer.seconds() < 13) {
            flywheelMotor.setVelocity(LAUNCHER_TARGET_VELOCITY);
        } else {
            flywheelMotor.setVelocity(0);
        }
        if (timer.seconds() > 8 && timer.seconds() < 13 && flywheelMotor.getVelocity() > LAUNCHER_MIN_VELOCITY) {
            windmillServo.setPower(-1);

        } else {
            windmillServo.setPower(0);
        }

        if (timer.seconds() > 13 && timer.seconds() < 16) {
            flmPower = 0.5;
            frmPower = -0.5;
            blmPower = -0.5;
            brmPower = 0.5;
        }
        else {

            setToZero();

        }
        if (timer.seconds() > 16 && timer.seconds() < 21) {
            flmPower = -0.5;
            frmPower = -0.5;
            blmPower = -0.5;
            brmPower = -0.5;
        }
        else {

            setToZero();

        }
        if (timer.seconds() > 21 && timer.seconds() < 24.2) {
            flmPower = 0.5;
            frmPower = -0.5;
            blmPower = -0.5;
            brmPower = 0.5;
        }
        else {

            setToZero();

        }
        if (timer.seconds() > 24.2 && timer.seconds() < 26.8) {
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

        telemetry.update();

    }
}


