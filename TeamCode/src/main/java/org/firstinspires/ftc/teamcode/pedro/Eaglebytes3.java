package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.api.Paths.*;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.pedropathing.utils.Timer;


@Autonomous

public class Eaglebytes3 extends OpMode {
    private Follower follower;
    private Timer pathTimer, opModeTimer;
    public enum PathState {
        DRIVE_TO_SECOND_POSE,
        WAIT_FOR_PATH,
        PATH_COMPLETE,
        DRIVE_TO_THIRD_POSE,
        WAIT_FOR_PATH_2,
        PATH_2_COMPLETE

    }

    private PathState pathState;
    private final Pose FirstPose = new Pose(56.345,11.106, Math. toRadians(270));
    private final Pose SecondPose = new Pose (57.31, 30.56, Math.toRadians(270));
    private final Pose ThirdPose = new Pose (32.67,8.46, Math.toRadians(180));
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

    @Override
    public void init() {
            pathState = PathState.DRIVE_TO_SECOND_POSE;

            pathTimer = new Timer();
            opModeTimer = new Timer();

            follower = Constants.create(hardwareMap);

            buildPaths();
            follower.setPose(FirstPose);
        }

    @Override

    public void start() {
        opModeTimer.reset();
        setPathState(PathState.DRIVE_TO_SECOND_POSE);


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
