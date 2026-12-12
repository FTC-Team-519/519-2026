
package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.util.OpModeBase;

@TeleOp(name = "Test Flower Wiggler")
public class TestFlowerWiggler extends OpModeBase {

    private double position = 0.5;

    @Override
    public void loop() {
        // Set servo to specific positions
        if (gamepad1.aWasPressed()) {
            position = 0.0;
        }

        if (gamepad1.bWasPressed()) {
            position = 1.0;
        }

        if (gamepad1.xWasPressed()) {
            position = 0.25;
        }

        if (gamepad1.yWasPressed()) {
            position = 0.75;
        }

        // Apply position
        robot.getFlower_wiggler().getPosition();
        robot.getFlower_wiggler().put_up(); // Replaced below
        robot.getFlower_wiggler().setPosition(position);

        telemetry.addLine("=== FLOWER WIGGLER TEST ===");
        telemetry.addLine("A: Position 0.00");
        telemetry.addLine("B: Position 1.00");
        telemetry.addLine("X: Position 0.25");
        telemetry.addLine("Y: Position 0.75");
        telemetry.addData("Commanded Position", position);
        telemetry.addData("Reported Position",
                robot.getFlower_wiggler().getPosition());
        telemetry.update();
    }
}
