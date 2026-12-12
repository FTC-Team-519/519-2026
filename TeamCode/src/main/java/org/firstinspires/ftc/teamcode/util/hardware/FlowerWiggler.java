package org.firstinspires.ftc.teamcode.util.hardware;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class FlowerWiggler {
    private final Servo bar;


    public static final double UP = 0.5;
    public static final double DOWN = 0.85;
    public FlowerWiggler(HardwareMap hardwareMap){
        this.bar = hardwareMap.servo.get("FlowerWiggler");
        this.bar.setDirection(Servo.Direction.FORWARD);
        this.put_up();
    }

    public void put_up(){
        this.bar.setPosition(UP);
    }

    public void put_down(){
        this.bar.setPosition(DOWN);
    }

    public boolean is_up(){
        return this.bar.getPosition() == UP;
    }

    public void setPosition(double position) {
        bar.setPosition(position);
    }

    public double getPosition() {
        return bar.getPosition();
    }
}
