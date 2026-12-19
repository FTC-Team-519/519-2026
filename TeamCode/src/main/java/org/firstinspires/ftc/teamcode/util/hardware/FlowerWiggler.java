package org.firstinspires.ftc.teamcode.util.hardware;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class FlowerWiggler {
    private final Servo bar;


    public static final double UP = 0.50;
    public static final double DOWN = 0.22;

    private boolean is_up;
    public FlowerWiggler(HardwareMap hardwareMap){
        this.bar = hardwareMap.servo.get("FlowerWiggler");
        this.bar.setDirection(Servo.Direction.FORWARD);
        this.put_up();
        this.is_up = true;
    }

    public void put_up(){
        this.bar.setPosition(UP);
        this.is_up = true;
    }

    public void put_down(){
        this.bar.setPosition(DOWN);
        this.is_up = false;
    }

    public boolean is_up(){
        return this.is_up;
    }

    public void setPosition(double position) {
        bar.setPosition(position);
    }

    public double getPosition() {
        return bar.getPosition();
    }
}
