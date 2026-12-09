package org.firstinspires.ftc.teamcode.util.hardware;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;


public class Feeder {
    private final DcMotor feeder_motor;

    public Feeder(HardwareMap hardwareMap){
        feeder_motor = hardwareMap.get(DcMotor.class,"FeederMotor");
        feeder_motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        feeder_motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        feeder_motor.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    public void turnOn(){
        feeder_motor.setPower(0.10);
    }

    public void turnOff(){
        feeder_motor.setPower(0.0);
    }
}
