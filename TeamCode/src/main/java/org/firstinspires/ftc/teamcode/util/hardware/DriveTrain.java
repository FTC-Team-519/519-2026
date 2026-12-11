package org.firstinspires.ftc.teamcode.util.hardware;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.util.InputShapingSettings;

public class DriveTrain {
    public final static double BACK_MOTOR_ADJUSTMENT = 0.97;

    private final DcMotor leftFrontDrive,leftBackDrive,rightFrontDrive,rightBackDrive;


    private InputShapingSettings movement_shaping = new InputShapingSettings(.06, .15, 2);
    private InputShapingSettings rotation_shaping = new InputShapingSettings(.06, .1, 2.5);

    public DriveTrain(HardwareMap hardwareMap) {
        leftFrontDrive = hardwareMap.get(DcMotor.class, "leftFront");
        leftBackDrive = hardwareMap.get(DcMotor.class, "leftBack");
        rightFrontDrive = hardwareMap.get(DcMotor.class, "rightFront");
        rightBackDrive = hardwareMap.get(DcMotor.class, "rightBack");

        leftFrontDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        leftBackDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightFrontDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightBackDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);


        leftFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBackDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBackDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


        leftFrontDrive.setDirection(DcMotor.Direction.REVERSE);
        leftBackDrive.setDirection(DcMotor.Direction.FORWARD);
        rightFrontDrive.setDirection(DcMotor.Direction.FORWARD);
        rightBackDrive.setDirection(DcMotor.Direction.REVERSE);
    }


    public void setLeftFrontPower(double power) {
        leftFrontDrive.setPower(power);
    }
    public void setLeftBackPower(double power) {
        leftBackDrive.setPower(power * BACK_MOTOR_ADJUSTMENT);
    }
    public void setRightFrontPower(double power) {
        rightFrontDrive.setPower(power);
    }
    public void setRightBackPower(double power) {
        rightBackDrive.setPower(power * BACK_MOTOR_ADJUSTMENT);
    }
    public DcMotor getLeftFrontDrive() {
        return leftFrontDrive;
    }
    public DcMotor getLeftBackDrive() {
        return leftBackDrive;
    }
    public DcMotor getRightFrontDrive() {
        return rightFrontDrive;
    }
    public DcMotor getRightBackDrive() {
        return rightBackDrive;
    }

    public boolean isTargetPositionsForDriveMotorsSet(int position) {
        return(leftFrontDrive.getTargetPosition()==position &&
                rightFrontDrive.getTargetPosition()==position);
    }

    //TODO! THIS IS OFF BY A LOT PROBABLY???
    public static double getCountsPerInchForDriveMotors() {
        final double     COUNTS_PER_MOTOR_REV    = 1425.1;    // eg: Using 5203 Yellowjacket 117 RPM w/ given encoder
        final double     DRIVE_GEAR_REDUCTION    = 2.0;     // Simple Bevel Gear ratio is 2:1
        final double     WHEEL_DIAMETER_INCHES   = 4;     // For figuring circumference
        return (COUNTS_PER_MOTOR_REV * DRIVE_GEAR_REDUCTION) / (WHEEL_DIAMETER_INCHES * Math.PI) / 4; //the two fixes things I guess?
    }

    public void setDriveMode(DcMotor.RunMode mode) {
        leftFrontDrive.setMode(mode);
        rightFrontDrive.setMode(mode);
        leftBackDrive.setMode(mode);
        rightBackDrive.setMode(mode);
    }

    public void setLeftDrivePower(double power) {
        setLeftFrontPower(power);
        setLeftBackPower(power);
    }

    public void setRightDrivePower(double power) {
        setRightFrontPower(power);
        setRightBackPower(power);
    }

    public void setAllDrivePower(double power) {
        setLeftDrivePower(power);
        setRightDrivePower(power);
    }

    public void setStrafeLeftPower(double power){
        setLeftFrontPower(-power);
        setLeftBackPower(power);
        setRightFrontPower(power);
        setRightBackPower(-power);
    }

    public void setStrafeRightPower(double power){
        setLeftFrontPower(power);
        setLeftBackPower(-power);
        setRightFrontPower(-power);
        setRightBackPower(power);
    }

    public void setRotationClockwiseReset(int pos) {
        leftFrontDrive.setTargetPosition(leftFrontDrive.getCurrentPosition()-pos);
        rightFrontDrive.setTargetPosition(rightFrontDrive.getCurrentPosition()+pos);
        setDriveMode(DcMotor.RunMode.RUN_TO_POSITION);
    }

    public void setRotationClockwise(int pos) {
        leftFrontDrive.setTargetPosition(leftFrontDrive.getCurrentPosition()-pos);
        rightFrontDrive.setTargetPosition(rightFrontDrive.getCurrentPosition()+pos);
    }

    public void setDriveTargetPosition(int position) {
        leftFrontDrive.setTargetPosition(position);
        rightFrontDrive.setTargetPosition(position);
    }

    public void rotateClockwise(double speed) {
        setLeftFrontPower(speed);
        setRightFrontPower(-speed);
        setLeftBackPower(speed);
        setRightBackPower(-speed);
    }

    public void rotateCounterClockwise(double speed) {
        setLeftFrontPower(-speed);
        setRightFrontPower(speed);
        setLeftBackPower(-speed);
        setRightBackPower(speed);
    }

    public boolean atDriveTargetPosition(int epsilon) {
        return Math.abs(leftFrontDrive.getCurrentPosition()-leftFrontDrive.getTargetPosition())<=epsilon &&
                Math.abs(rightFrontDrive.getCurrentPosition()-rightFrontDrive.getTargetPosition())<=epsilon;
    }

    public boolean atDriveTargetPosition(boolean isGoingForward) {
        if (isGoingForward) {
            return atDriveTargetPositionForward();
        }
        else {
            return atDriveTargetPositionBackward();
        }
    }

    public boolean atDriveTargetPositionForward() {
        return(leftFrontDrive.getCurrentPosition() >= leftFrontDrive.getTargetPosition() &&
                rightFrontDrive.getCurrentPosition() >= rightFrontDrive.getTargetPosition());
    }

    public boolean atDriveTargetPositionBackward() {
        return(leftFrontDrive.getCurrentPosition() <= leftFrontDrive.getTargetPosition() &&
                rightFrontDrive.getCurrentPosition() <= rightFrontDrive.getTargetPosition());
    }

    public void raw_drive(double x, double y, double rot){
        double lf_power = y + x + rot;
        double rf_power = y - x - rot;
        double lb_power = y + x - rot;
        double rb_power = y - x + rot;

        double max = 0.0;
        max = Math.max(Math.abs(lf_power), Math.abs(rf_power));
        max = Math.max(max, Math.abs(lb_power));
        max = Math.max(max, Math.abs(rb_power));

        if (max > 1.0) {
            lf_power /= max;
            rf_power /= max;
            lb_power /= max;
            rb_power /= max;
        }


        this.setLeftFrontPower(lf_power);
        this.setRightFrontPower(rf_power);
        this.setLeftBackPower(lb_power);
        this.setRightBackPower(rb_power);
    }

    public void drive(double forward, double right, double rotate) {
        this.raw_drive(
                movement_shaping.deadzone_and_smoothstep(forward),
                movement_shaping.deadzone_and_smoothstep(right),
                rotation_shaping.deadzone_and_smoothstep(rotate)
        );
    }

    public InputShapingSettings get_movement_shaping() {
        return movement_shaping;
    }

    public void set_movement_shaping(InputShapingSettings movement_shaping) {
        this.movement_shaping = movement_shaping;
    }

    public InputShapingSettings get_rotation_shaping() {
        return rotation_shaping;
    }

    public void set_rotation_shaping(InputShapingSettings rotation_shaping) {
        this.rotation_shaping = rotation_shaping;
    }
}