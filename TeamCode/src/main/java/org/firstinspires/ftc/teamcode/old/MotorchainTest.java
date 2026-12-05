package org.firstinspires.ftc.teamcode.old;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous(name="Motor_chain_Test", group="Testing")
public class MotorchainTest extends LinearOpMode {

    // Declare motor objects
    private DcMotor motorFL = null;
    private DcMotor motorFR = null;
    private DcMotor motorBL = null;
    private DcMotor motorBR = null;
    
    @Override
    public void runOpMode() {

        // Initialize hardware — update names to match your configuration
        motorFL = hardwareMap.get(DcMotor.class, "FL");
        motorFR = hardwareMap.get(DcMotor.class, "FR");
        motorBL = hardwareMap.get(DcMotor.class, "BL");
        motorBR = hardwareMap.get(DcMotor.class, "BR");
        motorFL.setDirection(DcMotor.Direction.REVERSE);

        telemetry.addLine("✅ Motors initialized. Ready to test.");
        telemetry.update();

        waitForStart();

        if (isStopRequested()) return;

        // --- Motor Testing Sequence ---
        
        motorFL.setPower(.6);
        motorFR.setPower(.6);
        motorBL.setPower(.6);
        motorBR.setPower(.6);
        sleep(10000);  // run for 10 seconds
        
        // Stop all motors (safety)
        motorFL.setPower(0);
        

        sleep(1000);
    }
}

