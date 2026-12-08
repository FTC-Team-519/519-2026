
package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.util.OpModeBase;
import org.firstinspires.ftc.teamcode.util.InputShapingSettings;

@TeleOp(name = "Tune Input Shaping")
public class TuneInputShaping extends OpModeBase {

    private static final double COURSE_ADJUSTMENT = 0.1;
    private static final double FINE_ADJUSTMENT = 0.01;

    private enum Setting {
        DEADZONE,
        START_VALUE,
        STEEPNESS
    }

    private Setting selected_setting = Setting.DEADZONE;

    @Override
    public void loop() {
        handle_driving();
        handle_settings();
        handle_telemetry();
    }

    /*
     * Controller 1 drives the robot.
     */
    private void handle_driving() {
        robot.getDriveTrain().drive(
                gamepad1.left_stick_x,
                -gamepad1.left_stick_y,
                gamepad1.right_stick_x
        );
    }

    /*
     * Controller 2 selects and adjusts input shaping settings.
     *
     * Left trigger  = Deadzone
     * Right trigger = Start value
     * Neither       = Steepness
     */
    private void handle_settings() {

        InputShapingSettings movement =
                robot.getDriveTrain().get_movement_shaping();

        InputShapingSettings rotation =
                robot.getDriveTrain().get_rotation_shaping();

        // Select setting using triggers.
        if (gamepad2.left_trigger > 0.1) {
            selected_setting = Setting.DEADZONE;
        } else if (gamepad2.right_trigger > 0.1) {
            selected_setting = Setting.START_VALUE;
        } else {
            selected_setting = Setting.STEEPNESS;
        }

        // Select which shaping configuration to edit.
        // A = Movement, B = Rotation
        InputShapingSettings target;

        if (gamepad2.a) {
            target = movement;
        } else if (gamepad2.b) {
            target = rotation;
        } else {
            // Default to movement.
            target = movement;
        }

        // D-pad adjustments.
        double adjustment = 0;

        if (gamepad2.dpadUpWasPressed()) {
            adjustment = COURSE_ADJUSTMENT;
        }
        if (gamepad2.dpadDownWasPressed()) {
            adjustment = -COURSE_ADJUSTMENT;
        }
        if (gamepad2.dpadRightWasPressed()) {
            adjustment = FINE_ADJUSTMENT;
        }
        if (gamepad2.dpadLeftWasPressed()) {
            adjustment = -FINE_ADJUSTMENT;
        }

        // Apply adjustment.
        switch (selected_setting) {
            case DEADZONE:
                target.deadzone = Math.max(0,
                        Math.min(0.99, target.deadzone + adjustment));
                break;

            case START_VALUE:
                target.start_value = Math.max(0,
                        Math.min(1, target.start_value + adjustment));
                break;

            case STEEPNESS:
                target.steepness = Math.max(0.01,
                        target.steepness + adjustment);
                break;
        }
    }

    private void handle_telemetry() {

        InputShapingSettings movement =
                robot.getDriveTrain().get_movement_shaping();

        InputShapingSettings rotation =
                robot.getDriveTrain().get_rotation_shaping();

        telemetry.addLine("=== INPUT SHAPING TUNER ===");

        telemetry.addData("Selected Setting", selected_setting);
        telemetry.addData("Editing",
                gamepad2.b ? "Rotation" : "Movement");

        telemetry.addLine("");
        telemetry.addLine("--- MOVEMENT ---");

        telemetry.addData("Deadzone", movement.deadzone);
        telemetry.addData("Start Value", movement.start_value);
        telemetry.addData("Steepness", movement.steepness);

        telemetry.addLine("");
        telemetry.addLine("--- ROTATION ---");

        telemetry.addData("Deadzone", rotation.deadzone);
        telemetry.addData("Start Value", rotation.start_value);
        telemetry.addData("Steepness", rotation.steepness);

        telemetry.addLine("");
        telemetry.addLine("--- CONTROLS ---");

        telemetry.addLine("LT: Deadzone");
        telemetry.addLine("RT: Start Value");
        telemetry.addLine("No trigger: Steepness");
        telemetry.addLine("A: Edit Movement");
        telemetry.addLine("B: Edit Rotation");
        telemetry.addLine("D-pad Up/Down: +/- 0.1");
        telemetry.addLine("D-pad Left/Right: +/- 0.01");

        telemetry.update();
    }
}
