package org.firstinspires.ftc.teamcode.autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.util.AutoBase;
import org.firstinspires.ftc.teamcode.util.commands.command_groups.SequentialCommandGroup;

@Autonomous(name = "Shoot and Park Long")
public class ShootAndParkLong extends AutoBase {
    @Override
    public SequentialCommandGroup create_routine() {
        return new SequentialCommandGroup(
                telemetry,
                    Shoot4Balls.shoot(telemetry, robot),
                    ParkLongAuto.park_long(telemetry, robot)
                );
    }
}
