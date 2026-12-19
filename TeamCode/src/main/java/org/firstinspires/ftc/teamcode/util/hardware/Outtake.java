package org.firstinspires.ftc.teamcode.util.hardware;

import com.qualcomm.robotcore.hardware.*;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;


public class Outtake {
    private static final double TICKS_PER_REVOLUTION = 28;
    private final DcMotorEx flywheelMotor1, flywheelMotor2;

    private double desired_rpm = 0.0;

    public Outtake(HardwareMap hardwareMap){
        flywheelMotor1 = hardwareMap.get(DcMotorEx.class,"FlywheelMotorA");
        flywheelMotor2 = hardwareMap.get(DcMotorEx.class,"FlywheelMotorB");
        flywheelMotor1.setDirection(DcMotorSimple.Direction.REVERSE);
        flywheelMotor2.setDirection(DcMotorSimple.Direction.FORWARD);
        flywheelMotor1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        flywheelMotor2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        flywheelMotor1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheelMotor2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        set_pidf(new PIDFCoefficients(200, 1.0, 0, 0));
    }

    public void set_rpm(double rpm){
        flywheelMotor1.setVelocity(2*Math.PI*rpm/60, AngleUnit.RADIANS);
        flywheelMotor2.setVelocity(2*Math.PI*rpm/60, AngleUnit.RADIANS);
        desired_rpm = rpm;
    }

    public double get_rpm(){
        return flywheelMotor1.getVelocity(AngleUnit.RADIANS) * 60 / 2 / Math.PI;
    }

    public double get_desired_rpm(){
        return desired_rpm;
    }

    public PIDFCoefficients get_pidf() {
        return flywheelMotor1.getPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER);
    }


    public void set_pidf(PIDFCoefficients pidf) {
        flywheelMotor1.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidf);
        flywheelMotor2.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidf);
    }
}
