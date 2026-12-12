package org.firstinspires.ftc.teamcode.autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.teleop.BasicTeleOp;
import org.firstinspires.ftc.teamcode.util.AutoBase;
import org.firstinspires.ftc.teamcode.util.commands.actions.*;
import org.firstinspires.ftc.teamcode.util.commands.command_groups.SequentialCommandGroup;
import org.firstinspires.ftc.teamcode.util.hardware.Robot;

@Autonomous(name="Shoot4Balls")
public class Shoot4Balls extends AutoBase {

    public static SequentialCommandGroup FeedForSeconds(double seconds, Telemetry telemetry, Robot robot){
        return new SequentialCommandGroup(
                telemetry,
                    new FeederCommand(robot, true),
                    new TimerCommand(seconds, telemetry),
                    new FeederCommand(robot, false)
        );
    }

    public static SequentialCommandGroup IntakeForSeconds(double seconds, Telemetry telemetry, Robot robot){
        return new SequentialCommandGroup(
                telemetry,
                new IntakeCommand(robot, true),
                new TimerCommand(seconds, telemetry),
                new IntakeCommand(robot, false)
        );
    }

    public static SequentialCommandGroup shoot(Telemetry telemetry, Robot robot) {
        return new SequentialCommandGroup(
                telemetry,
                //start of commands
                new OuttakePower(robot, BasicTeleOp.MID_POWER, telemetry),

                //first ball
                new TimerCommand(1, telemetry),
                FeedForSeconds(.90, telemetry, robot),

                //second ball
                new WaitForOuttakeToGetToSpeed(robot, telemetry),
                new TimerCommand(1.5, telemetry),
                FeedForSeconds(1.25, telemetry, robot),

                //intaking for 3rd ball
                IntakeForSeconds(.25, telemetry, robot),
                FeedForSeconds(2, telemetry, robot),
                //4th ball
                IntakeForSeconds(.25, telemetry, robot),
                FeedForSeconds(3, telemetry, robot),

                new OuttakePower(robot, BasicTeleOp.NO_POWER, telemetry, false)
        );
    }

    @Override
    public SequentialCommandGroup create_routine() {
        return shoot(telemetry, robot);
    }
}
