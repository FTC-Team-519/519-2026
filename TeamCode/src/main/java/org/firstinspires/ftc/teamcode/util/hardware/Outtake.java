package org.firstinspires.ftc.teamcode.util.hardware;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;


public class Outtake {
    private final DcMotorEx flywheelMotor;
    private double desired_rpm = 0;

    public Outtake(HardwareMap hardwareMap) {
        flywheelMotor = hardwareMap.get(DcMotorEx.class, "FlywheelMotor");
        flywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public void set_rpm(double rpm) {
        this.desired_rpm = rpm;
        flywheelMotor.setVelocity(2 * Math.PI * rpm / 60, AngleUnit.RADIANS);
    }

    public double get_rpm() {
        return flywheelMotor.getVelocity(AngleUnit.RADIANS) * 60 / (2.0 * Math.PI);
    }

    public double get_desired_rpm() {
        return desired_rpm;
    }
}