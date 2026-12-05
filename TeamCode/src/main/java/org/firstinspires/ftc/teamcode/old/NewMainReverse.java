// package org.firstinspires.ftc.teamcode;
// 
// import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// import com.qualcomm.robotcore.hardware.DcMotor;
// import com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior;
// import com.qualcomm.robotcore.hardware.Servo;
// 
// @TeleOp(name = "Driving_Code_New_BackAsFront", group = "DRIVE")
// public class NewMainReverse extends LinearOpMode {
// 
//     // Drive motors
//     private DcMotor FL, FR, BL, BR;
// 
//     // Intake / Outtake
//     private DcMotor intakeMotor;
//     private DcMotor outtakeMotor;
// 
//     // Servos (Gamepad 2)
//     private Servo servo1;
//     private Servo servo2;
//     private Servo servo3;
// 
//     // Toggle states
//     private boolean intakeOn = false;
//     private boolean outtakeOn = false;
// 
//     private boolean servo1On = false;
//     private boolean servo2On = false;
//     private boolean servo3On = false;
// 
//     // Previous button states (edge detection)
//     private boolean prevA1 = false;
//     private boolean prevY2 = false;
//     private boolean prevA2 = false;
//     private boolean prevB2 = false;
//     private boolean prevX2 = false;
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
// 
//         servo1 = hardwareMap.get(Servo.class, "servo1");
//         servo2 = hardwareMap.get(Servo.class, "servo2");
//         servo3 = hardwareMap.get(Servo.class, "servo3");
// 
//         // Reverse left side motors
//         FL.setDirection(DcMotor.Direction.REVERSE);
//         BL.setDirection(DcMotor.Direction.REVERSE);
// 
//         // ---- BRAKE MODE ----
//         FL.setZeroPowerBehavior(ZeroPowerBehavior.BRAKE);
//         FR.setZeroPowerBehavior(ZeroPowerBehavior.BRAKE);
//         BL.setZeroPowerBehavior(ZeroPowerBehavior.BRAKE);
//         BR.setZeroPowerBehavior(ZeroPowerBehavior.BRAKE);
//         intakeMotor.setZeroPowerBehavior(ZeroPowerBehavior.BRAKE);
//         outtakeMotor.setZeroPowerBehavior(ZeroPowerBehavior.BRAKE);
// 
//         telemetry.addLine("Ready: GP1 = Drive + Intake | GP2 = Outtake + Servos");
//         telemetry.update();
// 
//         waitForStart();
// 
//         while (opModeIsActive()) {
// 
//             // ======================
//             // GAMEPAD 1: MECANUM DRIVE (Back-as-Front)
//             // ======================
//             double y  = -gamepad1.left_stick_y;
//             double x  = -gamepad1.left_stick_x;
//             double rx = -gamepad1.right_stick_x;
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
//             double driveScale = 1.0;
//             if (gamepad1.left_bumper || gamepad2.left_bumper) driveScale = 0.85;
//             if (gamepad1.right_bumper || gamepad2.right_bumper) driveScale = 0.75;
// 
//             FL.setPower(-flPower * driveScale);
//             FR.setPower(-frPower * driveScale);
//             BL.setPower(-blPower * driveScale);
//             BR.setPower(-brPower * driveScale);
// 
//             // ======================
//             // GAMEPAD 1: INTAKE
//             // ======================
//             if (gamepad1.a && !prevA1) {
//                 intakeOn = !intakeOn;
//             }
//             prevA1 = gamepad1.a;
// 
//             intakeMotor.setPower(intakeOn ? 1.0 : 0.0);
// 
//             // ======================
//             // GAMEPAD 2: OUTTAKE
//             // ======================
//             if (gamepad2.y && !prevY2) {
//                 outtakeOn = !outtakeOn;
//             }
//             prevY2 = gamepad2.y;
// 
//             outtakeMotor.setPower(outtakeOn ? 0.95 : 0.0);
// 
//             // ======================
//             // GAMEPAD 2: SERVOS
//             // ======================
//             if (gamepad2.a && !prevA2) servo1On = !servo1On;
//             if (gamepad2.b && !prevB2) servo2On = !servo2On;
//             if (gamepad2.x && !prevX2) servo3On = !servo3On;
// 
//             prevA2 = gamepad2.a;
//             prevB2 = gamepad2.b;
//             prevX2 = gamepad2.x;
// 
//             servo1.setPosition(servo1On ? 1.0 : 0.0);
//             servo2.setPosition(servo2On ? 1.0 : 0.0);
//             servo3.setPosition(servo3On ? 1.0 : 0.0);
// 
//             // ======================
//             // TELEMETRY
//             // ======================
//             telemetry.addData("Intake", intakeOn ? "ON" : "OFF");
//             telemetry.addData("Outtake", outtakeOn ? "ON" : "OFF");
//             telemetry.addData("Servo 1", servo1On ? "ON" : "OFF");
//             telemetry.addData("Servo 2", servo2On ? "ON" : "OFF");
//             telemetry.addData("Servo 3", servo3On ? "ON" : "OFF");
//             telemetry.addData("Drive Scale", driveScale);
//             telemetry.update();
//         }
//     }
// }
// 