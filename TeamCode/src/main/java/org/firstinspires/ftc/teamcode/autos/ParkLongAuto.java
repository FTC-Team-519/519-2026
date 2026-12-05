package org.firstinspires.ftc.teamcode.autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.util.AutoBase;
import org.firstinspires.ftc.teamcode.util.commands.actions.DriveInDirection;
import org.firstinspires.ftc.teamcode.util.commands.command_groups.SequentialCommandGroup;
import org.firstinspires.ftc.teamcode.util.hardware.Robot;

@Autonomous(name="Park long")
public class ParkLongAuto extends AutoBase {

    public static SequentialCommandGroup park_long(Telemetry telemetry, Robot robot){
        return new SequentialCommandGroup(
                telemetry,


                new DriveInDirection(robot, 12    , DriveInDirection.BACKWARDS, 1.0),
                new DriveInDirection(robot, 12 * 4  + 5, DriveInDirection.LEFT, 1.0),

                new DriveInDirection(robot, 12 * 6, DriveInDirection.BACKWARDS, 1.0)
        );
    }

    @Override
    public SequentialCommandGroup create_routine() {
        return park_long(telemetry, robot);
    }
}
