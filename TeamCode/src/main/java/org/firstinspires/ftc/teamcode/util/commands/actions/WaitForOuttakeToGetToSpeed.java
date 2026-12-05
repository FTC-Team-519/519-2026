package org.firstinspires.ftc.teamcode.util.commands.actions;


import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.util.commands.Command;
import org.firstinspires.ftc.teamcode.util.hardware.Outtake;
import org.firstinspires.ftc.teamcode.util.hardware.Robot;

public class WaitForOuttakeToGetToSpeed implements Command {
    private Outtake outtake;
    private static double EPSILON = 3;

    private Telemetry telemetry;

    public WaitForOuttakeToGetToSpeed(Robot robot, Telemetry telemetry){
        this.outtake = robot.getOuttake();
        this.telemetry = telemetry;
    }

    private double get_error(){
        return Math.abs(outtake.get_rpm() - outtake.get_desired_rpm());
    }


    @Override
    public void init() {

    }

    @Override
    public void run() {;
        telemetry.addData("desired outtake rpm", outtake.get_desired_rpm());
        telemetry.addData("current outtake rpm", outtake.get_rpm());
        telemetry.addData("error",  get_error());
    }

    @Override
    public boolean isDone() { //waits until we get upto the desired power
        return get_error() < EPSILON;
    }

    @Override
    public void shutdown() {

    }
}
