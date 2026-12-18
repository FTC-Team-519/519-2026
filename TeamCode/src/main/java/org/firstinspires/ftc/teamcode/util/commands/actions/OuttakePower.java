package org.firstinspires.ftc.teamcode.util.commands.actions;


import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.util.commands.Command;
import org.firstinspires.ftc.teamcode.util.hardware.Outtake;
import org.firstinspires.ftc.teamcode.util.hardware.Robot;

public class OuttakePower implements Command {
    private Outtake outtake;
    private double rpm;

    private static double EPSILON = 0.5;

    private Telemetry telemetry;
    private boolean wait_for_speed;

    public OuttakePower(Robot robot, double rpm, Telemetry telemetry){
        this(robot, rpm, telemetry, true);
    }
    public OuttakePower(Robot robot, double rpm, Telemetry telemetry, boolean wait_for_speed){
        this.outtake = robot.getOuttake();
        this.rpm = rpm;
        this.telemetry = telemetry;
        this.wait_for_speed = wait_for_speed;
    }

    private double get_error(){
        return Math.abs(outtake.get_rpm() - outtake.get_desired_rpm());
    }


    @Override
    public void init() {
        this.outtake.set_rpm(rpm);
    }

    @Override
    public void run() {
        this.outtake.set_rpm(rpm);
        telemetry.addData("desired outtake rpm", outtake.get_desired_rpm());
        telemetry.addData("current outtake rpm", outtake.get_rpm());
        telemetry.addData("error",  get_error());
    }

    @Override
    public boolean isDone() { //waits until we get upto the desired power
        return (get_error() < EPSILON) || (!wait_for_speed);
    }

    @Override
    public void shutdown() {

    }
}
