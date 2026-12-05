package org.firstinspires.ftc.teamcode.util;

public class InputShapingSettings {
    public double deadzone;
    public double start_value;
    public double steepness;

    public InputShapingSettings(double deadzone, double start_value, double steepness){
        this.deadzone = deadzone;
        this.start_value = start_value;
        this.steepness = steepness;
    }

    /*
    deadzone and steepness should be tuned to the driver's liking
    start_value should the minimum power needed to get the robot moving
     */
    public double deadzone_and_smoothstep(double raw_value){
        if (Math.abs(raw_value) < deadzone){
            return 0.0d;
        }
        double output = (Math.abs(raw_value) - deadzone)/(1.0 - deadzone);
        output = Math.pow(output, steepness);
        output *= (1-start_value);
        output += start_value;
        if (raw_value < 0.0) {
            output *= -1;
        }
        return output;
    }
}
