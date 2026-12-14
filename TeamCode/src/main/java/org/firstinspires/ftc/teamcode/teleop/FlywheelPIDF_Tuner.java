package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import org.firstinspires.ftc.teamcode.util.OpModeBase;
import org.firstinspires.ftc.teamcode.util.hardware.Outtake;

@TeleOp(name = "Flywheel PIDF Tuner")
public class FlywheelPIDF_Tuner extends OpModeBase {

    public static final double COURSE_MOVEMENT = 5;
    public static final double FINE_MOVEMENT = .5;


    private enum Setting {
        POSITION,
        INTEGRAL,
        DERIVATIVE,
        FEEDFORWARD,
    }

    private Setting selected_setting = Setting.POSITION;

    @Override
    public void loop() {
        Outtake outtake = this.robot.getOuttake();
        PIDFCoefficients pidf = outtake.get_pidf();

        if (gamepad1.leftBumperWasPressed()){
            switch (selected_setting) {
                case POSITION:
                    selected_setting = Setting.INTEGRAL;
                    break;
                case INTEGRAL:
                    selected_setting = Setting.DERIVATIVE;
                    break;
                case DERIVATIVE:
                    selected_setting = Setting.FEEDFORWARD;
                    break;
                case FEEDFORWARD:
                    selected_setting = Setting.POSITION;
                    break;
            }
        }

        if (gamepad1.rightBumperWasPressed()){
            switch (selected_setting) {
                case POSITION:
                    selected_setting = Setting.FEEDFORWARD;
                    break;
                case INTEGRAL:
                    selected_setting = Setting.POSITION;
                    break;
                case DERIVATIVE:
                    selected_setting = Setting.INTEGRAL;
                    break;
                case FEEDFORWARD:
                    selected_setting = Setting.DERIVATIVE;
                    break;
            }
        }

        if (gamepad1.dpadUpWasPressed()){
            update_pidf_by(pidf, selected_setting, COURSE_MOVEMENT);
        }
        if (gamepad1.dpadDownWasPressed()){
            update_pidf_by(pidf, selected_setting, -COURSE_MOVEMENT);
        }
        if (gamepad1.dpadRightWasPressed()){
            update_pidf_by(pidf, selected_setting, FINE_MOVEMENT);
        }
        if (gamepad1.dpadLeftWasPressed()){
            update_pidf_by(pidf, selected_setting, -FINE_MOVEMENT);
        }

        outtake.set_pidf(pidf);

        if (gamepad1.aWasPressed()){
            outtake.set_rpm(HybridTeleOp.NO_POWER);
        }
        if (gamepad1.bWasPressed()){
            outtake.set_rpm(HybridTeleOp.HIGH_POWER);
        }

        telemetry.addLine("======= FLYWHEEL PIDF TUNER =======");

        telemetry.addLine();
        telemetry.addLine("PIDF VALUES");
        telemetry.addData("p", pidf.p);
        telemetry.addData("i", pidf.i);
        telemetry.addData("d", pidf.d);
        telemetry.addData("f", pidf.f);

        telemetry.addLine();
        telemetry.addLine("PIDF SETTING");
        telemetry.addData("setting", selected_setting);

        telemetry.addLine();
        telemetry.addLine("FLYWHEEL RPM");
        telemetry.addData("target rpm", outtake.get_desired_rpm());
        telemetry.addData("current rpm", outtake.get_rpm());
    }

    private void update_pidf_by(PIDFCoefficients pidf, Setting setting, double delta){
        switch (setting) {
            case POSITION:
                pidf.p += delta;
                break;
            case INTEGRAL:
                pidf.i += delta;
                break;
            case DERIVATIVE:
                pidf.d += delta;
                break;
            case FEEDFORWARD:
                pidf.f += delta;
                break;
        }
    }
}
