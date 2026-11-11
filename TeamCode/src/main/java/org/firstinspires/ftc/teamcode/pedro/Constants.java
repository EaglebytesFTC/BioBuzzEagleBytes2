package org.firstinspires.ftc.teamcode.pedro;

import static java.lang.Double.NaN;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.follower.Follower;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class   Constants {
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("motor3");
        c.frontRightName.set("motor4");
        c.backLeftName.set("motor2");
        c.backRightName.set("motor");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.manualBrakeMode.set(true);
    });
    public static Follower create(HardwareMap h) {

        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
            );
        }


    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(2.372184513122078);
        c.yPodOffset.set(2.154415010467289);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(NaN);
                Controller secondaryTranslationalForward = Controller.proportional(NaN);
                Controller primaryTranslationalLateral = Controller.proportional(NaN);
                Controller secondaryTranslationalLateral = Controller.proportional(NaN);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.017461788385113076));
                c.brake.set(Controller.proportionalFeedforward(0.014842520127346114));

                c.headingFeedback.set(Controller.proportional(3.3997528799543124));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.02852182763409534, 0.013857097870713963));

                c.linearBrakeCoefficients.set(Matrix.diag(0.04771045819217886, 0.0592597005157956));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0015626268805814794, 0.0019385791526993457));

                c.maxAchievableForwardVelocity.set(58.7658063880276);
                c.maxAchievableStrafeVelocity.set(48.88571684421128);
                c.naturalForwardDeceleration.set(38.44363329464685);
                c.naturalStrafeDeceleration.set(95.46903898892695);
            }
    );
}