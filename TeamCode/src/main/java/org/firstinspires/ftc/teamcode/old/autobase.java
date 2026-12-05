package org.firstinspires.ftc.teamcode.old;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior;

@Autonomous(name = "autobase", group = "AUTO")
public class autobase extends LinearOpMode {

    // Drive motors
    private DcMotor FL, FR, BL, BR;

    @Override
    public void runOpMode() {

        // ---- HARDWARE MAP ----
        FL = hardwareMap.get(DcMotor.class, "FL");
        FR = hardwareMap.get(DcMotor.class, "FR");
        BL = hardwareMap.get(DcMotor.class, "BL");
        BR = hardwareMap.get(DcMotor.class, "BR");

        // Reverse left side so all wheels drive forward with positive power
        FL.setDirection(DcMotor.Direction.REVERSE);
        BL.setDirection(DcMotor.Direction.REVERSE);

        // Set brake behavior so it doesn’t coast after stopping
        FL.setZeroPowerBehavior(ZeroPowerBehavior.BRAKE);
        FR.setZeroPowerBehavior(ZeroPowerBehavior.BRAKE);
        BL.setZeroPowerBehavior(ZeroPowerBehavior.BRAKE);
        BR.setZeroPowerBehavior(ZeroPowerBehavior.BRAKE);

        telemetry.addLine("Ready to start Autonomous");
        telemetry.update();

        waitForStart();

        if (opModeIsActive()) {
            // Drive forward at half power
            double power = -0.5;
            //FL.setPower(-1*power);
            //FR.setPower(power);
            //BL.setPower(power);
           // BR.setPower(power);

            FL.setPower(.2);
            BL.setPower(.2);
            FR.setPower(.2);
            BR.setPower(.2);
            sleep(20000); // drive for 2 seconds

            // Stop all motors
            FL.setPower(0);
            FR.setPower(0);
            BL.setPower(0);
            BR.setPower(0);

            telemetry.addLine("Autonomous Complete");
            telemetry.update();
        }
    }
}
