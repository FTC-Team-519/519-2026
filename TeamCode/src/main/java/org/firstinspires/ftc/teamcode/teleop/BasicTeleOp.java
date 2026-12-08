package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.util.OpModeBase;

@TeleOp(name = "Basic Teleop")
public class BasicTeleOp extends OpModeBase {

    public static final double TRIGGER_THRESHOLD = 0.1;
    public static final double COURSE_RPM_MOVEMENT = 10;
    public static final double FINE_RPM_MOVEMENT = 1;
    public static final double NO_POWER = 0.0;
    public static final double LOW_POWER = 23;
    public static final double MID_POWER = 26;
    public static final double HIGH_POWER = 30;
    private double outtake_rpm = 0;

    @Override
    public void loop() {
        handle_driving();
        handle_intake();
        handle_outtake();
        handle_feeder();
        handle_telemetry();
    }

    private void handle_telemetry() {
        telemetry.addData("desired outtake rpm", outtake_rpm);
        telemetry.addData("desired outtake rpm2", robot.getOuttake().get_desired_rpm());
        telemetry.addData("current outtake rpm", robot.getOuttake().get_rpm());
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
        robot.getDriveTrain().drive(gamepad1.left_stick_x, -gamepad1.left_stick_y, gamepad1.right_stick_x);
    }

    void handle_intake() {
        if (gamepad1.left_trigger > TRIGGER_THRESHOLD) {
            robot.getIntake().turnOn();
        } else {
            robot.getIntake().turnOff();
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
            outtake_rpm = NO_POWER;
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

        //clamp between 0 and 1
        outtake_rpm = Math.max(outtake_rpm, 0);

        this.robot.getOuttake().set_rpm(outtake_rpm);
    }

    void handle_feeder() {
        if (gamepad2.right_trigger > TRIGGER_THRESHOLD) {
            robot.getFeeder().turnOn();
        } else {
            robot.getFeeder().turnOff();
        }

    }
}
