// package org.firstinspires.ftc.teamcode;
// 
// import android.util.Size;
// import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// import com.qualcomm.robotcore.hardware.DcMotor;
// 
// import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
// import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
// import org.firstinspires.ftc.vision.VisionPortal;
// import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
// import org.firstinspires.ftc.vision.apriltag.AprilTagGameDatabase;
// import org.firstinspires.ftc.vision.apriltag.AprilTagLibrary;
// import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
// 
// @Autonomous(name = "Encoder_Auton_Template", group = "AUTO")
// public class Encoder_Auton_Template extends LinearOpMode {
// 
//     private DcMotor FR, BR, BL, FL;
// 
//     // AprilTag detection
//     AprilTagProcessor myTagProcessor;
//     java.util.List<AprilTagDetection> detections;
// 
//     @Override
//     public void runOpMode() {
// 
//         // -------------------------
//         // Hardware Map
//         // -------------------------
//         FR = hardwareMap.get(DcMotor.class, "FR");
//         BR = hardwareMap.get(DcMotor.class, "BR");
//         BL = hardwareMap.get(DcMotor.class, "BL");
//         FL = hardwareMap.get(DcMotor.class, "FL");
// 
//         FR.setDirection(DcMotor.Direction.REVERSE);
//         BR.setDirection(DcMotor.Direction.REVERSE);
// 
//         FL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         FR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         BL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//         BR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
// 
//         // Set to encoder mode
//         FL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         FR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         BL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         BR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
// 
//         FL.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//         FR.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//         BL.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//         BR.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
// 
//         // -------------------------
//         // Init AprilTag Vision
//         // -------------------------
//         initVision();
// 
//         telemetry.addLine("Initialized — scanning for AprilTags...");
//         telemetry.update();
// 
//         String tagName = "NONE";
// 
//         // -------------------------
//         // PRE-START DETECTION LOOP
//         // -------------------------
//         while (!isStarted() && !isStopRequested()) {
// 
//             detections = myTagProcessor.getDetections();
// 
//             if (detections.size() > 0) {
//                 AprilTagDetection det = detections.get(0);
//                 if (det.metadata != null) tagName = det.metadata.name;
//                 else tagName = "ID_" + det.id;
//             }
// 
//             telemetry.addData("DETECTED TAG:", tagName);
//             telemetry.update();
//         }
// 
//         waitForStart();
// 
//         // --------------------------
//         // RUN AUTON ACCORDING TO TAG
//         // --------------------------
// 
//         if (tagName.equals("Obelisk_PGP")) {
//             forward(1000, 0.3);
//         }
//         else if (tagName.equals("Obelisk_PPG")) {
//             strafeRight(800, 0.3);
//         }
//         else if (tagName.equals("Obelisk_GPP")) {
//             forward(500, 0.3);
//             strafeLeft(800, 0.3);
//         }
//         else {
//             forward(800, 0.3);
//         }
// 
//         stopMotors();
//         sleep(500);
// 
//         telemetry.addLine("Autonomous Complete.");
//         telemetry.update();
//     }
// 
//     // =========================================================
//     // MOVEMENT FUNCTIONS (ENCODER BASED)
//     // =========================================================
// 
//     private void forward(int ticks, double power) {
//         move(ticks, ticks, ticks, ticks, power);
//     }
// 
//     private void strafeRight(int ticks, double power) {
//         move(ticks, -ticks, -ticks, ticks, power);
//     }
// 
//     private void strafeLeft(int ticks, double power) {
//         move(-ticks, ticks, ticks, -ticks, power);
//     }
// 
//     private void move(int fl, int fr, int bl, int br, double power) {
// 
//         FL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         FR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         BL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//         BR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
// 
//         FL.setTargetPosition(fl);
//         FR.setTargetPosition(fr);
//         BL.setTargetPosition(bl);
//         BR.setTargetPosition(br);
// 
//         FL.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//         FR.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//         BL.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//         BR.setMode(DcMotor.RunMode.RUN_TO_POSITION);
// 
//         FL.setPower(power);
//         FR.setPower(power);
//         BL.setPower(power);
//         BR.setPower(power);
// 
//         while (opModeIsActive() &&
//                 (FL.isBusy() || FR.isBusy() || BL.isBusy() || BR.isBusy())) {
//             idle();
//         }
//     }
// 
//     private void stopMotors() {
//         FL.setPower(0);
//         FR.setPower(0);
//         BL.setPower(0);
//         BR.setPower(0);
//     }
// 
//     // =========================================================
//     // VISION INIT
//     // =========================================================
//     private void initVision() {
// 
//         VisionPortal.Builder vp = new VisionPortal.Builder();
//         AprilTagProcessor.Builder at = new AprilTagProcessor.Builder();
// 
//         AprilTagLibrary tags = AprilTagGameDatabase.getCurrentGameTagLibrary();
//         at.setTagLibrary(tags);
// 
//         at.setDrawTagID(true);
//         at.setDrawTagOutline(true);
// 
//         myTagProcessor = at.build();
// 
//         vp.setCamera(hardwareMap.get(WebcamName.class, "Webcam 1"));
//         vp.setCameraResolution(new Size(640, 480));
//         vp.addProcessor(myTagProcessor);
//         vp.enableLiveView(true);
// 
//         vp.build();
//     }
// }
// 