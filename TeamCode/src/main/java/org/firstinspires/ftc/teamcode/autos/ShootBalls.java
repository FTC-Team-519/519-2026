package org.firstinspires.ftc.teamcode.autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.teleop.HybridTeleOp;
import org.firstinspires.ftc.teamcode.util.AutoBase;
import org.firstinspires.ftc.teamcode.util.commands.actions.DriveInDirection;
import org.firstinspires.ftc.teamcode.util.commands.actions.FeederCommand;
import org.firstinspires.ftc.teamcode.util.commands.actions.OuttakePower;
import org.firstinspires.ftc.teamcode.util.commands.actions.TimerCommand;
import org.firstinspires.ftc.teamcode.util.commands.command_groups.SequentialCommandGroup;
import org.firstinspires.ftc.teamcode.util.hardware.Robot;

@Autonomous(name="Shoot Balls")
public class ShootBalls extends AutoBase {

    public static SequentialCommandGroup FeedForSeconds(double seconds, Telemetry telemetry, Robot robot){
        return new SequentialCommandGroup(
                telemetry,
                new FeederCommand(robot, FeederCommand.FeederPower.ON, 0.45),
                new TimerCommand(seconds, telemetry),
                new FeederCommand(robot, FeederCommand.FeederPower.OFF)
        );
    }

    public static SequentialCommandGroup shoot_balls(Telemetry telemetry, Robot robot) {
        return new SequentialCommandGroup(
                telemetry,
                new OuttakePower(robot, HybridTeleOp.MID_POWER, telemetry, true),
//                new TimerCommand(4.5, telemetry),
                FeedForSeconds(3, telemetry, robot),
                new OuttakePower(robot, HybridTeleOp.NO_POWER, telemetry, false)
        );
    }

    @Override
    public SequentialCommandGroup create_routine() {
        return shoot_balls(telemetry, robot);
    }
}
