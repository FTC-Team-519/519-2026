package org.firstinspires.ftc.teamcode.autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.util.AutoBase;
import org.firstinspires.ftc.teamcode.util.commands.actions.TimerCommand;
import org.firstinspires.ftc.teamcode.util.commands.command_groups.SequentialCommandGroup;

@Autonomous(name = "Shoot and Park Short")
public class ShootAndParkShort extends AutoBase {
    public final static double WAIT = 15; //in seconds

    @Override
    public SequentialCommandGroup create_routine() {
        return new SequentialCommandGroup(
                telemetry,
                    new TimerCommand(WAIT, telemetry),
                    Shoot4Balls.shoot(telemetry, robot),
                    ParkShortAuto.park_short(telemetry, robot)
                );
    }
}
