package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "FieldCentricTeleOp")
public class FieldCentricTeleOp extends HybridTeleOp{
    @Override
    public boolean is_field_centric() {
        return true;
    }
}
