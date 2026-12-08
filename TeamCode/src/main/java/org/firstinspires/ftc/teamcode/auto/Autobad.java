package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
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

@Autonomous
public class Autobad extends OpMode {
    private DcMotor FR,FL,BR,BL,Outake, Intake, Turn, Midtake;

    @Override
    public void init() {
        FR = hardwareMap.get(DcMotor.class, "FR");
        FL = hardwareMap.get(DcMotor.class, "FL");
        BL = hardwareMap.get(DcMotor.class, "BR");
        BR = hardwareMap.get(DcMotor.class, "BR");
        Outake =hardwareMap.get(DcMotor.class, "outake");
        Intake =hardwareMap.get(DcMotor.class, "Intake");
        Turn =hardwareMap.get(DcMotor.class, "Turn");
        Midtake =hardwareMap.get(DcMotor.class, "Midtake");
        FL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        FL.setDirection(DcMotor.Direction.REVERSE);
        BL.setDirection(DcMotor.Direction.REVERSE);
    }
    @Override
    public void start() {
        Outake.setPower(1);
        Midtake.setPower(1);
        Intake.setPower(1);
        try {
            wait(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        Outake.setPower(0);
        Midtake.setPower(0);
        Intake.setPower(0);
        FR.setPower(.25);
        BR.setPower(.25);
        BL.setPower(.25);
        FL.setPower(.25);
        try {
            wait(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        FL.setPower(-1);
        BR.setPower(-1);
        FR.setPower(1);
        BL.setPower(1);
        try {
            wait(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        FL.setPower(1);
        BR.setPower(1);
        FR.setPower(-1);
        BL.setPower(-1);
        try {
            wait(20);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        FL.setPower(0);
        BR.setPower(0);
        FR.setPower(0);
        BL.setPower(0);


    }
    @Override
    public void loop(){}
}
