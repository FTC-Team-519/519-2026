package org.firstinspires.ftc.teamcode.autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.util.AutoBase;
import org.firstinspires.ftc.teamcode.util.commands.actions.DriveInDirection;
import org.firstinspires.ftc.teamcode.util.commands.command_groups.SequentialCommandGroup;
import org.firstinspires.ftc.teamcode.util.hardware.Robot;

@Autonomous(name="Park short")
public class ParkShortAuto extends AutoBase {


    public static final double SPEED = 0.80;

    public static SequentialCommandGroup park_short(Telemetry telemetry, Robot robot){
        return new SequentialCommandGroup(
                telemetry,

                new DriveInDirection(robot, 12    , DriveInDirection.BACKWARDS, SPEED),
                new DriveInDirection(robot, 12 * 4  + 8, DriveInDirection.RIGHT, SPEED)
        );
    }

    //Ben was here
    @Override
    public SequentialCommandGroup create_routine() {
        return park_short(telemetry, robot);
    }
}