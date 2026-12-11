package org.firstinspires.ftc.teamcode.util.hardware;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;


public class Feeder {
    private final DcMotor feeder_motor;

    public final double FEEDER_SPEED = 0.50;

    public Feeder(HardwareMap hardwareMap){
        feeder_motor = hardwareMap.get(DcMotor.class,"FeederMotor");
        feeder_motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        feeder_motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        feeder_motor.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    public void turnOn(){
        feeder_motor.setPower(FEEDER_SPEED);
    }

    public void turnOff(){
        feeder_motor.setPower(0.0);
    }

    public void turnOnReverse(){
        feeder_motor.setPower(-FEEDER_SPEED);
    }
}
