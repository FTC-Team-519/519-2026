package org.firstinspires.ftc.teamcode.util.commands.actions;


import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.util.commands.Command;
import org.firstinspires.ftc.teamcode.util.hardware.Feeder;
import org.firstinspires.ftc.teamcode.util.hardware.Outtake;
import org.firstinspires.ftc.teamcode.util.hardware.Robot;

public class FeederCommand implements Command {
    private Feeder feeder;
    private boolean on;

    public FeederCommand(Robot robot, boolean on){
        this.feeder = robot.getFeeder();
        this.on = on;
    }


    @Override
    public void init() {
        if (this.on) {
            this.feeder.turnOn();
        } else {
            this.feeder.turnOff();
        }
    }

    @Override
    public void run() {
    }

    @Override
    public boolean isDone() {
        return true;
    }

    @Override
    public void shutdown() {

    }
}
