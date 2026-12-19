package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.util.OpModeBase;
import org.firstinspires.ftc.teamcode.util.commands.Command;
import org.firstinspires.ftc.teamcode.util.commands.actions.FinishedCommand;
import org.firstinspires.ftc.teamcode.util.hardware.DriveTrain;

@TeleOp(name = "AprilTagTesting")
public class AprilTagTesting extends OpModeBase {

    private boolean is_field_centric = true;

    public boolean is_field_centric() {
        return is_field_centric;
    }

    private boolean auto_mode = false;
    private boolean auto_inited = false;
    private Command command = new FinishedCommand();

    private void run_command(Command command){
        this.command = command;
        auto_mode = true;
        auto_inited = false;
    }

    @Override
    public void loop() {
        handle_telemetry();
        if (!auto_mode) {
            handle_driving();
        } else {
            if (!auto_inited){
                command.init();
                auto_inited = true;
            }
            if (gamepad1.bWasPressed()){
                auto_mode = false;
            }
            if (command.isDone()){
                command.run();
            }else {
                command.shutdown();
                auto_mode = false;
            }
        }
        telemetry.update();
    }


    private void handle_telemetry() {
        telemetry.addLine("========== TELEOP TELEMETRY ==========");

        telemetry.addLine("");
        telemetry.addLine("GAMEPAD 1 - DRIVING");
        telemetry.addLine("Left Joystick: Move robot");
        telemetry.addLine("Right Joystick: Rotate robot");
        telemetry.addLine("X: Toggle field/robot-centric");
        telemetry.addLine("A + Y: Reset yaw");
        telemetry.addData("Drive Mode", is_field_centric ? "Field Centric" : "Robot Centric");

        telemetry.addLine("");
        telemetry.addLine("GAMEPAD 1 - Camera");
        telemetry.addData("detections", robot.getCamera().detections().toString());


        telemetry.addLine("");
        telemetry.addLine("GAMEPAD 1 - COMMAND");
        telemetry.addData("Running Command", auto_mode);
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
}