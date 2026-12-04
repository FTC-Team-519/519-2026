package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "RobotCentricTeleOp")
public class RobotCentricTeleOp extends HybridTeleOp{
    @Override
    public boolean is_field_centric() {
        return false;
    }
}
