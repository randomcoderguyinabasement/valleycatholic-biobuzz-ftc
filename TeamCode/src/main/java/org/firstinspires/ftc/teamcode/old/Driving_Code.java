// package org.firstinspires.ftc.teamcode;
// 
// import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// import com.qualcomm.robotcore.hardware.DcMotor;
// 
// @TeleOp(name = "Driving_Code", group = "DRIVE")
// public class Driving_Code extends LinearOpMode {
// 
//     // Drive motors
//     private DcMotor FL, FR, BL, BR;
// 
//     // Intake / Outtake
//     private DcMotor intakeMotor;
//     private DcMotor outtakeMotor;
// 
//     // Belt motor
//     private DcMotor beltMotor;
// 
//     // Toggle states
//     private boolean intakeOn = false;
//     private boolean outtakeOn = false;
// 
//     // Outtake power toggles
//     private boolean highPowerOn = false; // RB → 0.95
//     private boolean lowPowerOn  = false; // LB → 0.75
// 
//     // Previous button states (edge detection)
//     private boolean prevA1=false, prevY1=false, prevRB1=false, prevLB1=false;
//     private boolean prevA2=false, prevY2=false, prevRB2=false, prevLB2=false;
// 
//     @Override
//     public void runOpMode() {
// 
//         // ---- HARDWARE MAP ----
//         FL = hardwareMap.get(DcMotor.class, "FL");
//         FR = hardwareMap.get(DcMotor.class, "FR");
//         BL = hardwareMap.get(DcMotor.class, "BL");
//         BR = hardwareMap.get(DcMotor.class, "BR");
// 
//         intakeMotor  = hardwareMap.get(DcMotor.class, "intakeMotor");
//         outtakeMotor = hardwareMap.get(DcMotor.class, "outtakeMotor");
//         beltMotor    = hardwareMap.get(DcMotor.class, "beltMotor");
// 
//         // Reverse left side for mecanum
//         FL.setDirection(DcMotor.Direction.REVERSE);
//         BL.setDirection(DcMotor.Direction.REVERSE);
// 
//         telemetry.addLine("Ready | Y=Outtake | Default=0.85 | RB=0.95 | LB=0.75");
//         telemetry.update();
// 
//         waitForStart();
// 
//         while (opModeIsActive()) {
// 
//             // ======================
//             // MECANUM DRIVE (GP1)
//             // ======================
//             double y  = -gamepad1.left_stick_y;
//             double x  =  gamepad1.left_stick_x;
//             double rx =  gamepad1.right_stick_x;
// 
//             double flPower = y + x + rx;
//             double frPower = y - x - rx;
//             double blPower = y - x + rx;
//             double brPower = y + x - rx;
// 
//             double max = Math.max(
//                     Math.max(Math.abs(flPower), Math.abs(frPower)),
//                     Math.max(Math.abs(blPower), Math.abs(brPower))
//             );
//             if (max > 1.0) {
//                 flPower /= max;
//                 frPower /= max;
//                 blPower /= max;
//                 brPower /= max;
//             }
// 
//             FL.setPower(-flPower);
//             FR.setPower(-frPower);
//             BL.setPower(-blPower);
//             BR.setPower(-brPower);
// 
//             // ======================
//             // BUTTON READS (BOTH GP)
//             // ======================
//             boolean bHeld = gamepad1.b || gamepad2.b; // reverse outtake
//             boolean xHeld = gamepad1.x || gamepad2.x; // belt
// 
//             boolean rbPressed =
//                     (gamepad1.right_bumper && !prevRB1) ||
//                     (gamepad2.right_bumper && !prevRB2);
// 
//             boolean lbPressed =
//                     (gamepad1.left_bumper && !prevLB1) ||
//                     (gamepad2.left_bumper && !prevLB2);
// 
//             // Intake toggle (A)
//             if ((gamepad1.a && !prevA1) || (gamepad2.a && !prevA2)) {
//                 intakeOn = !intakeOn;
//             }
// 
//             // Outtake toggle (Y)
//             if ((gamepad1.y && !prevY1) || (gamepad2.y && !prevY2)) {
//                 outtakeOn = !outtakeOn;
//             }
// 
//             // RB toggle → 0.95
//             if (rbPressed) {
//                 highPowerOn = !highPowerOn;
//                 if (highPowerOn) lowPowerOn = false;
//             }
// 
//             // LB toggle → 0.75
//             if (lbPressed) {
//                 lowPowerOn = !lowPowerOn;
//                 if (lowPowerOn) highPowerOn = false;
//             }
// 
//             // Update previous states
//             prevA1 = gamepad1.a;  prevA2 = gamepad2.a;
//             prevY1 = gamepad1.y;  prevY2 = gamepad2.y;
//             prevRB1 = gamepad1.right_bumper; prevRB2 = gamepad2.right_bumper;
//             prevLB1 = gamepad1.left_bumper;  prevLB2 = gamepad2.left_bumper;
// 
//             // ======================
//             // APPLY INTAKE
//             // ======================
//             intakeMotor.setPower(intakeOn ? 0.5 : 0.0);
// 
//             // ======================
//             // APPLY OUTTAKE
//             // ======================
//             double outtakePower = 0.0;
// 
//             if (bHeld) {
//                 outtakePower = -1.0; // reverse override
//             }
//             else if (outtakeOn) {
//                 if (highPowerOn) {
//                     outtakePower = 0.95; // RB
//                 } else if (lowPowerOn) {
//                     outtakePower = 0.75; // LB
//                 } else {
//                     outtakePower = 0.85; // DEFAULT
//                 }
//             }
// 
//             outtakeMotor.setPower(outtakePower);
// 
//             // ======================
//             // BELT
//             // ======================
//             beltMotor.setPower(xHeld ? 1.0 : 0.0);
// 
//             // ======================
//             // TELEMETRY
//             // ======================
//             telemetry.addData("Intake", intakeOn ? "ON" : "OFF");
//             telemetry.addData("Outtake", outtakeOn ? "ON" : "OFF");
//             telemetry.addData("Power Mode",
//                     highPowerOn ? "0.95 (RB)" :
//                     lowPowerOn  ? "0.75 (LB)" :
//                     "0.85 (Default)");
//             telemetry.addData("Reverse", bHeld ? "YES" : "NO");
//             telemetry.update();
//         }
//     }
// }
// 