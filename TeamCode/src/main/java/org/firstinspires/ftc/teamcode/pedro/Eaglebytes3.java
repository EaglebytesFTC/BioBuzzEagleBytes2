package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.api.Paths.*;


import org.firstinspires.ftc.teamcode.pedro.Constants;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.pedropathing.utils.Timer;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorImplEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;


@Autonomous

public class Eaglebytes3 extends OpMode {
    DcMotorEx flywheelMotor;
    CRServo windmillServo;
    public final int LAUNCHER_TARGET_VELOCITY = 1300; //2678 RPM
    public final int LAUNCHER_MIN_VELOCITY = 1250; //2571 RPM
    boolean shoot = false;
    private Follower follower;
    private Timer pathTimer, opModeTimer;
    public enum PathState {

        SHOOT_PRELOAD,
        DRIVE_TO_SECOND_POSE,
        WAIT_FOR_PATH,
        PATH_COMPLETE,
        DRIVE_TO_THIRD_POSE,
        WAIT_FOR_PATH_2,
        PATH_2_COMPLETE

    }

    private PathState pathState;
    private final Pose FirstPose = new Pose(56.345,11.106, Math. toRadians(270));
    private final Pose SecondPose = new Pose (10.1, 74.3, Math.toRadians(270));
    private final Pose ThirdPose = new Pose (10.1,120.7, Math.toRadians(270));
    private Path driveFirstPoseSecondPose;
    private Path driveSecondPoseThirdPose;
    public void buildPaths() {
        driveFirstPoseSecondPose =
                line(FirstPose, SecondPose)
                        .linear(FirstPose, SecondPose);
        driveSecondPoseThirdPose =
                line(SecondPose, ThirdPose)
                        .linear(SecondPose, ThirdPose);


    }


    public void statePathUpdate() {
        switch(pathState) {

            case SHOOT_PRELOAD:

                if (opModeTimer.seconds() < 5) {
                    shoot = true;
                }
                else {
                    shoot = false;
                }
                shooterLogic();

                if (opModeTimer.seconds() > 5) {
                   setPathState(PathState.DRIVE_TO_SECOND_POSE);
                }
                break;
            case DRIVE_TO_SECOND_POSE:
                follower.follow(driveFirstPoseSecondPose);
                setPathState(PathState.WAIT_FOR_PATH);
                break;
            case WAIT_FOR_PATH:
               if (!follower.isBusy()) {
                   setPathState(PathState.PATH_COMPLETE);
               }
               break;
            case PATH_COMPLETE:
                    telemetry .addLine("Done path 1");
                    setPathState(PathState.DRIVE_TO_THIRD_POSE);
                    break;
            case DRIVE_TO_THIRD_POSE:
                telemetry.addLine("STARTING PATH 2");

                follower.follow(driveSecondPoseThirdPose);

                telemetry.addLine("PATH 2 COMMAND SENT");

                setPathState(PathState.WAIT_FOR_PATH_2);
                break;
            case WAIT_FOR_PATH_2:
                telemetry.addData("Second Path Busy", follower.isBusy());
                telemetry.addData("Current X", follower.pose().x());
                telemetry.addData("Current Y", follower.pose().y());

                telemetry.addData("Completion", follower.completion());
                telemetry.addData("Remaining Distance", follower.remainingDistance());
                telemetry.addData("Distance to Endpoint", follower.distanceToEndpoint());

                if(!follower.isBusy()) {
                    setPathState(PathState.PATH_2_COMPLETE);
                }
                break;
            case PATH_2_COMPLETE:
                telemetry.addLine("Done path 2");
                break;



            default:
                telemetry.addLine("No state commanded");
                break;

        }
    }
    public void setPathState (PathState newState) {
        pathState = newState;
        pathTimer .reset();
    }
    public void shooterLogic() {
        if (shoot) {
            flywheelMotor.setVelocity(LAUNCHER_TARGET_VELOCITY);
        }
        else {
            flywheelMotor.setVelocity(0);
        }
        if (shoot && flywheelMotor.getVelocity() > LAUNCHER_MIN_VELOCITY) {
            windmillServo.setPower(-1);
        }
        else {
            windmillServo.setPower(0);
        }

    }

    @Override
    public void init() {
        flywheelMotor = hardwareMap.get(DcMotorImplEx.class, "shooter");
        windmillServo = hardwareMap.get(CRServo.class, "windMillServo");

        flywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(40, 0, 0, 12.5));

        pathState = PathState.SHOOT_PRELOAD;

        pathTimer = new Timer();
        opModeTimer = new Timer();

        follower = Constants.create(hardwareMap);

        buildPaths();
        follower.setPose(FirstPose);
    }

    @Override

    public void start() {
        opModeTimer.reset();
        setPathState(PathState.SHOOT_PRELOAD);


    }
    @Override
    public void loop() {
        follower.update();
        statePathUpdate();

        telemetry.addData("path state",pathState.toString());
        telemetry.addData("x",follower.pose().x());
        telemetry.addData("y",follower.pose().y());
        telemetry.addData("heading",follower.pose().heading());
        telemetry.addData("path timer",pathTimer.seconds());

        telemetry.addData("Follower Busy", follower.isBusy());
        telemetry.addData("Path Timer", pathTimer.seconds());
        telemetry.addData("Path State", pathState);

        telemetry.addData("Follower Mode", follower.mode());
        telemetry.addData("Follower Busy", follower.isBusy());
        telemetry.addData("Path State", pathState);
        telemetry.addData("Current X", follower.pose().x());
        telemetry.addData("Current Y", follower.pose().y());
        telemetry.addData("Current Heading", follower.pose().heading());

        telemetry.addData("Algorithm Debug",
                follower.debug().algorithm().toString());

        telemetry.addData("Drivetrain Debug",
                follower.debug().drivetrain().toString());

        telemetry.update();

    }
}
