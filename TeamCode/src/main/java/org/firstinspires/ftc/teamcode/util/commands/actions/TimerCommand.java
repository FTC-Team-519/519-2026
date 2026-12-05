package org.firstinspires.ftc.teamcode.util.commands.actions;

import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.util.commands.Command;

public class TimerCommand implements Command {

    private final double seconds;
    private final ElapsedTime timer;
    private final Telemetry telemetry;

    public TimerCommand(double seconds, Telemetry telemetry) {
        timer = new ElapsedTime(ElapsedTime.Resolution.SECONDS);
        this.seconds = seconds;
        this.telemetry = telemetry;
    }

    @Override
    public void init() {
        timer.reset();
    }

    @Override
    public void run() {
        telemetry.addData("time waiting", seconds);
        telemetry.addData("time remaining", timer.time() - seconds);
    }

    @Override
    public boolean isDone() {
        return timer.time() >= seconds;
    }

    @Override
    public void shutdown() {

    }
}
