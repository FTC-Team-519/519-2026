package org.firstinspires.ftc.teamcode.util.hardware;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.util.InputShapingSettings;

public class DriveTrain {
    private final DcMotor leftFrontDrive,leftBackDrive,rightFrontDrive,rightBackDrive;

    private final IMU_Wrapper imu;

    private InputShapingSettings movement_shaping = new InputShapingSettings(.06, .1, 3.15);
    private InputShapingSettings rotation_shaping = new InputShapingSettings(.06, .1, 3);

    public DriveTrain(HardwareMap hardwareMap, IMU_Wrapper imu) {
        this.imu = imu;

        leftFrontDrive = hardwareMap.get(DcMotor.class, "frontLeft");
        rightFrontDrive = hardwareMap.get(DcMotor.class, "frontRight");
        leftBackDrive = hardwareMap.get(DcMotor.class, "backLeft");
        rightBackDrive = hardwareMap.get(DcMotor.class, "backRight");

        leftFrontDrive.setDirection(DcMotor.Direction.REVERSE);
        leftBackDrive.setDirection(DcMotor.Direction.REVERSE);
        rightFrontDrive.setDirection(DcMotor.Direction.FORWARD);
        rightBackDrive.setDirection(DcMotor.Direction.FORWARD);

        leftFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBackDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBackDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        // This uses RUN_USING_ENCODER to be more accurate.   If you don't have the encoder
        // wires, you should remove these
        leftFrontDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightFrontDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        leftBackDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightBackDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }


    public void setLeftFrontPower(double power) {
        leftFrontDrive.setPower(power);
    }
    public void setLeftBackPower(double power) {
        leftBackDrive.setPower(power);
    }
    public void setRightFrontPower(double power) {
        rightFrontDrive.setPower(power);
    }
    public void setRightBackPower(double power) {
        rightBackDrive.setPower(power);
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
        return(leftFrontDrive.getTargetPosition()==position && leftBackDrive.getTargetPosition()==position &&
                rightFrontDrive.getTargetPosition()==position && rightBackDrive.getTargetPosition()==position);
    }

    //TODO! fix for motors we are actually using
    public static double getCountsPerInchForDriveMotors() {
        final double     COUNTS_PER_MOTOR_REV    = 384.5  ;    // eg: Using 5203 Yellowjacket 435 RPM w/ given encoder
        final double     DRIVE_GEAR_REDUCTION    = 2.0 ;     // Simple Bevel Gear ratio is 2:1
        final double     WHEEL_DIAMETER_INCHES   = 4;     // For figuring circumference
        return (COUNTS_PER_MOTOR_REV * DRIVE_GEAR_REDUCTION) / (WHEEL_DIAMETER_INCHES * Math.PI) / 2 / (14.6/12);
    }

    public void setDriveMode(DcMotor.RunMode mode) {
        leftFrontDrive.setMode(mode);
        rightFrontDrive.setMode(mode);
        leftBackDrive.setMode(mode);
        rightBackDrive.setMode(mode);
    }

    public void setLeftDrivePower(double power) {
        leftFrontDrive.setPower(power);
        leftBackDrive.setPower(power);
    }

    public void setRightDrivePower(double power) {
        rightFrontDrive.setPower(power);
        rightBackDrive.setPower(power);
    }

    public void setAllDrivePower(double power) {
        setLeftDrivePower(power);
        setRightDrivePower(power);
    }

    public void setStrafeLeftPower(double power){
        leftFrontDrive.setPower(-power);
        leftBackDrive.setPower(power);
        rightFrontDrive.setPower(power);
        rightBackDrive.setPower(-power);
    }

    public void setStrafeRightPower(double power){
        leftFrontDrive.setPower(power);
        leftBackDrive.setPower(-power);
        rightFrontDrive.setPower(-power);
        rightBackDrive.setPower(power);
    }

    public void setRotationClockwiseReset(int pos) {
        leftFrontDrive.setTargetPosition(leftFrontDrive.getCurrentPosition()-pos);
        leftBackDrive.setTargetPosition(leftBackDrive.getCurrentPosition()-pos);
        rightFrontDrive.setTargetPosition(rightFrontDrive.getCurrentPosition()+pos);
        rightBackDrive.setTargetPosition(rightBackDrive.getCurrentPosition()+pos);
        setDriveMode(DcMotor.RunMode.RUN_TO_POSITION);
    }

    public void setRotationClockwise(int pos) {
        leftFrontDrive.setTargetPosition(leftFrontDrive.getCurrentPosition()-pos);
        leftBackDrive.setTargetPosition(leftBackDrive.getCurrentPosition()-pos);
        rightFrontDrive.setTargetPosition(rightFrontDrive.getCurrentPosition()+pos);
        rightBackDrive.setTargetPosition(rightBackDrive.getCurrentPosition()+pos);
    }

    public void setDriveTargetPosition(int position) {
        leftFrontDrive.setTargetPosition(position);
        rightFrontDrive.setTargetPosition(position);
        leftBackDrive.setTargetPosition(position);
        rightBackDrive.setTargetPosition(position);
    }

    public void rotateClockwise(double speed) {
        leftFrontDrive.setPower(speed);
        rightFrontDrive.setPower(-speed);
        leftBackDrive.setPower(speed);
        rightBackDrive.setPower(-speed);
    }

    public void rotateCounterClockwise(double speed) {
        leftFrontDrive.setPower(-speed);
        rightFrontDrive.setPower(speed);
        leftBackDrive.setPower(-speed);
        rightBackDrive.setPower(speed);
    }

    public boolean atDriveTargetPosition(int epsilon) {
        return Math.abs(leftFrontDrive.getCurrentPosition()-leftFrontDrive.getTargetPosition())<=epsilon &&
                Math.abs(rightFrontDrive.getCurrentPosition()-rightFrontDrive.getTargetPosition())<=epsilon &&
                Math.abs(leftBackDrive.getCurrentPosition()-leftBackDrive.getTargetPosition())<=epsilon &&
                Math.abs(rightBackDrive.getCurrentPosition()-rightBackDrive.getTargetPosition())<=epsilon;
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
                rightFrontDrive.getCurrentPosition() >= rightFrontDrive.getTargetPosition() &&
                leftBackDrive.getCurrentPosition() >= leftBackDrive.getTargetPosition() &&
                rightBackDrive.getCurrentPosition() >= rightBackDrive.getTargetPosition());
    }

    public boolean atDriveTargetPositionBackward() {
        return(leftFrontDrive.getCurrentPosition() <= leftFrontDrive.getTargetPosition() &&
                rightFrontDrive.getCurrentPosition() <= rightFrontDrive.getTargetPosition() &&
                leftBackDrive.getCurrentPosition() <= leftBackDrive.getTargetPosition() &&
                rightBackDrive.getCurrentPosition() <= rightBackDrive.getTargetPosition());
    }

    // Thanks to FTC16072 for sharing this code!!
    public void raw_drive(double forward, double right, double rotate) {
        // This calculates the power needed for each wheel based on the amount of forward,
        // strafe right, and rotate
        double frontLeftPower = forward + right + rotate;
        double frontRightPower = forward - right - rotate;
        double backRightPower = forward + right - rotate;
        double backLeftPower = forward - right + rotate;

        double maxPower = 1.0;
        double maxSpeed = 1.0;  // make this slower for outreaches

        // This is needed to make sure we don't pass > 1.0 to any wheel
        // It allows us to keep all of the motors in proportion to what they should
        // be and not get clipped
        maxPower = Math.max(maxPower, Math.abs(frontLeftPower));
        maxPower = Math.max(maxPower, Math.abs(frontRightPower));
        maxPower = Math.max(maxPower, Math.abs(backRightPower));
        maxPower = Math.max(maxPower, Math.abs(backLeftPower));

        // We multiply by maxSpeed so that it can be set lower for outreaches
        // When a young child is driving the robot, we may not want to allow full
        // speed.
        this.setLeftFrontPower(maxSpeed * (frontLeftPower / maxPower));
        this.setRightFrontPower(maxSpeed * (frontRightPower / maxPower));
        this.setLeftBackPower(maxSpeed * (backLeftPower / maxPower));
        this.setRightBackPower(maxSpeed * (backRightPower / maxPower));
    }

    public void drive(double forward, double right, double rotate) {
        this.raw_drive(
                movement_shaping.deadzone_and_smoothstep(forward),
                movement_shaping.deadzone_and_smoothstep(right),
                rotation_shaping.deadzone_and_smoothstep(rotate)
        );
    }

    // This routine drives the robot field relative
    public void driveFieldRelative(double forward, double right, double rotate) {
        // First, convert direction being asked to drive to polar coordinates
        double theta = Math.atan2(forward, right);
        double r = Math.hypot(right, forward);

        // Second, rotate angle by the angle the robot is pointing
        theta = AngleUnit.normalizeRadians(theta - imu.getYaw());

        // Third, convert back to cartesian
        double newForward = r * Math.sin(theta);
        double newRight = r * Math.cos(theta);

        // Finally, call the drive method with robot relative forward and right amounts
        drive(newForward, newRight, rotate);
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
