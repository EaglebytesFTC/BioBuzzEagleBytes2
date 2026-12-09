package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorImplEx;

import org.firstinspires.ftc.robotcore.external.Telemetry;

@TeleOp
@Disabled
public class OutreachBot extends OpMode {
    DcMotorEx LeftMotor;
    DcMotorEx RightMotor;
    double LStickY;
    double RStickX;

    @Override
    public void init() {
        LeftMotor = hardwareMap.get(DcMotorImplEx.class, "motor");
        RightMotor = hardwareMap.get(DcMotorImplEx.class, "motor2");
    }

    @Override
    public void loop() {
        LStickY = gamepad1.left_stick_y;
        RStickX = gamepad1.right_stick_x;
        LeftMotor.setPower(LStickY-RStickX);
        RightMotor.setPower(LStickY+RStickX);


        telemetry.addData("Left stick is",LStickY);
        telemetry.addData("Right stick is",RStickX);
        telemetry.addData("Left motor is",LeftMotor);
        telemetry.addData("Right motor is",RightMotor);



    }
}
