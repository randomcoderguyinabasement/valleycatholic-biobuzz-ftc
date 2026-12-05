package org.firstinspires.ftc.teamcode.old;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

@TeleOp(name = "copy", group = "TeleOp")
public class copy extends LinearOpMode {

    // ---------------- DRIVE MOTORS ----------------
    private DcMotor FL, FR, BR, BL;

    // ---------------- OTHER MOTORS ----------------
    private DcMotor intakeMotor;
    private DcMotor outtakeMotor;

    // ---------------- SERVOS ----------------
    private Servo servo1; // kicker
    private Servo servo2; // gate 1
    private Servo servo3; // gate 2

    // ---------------- SENSOR ----------------
    private DistanceSensor distanceSensor;

    // ---------------- CONSTANTS ----------------
    private static final double BALL_DISTANCE_CM = 5.0;

    private static final double KICKER_RETRACT = 0.0;
    private static final double KICKER_EXTEND  = 1.0;

    private static final double GATE_CLOSED = 0.0;
    private static final double GATE_OPEN   = 1.0;

    private static final double WAIT_TIME = 0.5;
    private static final double KICK_TIME = 0.25;

    // ---------------- STATE MACHINE ----------------
    private enum ShooterState {
        IDLE,
        
        // New: Open gates first
        OPEN_ALL_GATES,
        WAIT_FOR_BALL_1,
        CLOSE_GATE_1,
        DELAY_1,
        KICK_1,
        WAIT_LEAVE_1,
        
        OPEN_GATE_1,
        WAIT_FOR_BALL_2,
        CLOSE_GATE_2,
        DELAY_2,
        KICK_2,
        WAIT_LEAVE_2,
        
        OPEN_GATE_2,
        WAIT_FOR_BALL_3,
        DELAY_3,
        KICK_3,
        OPEN_ALL_AFTER,
        FINISH
    }

    private ShooterState shooterState = ShooterState.IDLE;

    // ---------------- TOGGLES ----------------
    private boolean intakeOn = false;
    private boolean outtakeManualOn = false;
    private boolean kickerManualHigh = false;

    // Edge detection for combined controls
    private boolean prevA = false;
    private boolean prevB = false;
    private boolean prevX = false;
    private boolean prevY = false;

    private final ElapsedTime timer = new ElapsedTime();

    @Override
    public void runOpMode() {

        // ---------------- HARDWARE MAP ----------------
        FL = hardwareMap.get(DcMotor.class, "FL");
        FR = hardwareMap.get(DcMotor.class, "FR");
        BR = hardwareMap.get(DcMotor.class, "BR");
        BL = hardwareMap.get(DcMotor.class, "BL");

        // Reverse left side for mecanum
        FL.setDirection(DcMotor.Direction.REVERSE);
        BL.setDirection(DcMotor.Direction.REVERSE);

        intakeMotor  = hardwareMap.get(DcMotor.class, "intakeMotor");
        outtakeMotor = hardwareMap.get(DcMotor.class, "outtakeMotor");

        servo1 = hardwareMap.get(Servo.class, "servo1");
        servo2 = hardwareMap.get(Servo.class, "servo2");
        servo3 = hardwareMap.get(Servo.class, "servo3");

        distanceSensor = hardwareMap.get(DistanceSensor.class, "distanceSensor");

        // ---------------- INIT POSITIONS ----------------
        servo1.setPosition(KICKER_RETRACT);
        servo2.setPosition(GATE_CLOSED);
        servo3.setPosition(GATE_CLOSED);

        telemetry.addLine("Ready | GP1/GP2: A=AutoShoot, B=Intake, X=Outtake, Y=Kicker");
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
            BL.setPower(-blPower); // ✅ fixed
            BR.setPower(brPower);

            // ======================
            // SENSOR
            // ======================
            boolean ballDetected =
                    distanceSensor.getDistance(DistanceUnit.CM) < BALL_DISTANCE_CM;

            // ======================
            // COMBINED BUTTONS (either controller)
            // ======================
            boolean aNow = gamepad1.a || gamepad2.a;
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
            // MANUAL OUTTAKE TOGGLE (X)
            // =====================
            if (xNow && !prevX) outtakeManualOn = !outtakeManualOn;
            prevX = xNow;

            // =====================
            // MANUAL KICKER TOGGLE (Y)
            // =====================
            if (yNow && !prevY) kickerManualHigh = !kickerManualHigh;
            prevY = yNow;

            // =====================
            // START AUTO SHOOT SEQUENCE (A)
            // =====================
            if (aNow && !prevA && shooterState == ShooterState.IDLE) {
                shooterState = ShooterState.OPEN_ALL_GATES;
                timer.reset();
                // Clear manual states when auto starts
                outtakeManualOn = false;
                kickerManualHigh = false;
            }
            prevA = aNow;

            // =====================
            // AUTO CLOSE GATES (ONLY WHEN IDLE)
            // =====================
            if (shooterState == ShooterState.IDLE && ballDetected) {
                servo2.setPosition(GATE_CLOSED);
                servo3.setPosition(GATE_CLOSED);
            }

            // =====================
            // OUTPUT COMMANDS
            // =====================
            boolean autoActive = shooterState != ShooterState.IDLE;

            double outtakePowerCmd = outtakeManualOn ? 1.0 : 0.0;
            double kickerPosCmd = kickerManualHigh ? 0.7 : 0.4;

            // Auto overrides outtake + kicker while running
            if (autoActive) {
                outtakePowerCmd = 1.0;
                // Don't use manual kicker position during auto
                // The state machine will set kickerPosCmd below
            }

            // =====================
            // STATE MACHINE (only when autoActive)
            // =====================
            if (autoActive) {
                // Reset kickerPosCmd to let state machine control it
                kickerPosCmd = KICKER_RETRACT; // Default for auto
                
                switch (shooterState) {

                    case OPEN_ALL_GATES:
                        // Open all gates to let balls in first
                        servo2.setPosition(GATE_OPEN);
                        servo3.setPosition(GATE_OPEN);
                        timer.reset();
                        shooterState = ShooterState.WAIT_FOR_BALL_1;
                        break;

                    case WAIT_FOR_BALL_1:
                        kickerPosCmd = KICKER_RETRACT;
                        if (ballDetected) {
                            timer.reset();
                            shooterState = ShooterState.CLOSE_GATE_1;
                        }
                        break;

                    case CLOSE_GATE_1:
                        kickerPosCmd = KICKER_RETRACT;
                        // Close gate 1 to prepare for kick
                        servo2.setPosition(GATE_CLOSED);
                        timer.reset();
                        shooterState = ShooterState.DELAY_1;
                        break;

                    case DELAY_1:
                        kickerPosCmd = KICKER_RETRACT;
                        if (timer.seconds() >= WAIT_TIME) {
                            timer.reset();
                            shooterState = ShooterState.KICK_1;
                        }
                        break;

                    case KICK_1:
                        kickerPosCmd = (timer.seconds() < KICK_TIME) ? KICKER_EXTEND : KICKER_RETRACT;
                        if (timer.seconds() >= KICK_TIME) {
                            shooterState = ShooterState.WAIT_LEAVE_1;
                        }
                        break;

                    case WAIT_LEAVE_1:
                        kickerPosCmd = KICKER_RETRACT;
                        if (!ballDetected) {
                            timer.reset();
                            shooterState = ShooterState.OPEN_GATE_1;
                        }
                        break;

                    case OPEN_GATE_1:
                        kickerPosCmd = KICKER_RETRACT;
                        // Re-open gate 1 after first ball is kicked
                        servo2.setPosition(GATE_OPEN);
                        shooterState = ShooterState.WAIT_FOR_BALL_2;
                        break;

                    case WAIT_FOR_BALL_2:
                        kickerPosCmd = KICKER_RETRACT;
                        if (ballDetected) {
                            timer.reset();
                            shooterState = ShooterState.CLOSE_GATE_2;
                        }
                        break;

                    case CLOSE_GATE_2:
                        kickerPosCmd = KICKER_RETRACT;
                        // Close gate 2 to prepare for kick
                        servo3.setPosition(GATE_CLOSED);
                        timer.reset();
                        shooterState = ShooterState.DELAY_2;
                        break;

                    case DELAY_2:
                        kickerPosCmd = KICKER_RETRACT;
                        if (timer.seconds() >= WAIT_TIME) {
                            timer.reset();
                            shooterState = ShooterState.KICK_2;
                        }
                        break;

                    case KICK_2:
                        kickerPosCmd = (timer.seconds() < KICK_TIME) ? KICKER_EXTEND : KICKER_RETRACT;
                        if (timer.seconds() >= KICK_TIME) {
                            shooterState = ShooterState.WAIT_LEAVE_2;
                        }
                        break;

                    case WAIT_LEAVE_2:
                        kickerPosCmd = KICKER_RETRACT;
                        if (!ballDetected) {
                            timer.reset();
                            shooterState = ShooterState.OPEN_GATE_2;
                        }
                        break;

                    case OPEN_GATE_2:
                        kickerPosCmd = KICKER_RETRACT;
                        // Re-open gate 2 after second ball is kicked
                        servo3.setPosition(GATE_OPEN);
                        shooterState = ShooterState.WAIT_FOR_BALL_3;
                        break;

                    case WAIT_FOR_BALL_3:
                        kickerPosCmd = KICKER_RETRACT;
                        if (ballDetected) {
                            timer.reset();
                            shooterState = ShooterState.DELAY_3;
                        }
                        break;

                    case DELAY_3:
                        kickerPosCmd = KICKER_RETRACT;
                        if (timer.seconds() >= WAIT_TIME) {
                            timer.reset();
                            shooterState = ShooterState.KICK_3;
                        }
                        break;

                    case KICK_3:
                        kickerPosCmd = (timer.seconds() < KICK_TIME) ? KICKER_EXTEND : KICKER_RETRACT;
                        if (timer.seconds() >= KICK_TIME) {
                            shooterState = ShooterState.OPEN_ALL_AFTER;
                        }
                        break;

                    case OPEN_ALL_AFTER:
                        kickerPosCmd = KICKER_RETRACT;
                        // Open all gates after third ball is kicked
                        servo2.setPosition(GATE_OPEN);
                        servo3.setPosition(GATE_OPEN);
                        outtakePowerCmd = 0.0;
                        timer.reset();
                        shooterState = ShooterState.FINISH;
                        break;

                    case FINISH:
                        kickerPosCmd = KICKER_RETRACT;
                        outtakePowerCmd = 0.0;
                        shooterState = ShooterState.IDLE;
                        break;

                    default:
                        break;
                }
            }

            // Apply outputs
            outtakeMotor.setPower(0);
            servo1.setPosition(kickerPosCmd);

            telemetry.addData("State", shooterState);
            telemetry.addData("Auto Active", autoActive);
            telemetry.addData("Ball Detected", ballDetected);
            telemetry.addData("Intake", intakeOn ? "ON" : "OFF");
            telemetry.addData("Outtake Manual", outtakeManualOn ? "ON" : "OFF");
            telemetry.update();
        }
    }
}