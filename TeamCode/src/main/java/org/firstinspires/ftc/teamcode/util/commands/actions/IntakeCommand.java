package org.firstinspires.ftc.teamcode.util.commands.actions;

import org.firstinspires.ftc.teamcode.util.commands.Command;
import org.firstinspires.ftc.teamcode.util.hardware.Intake;
import org.firstinspires.ftc.teamcode.util.hardware.Robot;

public class IntakeCommand implements Command {
    private final Intake intake;
    public static enum IntakePower {
        ON,
        REVERSE,
        OFF,
    }
    private IntakePower power;

    public IntakeCommand(Robot robot, IntakePower power){
        this.intake = robot.getIntake();
        this.power = power;
    }


    @Override
    public void init() {
        switch (power) {
            case ON:
                this.intake.turnOn();
                break;
            case REVERSE:
                this.intake.turnOnReverse();
                break;
            case OFF:
                this.intake.turnOff();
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
