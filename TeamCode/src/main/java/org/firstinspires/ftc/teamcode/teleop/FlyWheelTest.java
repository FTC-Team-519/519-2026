package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.util.OpModeBase;

@TeleOp(name = "FlyWheelTest")
@Disabled
public class FlyWheelTest extends OpModeBase {
    private double power = 0.0;
    private double last_wheel_pos = 0.0;


    public static final double COURSE_RPM_MOVEMENT = 10;
    public static final double FINE_RPM_MOVEMENT = 1;
    private boolean shooterEnabled = false;
    private boolean intakeEnabled = false;
    public static final double INTAKE_SPEED = 0.66;

    @Override
    public void init() {
        super.init();
        power = 0.0;
        shooterEnabled = false;
        intakeEnabled = false;
    }

    @Override
    public void loop() {
        if (gamepad1.dpadUpWasPressed()) {
            power += COURSE_RPM_MOVEMENT;
        }
        if (gamepad1.dpadDownWasPressed()) {
            power -= COURSE_RPM_MOVEMENT;
        }
        if (gamepad1.dpadLeftWasPressed()) {
            power -= FINE_RPM_MOVEMENT;
        }
        if (gamepad1.dpadRightWasPressed()) {
            power += FINE_RPM_MOVEMENT;
        }

        if (shooterEnabled) {
            robot.getOuttake().set_rpm(power);
        } else {
            robot.getOuttake().set_rpm(0);
        }
        if (gamepad1.aWasReleased()) {
            shooterEnabled = !shooterEnabled;
        }

        if (intakeEnabled) {
            robot.getIntake().turnOn();
        } else {
            robot.getIntake().turnOff();
        }
        if (gamepad1.bWasPressed()) {
            intakeEnabled = !intakeEnabled;
        }

        telemetry.addData("Power", power);
        telemetry.addData("Revolution per Minute", robot.getOuttake().get_rpm());
        telemetry.update();

    }
}