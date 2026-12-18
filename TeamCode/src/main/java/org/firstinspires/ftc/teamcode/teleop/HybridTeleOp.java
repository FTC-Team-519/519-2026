package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.util.OpModeBase;
import org.firstinspires.ftc.teamcode.util.commands.Command;
import org.firstinspires.ftc.teamcode.util.commands.actions.FinishedCommand;
import org.firstinspires.ftc.teamcode.util.hardware.DriveTrain;

@TeleOp(name = "Hybrid Teleop")
public class HybridTeleOp extends OpModeBase {

    public static final double TRIGGER_THRESHOLD = 0.1;

    public static final double COURSE_RPM_MOVEMENT = 5;
    public static final double FINE_RPM_MOVEMENT = 0.5;
    public static final double NO_POWER = 0.0;
    public static final double LOW_POWER = 20;
    public static final double MID_POWER = 25.25;
    public static final double HIGH_POWER = 26;
    private double outtake_rpm = 0;
    private boolean is_reverse_intaking = false;

    private boolean outtake_is_powered = false;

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
            handle_intake();
            handle_outtake();
            handle_feeder();
            handle_wiggler();
        } else {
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
        telemetry.addLine("GAMEPAD 1 - INTAKE / WIGGLER");
        telemetry.addLine("Left Trigger: Intake forward");
        telemetry.addLine("Right Bumper: Toggle reverse intake");
        telemetry.addLine("Left Bumper: Toggle flower wiggler up/down");
        telemetry.addData("Reverse Intake", is_reverse_intaking ? "ON" : "OFF");
        telemetry.addData("Wiggler", robot.getFlower_wiggler().is_up() ? "UP" : "DOWN");

        telemetry.addLine("");
        telemetry.addLine("GAMEPAD 2 - OUTTAKE");
        telemetry.addLine("D-Pad Up/Down: RPM +/- 5");
        telemetry.addLine("D-Pad Right/Left: RPM +/- 0.5");
        telemetry.addLine("A: Toggle outtake power");
        telemetry.addLine("X: Low Power (20 RPM)");
        telemetry.addLine("Y: Mid Power (25.25 RPM)");
        telemetry.addLine("B: High Power (26 RPM)");
        telemetry.addData("Outtake Enabled", outtake_is_powered ? "YES" : "NO");
        telemetry.addData("Target RPM", outtake_rpm);
        telemetry.addData("Actual RPM", robot.getOuttake().get_rpm());

        telemetry.addLine("");
        telemetry.addLine("GAMEPAD 2 - FEEDER");
        telemetry.addLine("Right Bumper (Hold): Feed forward");
        telemetry.addLine("Right Trigger (Hold): Feed reverse");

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

    void handle_intake() {
        if (gamepad1.left_trigger > TRIGGER_THRESHOLD || gamepad2.left_trigger > TRIGGER_THRESHOLD) {
            robot.getIntake().turnOn();
        } else if (is_reverse_intaking){
            robot.getIntake().turnOnReverse();
        } else {
            robot.getIntake().turnOff();
        }

        if (gamepad1.rightBumperWasPressed()){
            is_reverse_intaking = !is_reverse_intaking;
        }
    }

    void handle_outtake() {
        // power tuner
        if (gamepad2.dpadUpWasPressed()) {
            outtake_rpm += COURSE_RPM_MOVEMENT;
        }
        if (gamepad2.dpadDownWasPressed()) {
            outtake_rpm -= COURSE_RPM_MOVEMENT;
        }
        if (gamepad2.dpadRightWasPressed()) {
            outtake_rpm += FINE_RPM_MOVEMENT;
        }
        if (gamepad2.dpadLeftWasPressed()) {
            outtake_rpm -= FINE_RPM_MOVEMENT;
        }

        // power shortcuts
        if (gamepad2.aWasPressed()) {
            outtake_is_powered = !outtake_is_powered;
        }
        if (gamepad2.xWasPressed()) {
            outtake_rpm = LOW_POWER;
        }
        if (gamepad2.yWasPressed()) {
            outtake_rpm = MID_POWER;
        }
        if (gamepad2.bWasPressed()) {
            outtake_rpm = HIGH_POWER;
        }

        //clamp between 0 and inf
        outtake_rpm = Math.max(outtake_rpm, 0);

        this.robot.getOuttake().set_rpm(outtake_is_powered ? outtake_rpm : NO_POWER);
    }

    void handle_feeder() {
        if (gamepad2.right_bumper) {
            robot.getFeeder().turnOn();
        } else if (gamepad2.right_trigger > TRIGGER_THRESHOLD) {
            robot.getFeeder().turnOnReverse();
        } else {
            robot.getFeeder().turnOff();
        }
    }

    void handle_wiggler(){
        if (gamepad1.leftBumperWasReleased()){
            if (this.robot.getFlower_wiggler().is_up()){
                this.robot.getFlower_wiggler().put_down();
            }else{
                this.robot.getFlower_wiggler().put_up();
            }
        }
    }
}