package org.firstinspires.ftc.teamcode.old;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "New Robot Code", group = "TeleOp")
public class New_Robot_Code extends LinearOpMode {

    // ---------------- DRIVE MOTORS ----------------
    private DcMotor FL, FR, BR, BL;

    // ---------------- OTHER MOTORS ----------------
    private DcMotor intakeMotor;
    private DcMotor outtakeMotor;

    // ---------------- SERVOS ----------------
    private Servo servo1; // kicker
    private Servo servo2; // gate 1
    private Servo servo3; // gate 2

    // ---------------- CONSTANTS ----------------
    private static final double KICKER_RETRACT = 0.4;
    private static final double KICKER_EXTEND  = 0.7;

    private static final double GATE_CLOSED = 0.0;

    // ---------------- TOGGLES ----------------
    private boolean intakeOn = false;
    private boolean outtakeOn = false;
    private boolean kickerExtended = false;

    // Edge detection (both controllers)
    private boolean prevB = false;
    private boolean prevX = false;
    private boolean prevY = false;

    @Override
    public void runOpMode() {

        // ---------------- HARDWARE MAP ----------------
        FL = hardwareMap.get(DcMotor.class, "FL");
        FR = hardwareMap.get(DcMotor.class, "FR");
        BR = hardwareMap.get(DcMotor.class, "BR");
        BL = hardwareMap.get(DcMotor.class, "BL");

        FL.setDirection(DcMotor.Direction.REVERSE);
        BL.setDirection(DcMotor.Direction.REVERSE);

        intakeMotor  = hardwareMap.get(DcMotor.class, "intakeMotor");
        outtakeMotor = hardwareMap.get(DcMotor.class, "outtakeMotor");

        servo1 = hardwareMap.get(Servo.class, "servo1");
        servo2 = hardwareMap.get(Servo.class, "servo2");
        servo3 = hardwareMap.get(Servo.class, "servo3");

        // Init positions
        servo1.setPosition(KICKER_RETRACT);
        servo2.setPosition(GATE_CLOSED);
        servo3.setPosition(GATE_CLOSED);
        outtakeMotor.setPower(0.0);
        intakeMotor.setPower(0.0);

        telemetry.addLine("Ready | GP1/GP2: B=Intake Toggle | X=Outtake Toggle | Y=Kicker Toggle");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {

            // ======================
            // MECANUM DRIVE (GP1)
            // ======================
            double y  = -gamepad1.left_stick_y;
            double x  =  gamepad1.left_stick_x;
            double rx =  gamepad1.right_stick_x;

            double flPower = y + x + rx;
            double frPower = y - x - rx;
            double blPower = y - x + rx;
            double brPower = y + x - rx;

            double max = Math.max(
                    Math.max(Math.abs(flPower), Math.abs(frPower)),
                    Math.max(Math.abs(blPower), Math.abs(brPower))
            );
            if (max > 1.0) {
                flPower /= max;
                frPower /= max;
                blPower /= max;
                brPower /= max;
            }

            FL.setPower(flPower);
            FR.setPower(frPower);
            BL.setPower(-blPower);   // ✅ correct
            BR.setPower(brPower);

            // ======================
            // COMBINED BUTTONS (either controller)
            // ======================
            boolean bNow = gamepad1.b || gamepad2.b;
            boolean xNow = gamepad1.x || gamepad2.x;
            boolean yNow = gamepad1.y || gamepad2.y;

            // =====================
            // INTAKE TOGGLE (B)
            // =====================
            if (bNow && !prevB) intakeOn = !intakeOn;
            prevB = bNow;
            intakeMotor.setPower(intakeOn ? -0.5 : 0.0);

            // =====================
            // OUTTAKE TOGGLE (X)
            // =====================
            if (xNow && !prevX) outtakeOn = !outtakeOn;
            prevX = xNow;
            outtakeMotor.setPower(outtakeOn ? 1.0 : 0.0);

            // =====================
            // KICKER TOGGLE (Y)
            // =====================
            if (yNow && !prevY) kickerExtended = !kickerExtended;
            prevY = yNow;
            servo1.setPosition(kickerExtended ? KICKER_EXTEND : KICKER_RETRACT);

            telemetry.addData("Intake", intakeOn ? "ON" : "OFF");
            telemetry.addData("Outtake", outtakeOn ? "ON" : "OFF");
            telemetry.addData("Kicker", kickerExtended ? "EXTENDED" : "RETRACTED");
            telemetry.update();
        }
    }
}
