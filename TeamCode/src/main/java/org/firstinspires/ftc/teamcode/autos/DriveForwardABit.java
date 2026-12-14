package org.firstinspires.ftc.teamcode.autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.util.AutoBase;
import org.firstinspires.ftc.teamcode.util.commands.actions.DriveInDirection;
import org.firstinspires.ftc.teamcode.util.commands.command_groups.SequentialCommandGroup;

@Autonomous(name="Drive Forward To Park")
public class DriveForwardABit extends AutoBase {

    @Override
    public SequentialCommandGroup create_routine() {
        return new SequentialCommandGroup(
                telemetry,
                new DriveInDirection(robot, 12 * 1, DriveInDirection.BACKWARDS, 0.5),
                new DriveInDirection(robot, 6, DriveInDirection.LEFT, 0.5),
                new DriveInDirection(robot, 12 * 2.5, DriveInDirection.BACKWARDS, 0.5)
        );
    }
}
