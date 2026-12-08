/*
Copyright 2026 FIRST Tech Challenge Team 11556

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
associated documentation files (the "Software"), to deal in the Software without restriction,
including without limitation the rights to use, copy, modify, merge, publish, distribute,
sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all copies or substantial
portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT
NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
*/
package org.firstinspires.ftc.teamcode.old;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.hardware.limelightvision.LLStatus;
import com.qualcomm.hardware.limelightvision.LLResult;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import java.util.List;

import com.qualcomm.hardware.limelightvision.LLResultTypes;

/**
 * This file contains a minimal example of an iterative (Non-Linear) "OpMode". An OpMode is a
 * 'program' that runs in either the autonomous or the TeleOp period of an FTC match. The names
 * of OpModes appear on the menu of the FTC Driver Station. When an selection is made from the
 * menu, the corresponding OpMode class is instantiated on the Robot Controller and executed.
 *
 * Remove the @Disabled annotation on the next line or two (if present) to add this OpMode to the
 * Driver Station OpMode list, or add a @Disabled annotation to prevent this OpMode from being
 * added to the Driver Station.
 */
@TeleOp

public class BiobuzzLM2 extends OpMode {
    /* Declare OpMode members. */

     private DcMotor FL, FR, BL, BR, Intake, Outake, Midtake, Turn;
     private boolean a,b,c,e,d,f,g,h,i,j,k,l, dpad;
     private Limelight3A limelight;
     private double xDegree;
    private double number;
    private double yDegree;
    @Override
    public void init() {
        telemetry.addData("Status", "Initialized");

    }

    /*
     * Code to run REPEATEDLY after the driver hits INIT, but before they hit PLAY
     */
    @Override
    public void init_loop() {
        
    }

    /*
     * Code to run ONCE when the driver hits PLAY
     */
    @Override
    public void start() {

    }

    /*
     * Code to run REPEATEDLY after the driver hits PLAY but before they hit STOP
     */
    @Override
    public void loop() {
    FL = hardwareMap.get(DcMotor.class, "FL");
        FR = hardwareMap.get(DcMotor.class, "FR");
        BL = hardwareMap.get(DcMotor.class, "BL");
        BR = hardwareMap.get(DcMotor.class, "BR");
        Intake=hardwareMap.get(DcMotor.class, "intakeMotor");
        Outake=hardwareMap.get(DcMotor.class, "outtakeMotor");
        Midtake=hardwareMap.get(DcMotor.class, "midtake");
        Turn=hardwareMap.get(DcMotor.class, "Turn");
        limelight=hardwareMap.get(Limelight3A.class, "limelight");
        FL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        
        FL.setDirection(DcMotor.Direction.REVERSE);
        BL.setDirection(DcMotor.Direction.REVERSE);
        LLStatus status = limelight.getStatus();
        LLResult result = limelight.getLatestResult();
        telemetry.addData("Name", "%s",
                status.getName());
        telemetry.addData("LL", "Temp: %.1fC, CPU: %.1f%%, FPS: %d",
                status.getTemp(), status.getCpu(),(int)status.getFps());
        telemetry.addData("Pipeline", "Index: %d, Type: %s",
                status.getPipelineIndex(), status.getPipelineType());
        if (result.isValid()) {
            // Access general information
            Pose3D botpose = result.getBotpose();
            double captureLatency = result.getCaptureLatency();
            double targetingLatency = result.getTargetingLatency();
            double parseLatency = result.getParseLatency();
            telemetry.addData("LL Latency", captureLatency + targetingLatency);
            telemetry.addData("Parse Latency", parseLatency);
            telemetry.addData("PythonOutput", java.util.Arrays.toString(result.getPythonOutput()));

            telemetry.addData("tx", result.getTx());
            telemetry.addData("txnc", result.getTxNC());
            telemetry.addData("ty", result.getTy());
            telemetry.addData("tync", result.getTyNC());

            telemetry.addData("Botpose", botpose.toString());
            List<LLResultTypes.FiducialResult> fiducialResults = result.getFiducialResults();
            for (LLResultTypes.FiducialResult fr : fiducialResults) {
                telemetry.addData("Fiducial", "ID: %d, Family: %s, X: %.2f, Y: %.2f", fr.getFiducialId(), fr.getFamily(), fr.getTargetXDegrees(), fr.getTargetYDegrees());
                number=fr.getFiducialId();
                xDegree=fr.getTargetXDegrees();
                yDegree=fr.getTargetXDegrees();
                Pose3D pose = fr.getTargetPoseCameraSpace();
                double xPose = pose.getPosition().x;
                double yPose = pose.getPosition().y;
                double zPose = pose.getPosition().z;
                telemetry.addData("X", xPose);
                telemetry.addData("Y", yPose);
                telemetry.addData("Z", zPose);

            }

        }else {
            telemetry.addData("Limelight", "No data available");
        }
            
        
        
        double y  = gamepad1.left_stick_y;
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
 
             FL.setPower(-flPower);
             FR.setPower(-frPower);
             BL.setPower(-blPower);
             BR.setPower(-brPower);
             
             c=gamepad2.cross;
            if(c&&!b){
                a=!a;
                b=c;
            if(a){
                Intake.setPower(-1);
                
            }else{
                Intake.setPower(0);
                
            }            
            }
            b=c;
            
             f=gamepad2.triangle;
            if(f&&!e){
                d=!d;
                e=f;
            if(d){
                Intake.setPower(1);
                
            }else{
                Intake.setPower(0);
                
            }            
            }
            b=c;
            
            
            
            
            if(gamepad2.dpadDownWasPressed()){
                Outake.setPower(0);
                dpad=false;
            }
            if(gamepad2.dpadUpWasPressed()){
                dpad=true;}
            if(dpad) {
                if (number == 43) {
                    if (xDegree <= 5 && xDegree >= -5) {
                        Outake.setPower(.65);
                    } else if (xDegree < -5) {
                        Turn.setPower(.25);
                        try {
                            wait(5);
                        } catch (InterruptedException ex) {
                            throw new RuntimeException(ex);
                        }

                    } else if (xDegree > 5) {

                        Turn.setPower(-.25);
                        try {
                            wait(5);
                        } catch (InterruptedException ex) {
                            throw new RuntimeException(ex);
                        }

                    }
                    Turn.setPower(0);
                }
            }


            if(gamepad2.dpadLeftWasPressed()){
                Outake.setPower(.5);
            }
            if(gamepad2.dpadRightWasPressed()){
                Outake.setPower(.7);
            }
            
             i=gamepad2.circle;
            if(i&&!h){
                g=!g;
                h=i;
            if(g){
                Midtake.setPower(-1);
                
            }else{
                Midtake.setPower(0);
                
            }            
            }
            h=i;
            
            Turn.setPower(gamepad2.left_stick_x/5);
         l=gamepad2.touchpad_finger_1;
        if(l&&!k){
            j=!j;
            k=l;
            if(j){
                Outake.setPower(1);
                Midtake.setPower(1);
                Intake.setPower(1);

            }else{
                Outake.setPower(0);
                Midtake.setPower(0);
                Intake.setPower(0);

            }
        }
        k=l;
            

    }

    /*
     * Code to run ONCE after the driver hits STOP
     */
    @Override
    public void stop() {

    }
}
