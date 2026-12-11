package org.firstinspires.ftc.teamcode.util.commands.actions;


import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.util.commands.Command;
import org.firstinspires.ftc.teamcode.util.hardware.Feeder;
import org.firstinspires.ftc.teamcode.util.hardware.Outtake;
import org.firstinspires.ftc.teamcode.util.hardware.Robot;

public class FeederCommand implements Command {
    private Feeder feeder;

    public static enum FeederPower {
        ON,
        REVERSE,
        OFF,
    }
    private FeederPower power;

    public FeederCommand(Robot robot, FeederPower power){
        this.feeder = robot.getFeeder();
        this.power = power;
    }


    @Override
    public void init() {
        switch (power) {
            case ON:
                this.feeder.turnOn();
                break;
            case REVERSE:
                this.feeder.turnOnReverse();
                break;
            case OFF:
                this.feeder.turnOff();
                break;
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
