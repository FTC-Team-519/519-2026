package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.util.OpModeBase;
import org.firstinspires.ftc.teamcode.util.hardware.DriveTrain;

@TeleOp(name = "Hybrid Teleop")
public class HybridTeleOp extends OpModeBase {

    public static final double TRIGGER_THRESHOLD = 0.1;
    public static final double NO_POWER = 0.0;
    public static final double LOW_POWER = 0.4;
    public static final double MID_POWER = 0.47;
    public static final double HIGH_POWER = 0.52;
    private double outtake_power = 0;

    private boolean outtake_is_powered = true;
    private double last_wheel_pos;

    private boolean is_field_centric = true;

    public boolean is_field_centric() {
        return is_field_centric;
    }

    @Override
    public void loop() {
        handle_driving();
        handle_intake();
        handle_outtake();
        handle_feeder();
        handle_telemetry();
    }

    private void handle_telemetry() {
        telemetry.addLine("Press A and Y to reset Yaw");
        telemetry.addLine("Press B Swap drive modes (only on HybridTeleOp)");
        telemetry.addLine("Hold left bumper to drive in robot relative");
        telemetry.addLine("The left joystick sets the robot direction");
        telemetry.addLine("");
        telemetry.addLine("Moving the right joystick left and right turns the robot");
        telemetry.addData("Outtake Power", outtake_power);
        telemetry.addData("Is in field centric", is_field_centric());
        telemetry.addData("Revolution per Minute", (robot.getOuttake().getRevolutionPosition() - last_wheel_pos) * 60.0);
        telemetry.update();
    }

    /*
    Driving is done by gamepad1
    The robot moves in the direction of the left stick
    The robot turns in place with the right stick
     */
    void handle_driving() {
        //On the sticks, the y-axis is flipped so down is up and up is down.
        //To fix this, we just put a negative to flip it back to what is normal.

        DriveTrain driveTrain = robot.getDriveTrain();
        if (is_field_centric()) {
            driveTrain.driveFieldRelative(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        } else {
            driveTrain.drive(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        }

        if (gamepad1.a && gamepad1.y) {
            robot.getImu_wrapper().resetYaw();
        }

        if (gamepad1.x) {
            is_field_centric = !is_field_centric();
        }
    }

    void handle_intake() {
        if (gamepad2.left_trigger > TRIGGER_THRESHOLD) {
            robot.getIntake().setPower(1);
        } else {
            robot.getIntake().setPower(0);
        }
    }

    void handle_outtake() {
        // power tuner
        if (gamepad2.dpadUpWasPressed()) {
            outtake_power += 0.1;
        }
        if (gamepad2.dpadDownWasPressed()) {
            outtake_power -= 0.1;
        }
        if (gamepad2.dpadRightWasPressed()) {
            outtake_power += 0.01;
        }
        if (gamepad2.dpadLeftWasPressed()) {
            outtake_power -= 0.01;
        }

        // power shortcuts
        if (gamepad2.aWasPressed()) {
            outtake_is_powered = !outtake_is_powered;
        }
        if (gamepad2.xWasPressed()) {
            outtake_power = LOW_POWER;
        }
        if (gamepad2.yWasPressed()) {
            outtake_power = MID_POWER;
        }
        if (gamepad2.bWasPressed()) {
            outtake_power = HIGH_POWER;
        }

        //clamp between 0 and 1
        outtake_power = Math.min(outtake_power, 1);
        outtake_power = Math.max(outtake_power, 0);

        this.robot.getOuttake().set_power(outtake_is_powered ? outtake_power : NO_POWER);
        last_wheel_pos = robot.getOuttake().getRevolutionPosition();
    }

    void handle_feeder() {
//        if (gamepad2.right_trigger > TRIGGER_THRESHOLD) {
//            robot.getFeeder().turnOn();
//        } else {
//            robot.getFeeder().turnOff();
//        }

    }
}