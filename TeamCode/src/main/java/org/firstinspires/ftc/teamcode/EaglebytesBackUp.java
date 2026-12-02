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
public class EaglebytesBackUp extends OpMode {

    // WhatUp?

    DcMotorEx flm;
    DcMotorEx frm;
    DcMotorEx blm;
    DcMotorEx brm;

    double motorPower;
    public Timer opModetimer;

    @Override
    public void init() {

        flm = hardwareMap.get(DcMotorEx.class, "flm");
        frm = hardwareMap.get(DcMotorEx.class, "frm");
        brm = hardwareMap.get(DcMotorEx.class, "brm");
        blm = hardwareMap.get(DcMotorEx.class, "blm");

        flm.setZeroPowerBehavior(BRAKE);
        frm.setZeroPowerBehavior(BRAKE);
        brm.setZeroPowerBehavior(BRAKE);
        blm.setZeroPowerBehavior(BRAKE);


        flm.setDirection(DcMotorSimple.Direction.REVERSE);
        frm.setDirection(DcMotorSimple.Direction.REVERSE);
        blm.setDirection(DcMotorSimple.Direction.FORWARD);
        brm.setDirection(DcMotorSimple.Direction.FORWARD);

        opModetimer = new Timer();
    }
    @Override
    public void start() {

        opModetimer.reset();

    }

    @Override
    public void loop() {

        if (opModetimer.seconds() < 4) {
            motorPower = 0.25;
        }
        else {
            motorPower = 0;
        }


        flm.setPower(motorPower);
        frm.setPower(motorPower);
        blm.setPower(motorPower);
        brm.setPower(motorPower);

        telemetry.addData("elapsed time", opModetimer.seconds());

        telemetry.update();
    }
}
