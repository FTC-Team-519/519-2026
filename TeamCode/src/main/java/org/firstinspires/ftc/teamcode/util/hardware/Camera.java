package org.firstinspires.ftc.teamcode.util.hardware;

import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

import java.util.List;

import static org.firstinspires.ftc.vision.apriltag.AprilTagGameDatabase.getCurrentGameTagLibrary;

public class Camera {
    private final AprilTagProcessor camera;
    private final VisionPortal visionPortal;

    public Camera(HardwareMap hardwareMap) {
        camera = AprilTagProcessor.easyCreateWithDefaults(); // create our processor
        visionPortal = new VisionPortal.Builder()
                .setCamera(hardwareMap.get(WebcamName.class, "Webcam 1"))
                .addProcessor(camera)
                .setLiveViewContainerId(0)
                .build();
//        visionPortal.resumeStreaming(); // start streaming because it may have been stopped logically
    }

    public List<AprilTagDetection> detections(){
        return this.camera.getDetections();
    }


}
