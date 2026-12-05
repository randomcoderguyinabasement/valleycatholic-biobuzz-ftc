// // package org.firstinspires.ftc.teamcode;
// import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// import com.qualcomm.robotcore.hardware.DcMotor;
// import com.qualcomm.robotcore.hardware.Servo;
// import com.qualcomm.robotcore.hardware.DistanceSensor;
// import com.qualcomm.robotcore.util.ElapsedTime;
// import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// 
// // 
// // 
// // public class Quals {
// // 
// // package org.firstinspires.ftc.teamcode;
// // 
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // 
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // 
// // @TeleOp(name = "Shooter State Machine v3", group = "TeleOp")
// // public class ShooterStateMachineTeleOp extends LinearOpMode {
// // 
// //     // Hardware
// //     DcMotor intakeMotor;
// //     DcMotor shooterMotor;
// //     Servo kickerServo;
// //     Servo gate1Servo;
// //     Servo gate2Servo;
// //     DistanceSensor distanceSensor;
// // 
// //     ElapsedTime timer = new ElapsedTime();
// // 
// //     static final double BALL_DISTANCE_CM = 5.0;
// // 
// //     enum ShooterState {
// //         IDLE,
// //         WAIT_FOR_BALL_1,
// //         DELAY_BEFORE_KICK_1,
// //         KICK_1,
// //         DELAY_AFTER_KICK_1,
// //         OPEN_GATE_1,
// //         WAIT_FOR_BALL_2,
// //         DELAY_BEFORE_KICK_2,
// //         KICK_2,
// //         WAIT_NO_BALL_2,
// //         DELAY_BEFORE_GATE_2,
// //         OPEN_GATE_2,
// //         WAIT_FOR_BALL_3,
// //         DELAY_BEFORE_KICK_3,
// //         KICK_3
// //     }
// // 
// //     ShooterState shooterState = ShooterState.IDLE;
// // 
// //     @Override
// //     public void runOpMode() {
// // 
// //         intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
// //         shooterMotor = hardwareMap.get(DcMotor.class, "shooterMotor");
// //         kickerServo = hardwareMap.get(Servo.class, "kickerServo");
// //         gate1Servo = hardwareMap.get(Servo.class, "gate1Servo");
// //         gate2Servo = hardwareMap.get(Servo.class, "gate2Servo");
// //         distanceSensor = hardwareMap.get(DistanceSensor.class, "distanceSensor");
// // 
// //         kickerServo.setPosition(0.0);
// //         gate1Servo.setPosition(0.0);
// //         gate2Servo.setPosition(0.0);
// // 
// //         waitForStart();
// // 
// //         while (opModeIsActive()) {
// // 
// //             boolean ballDetected =
// //                     distanceSensor.getDistance(DistanceUnit.CM) < BALL_DISTANCE_CM;
// // 
// //             // Button B – Intake
// //             intakeMotor.setPower(gamepad1.b ? 1.0 : 0.0);
// // 
// //             // Auto: Close gates if ball detected
// //             if (ballDetected) {
// //                 gate1Servo.setPosition(0.0);
// //                 gate2Servo.setPosition(0.0);
// //             }
// // 
// //             // Button A – Start sequence
// //             if (gamepad1.a && shooterState == ShooterState.IDLE) {
// //                 shooterMotor.setPower(1.0);
// //                 shooterState = ShooterState.WAIT_FOR_BALL_1;
// //             }
// // 
// //             switch (shooterState) {
// // 
// //                 case WAIT_FOR_BALL_1:
// //                     if (ballDetected) {
// //                         timer.reset();
// //                         shooterState = ShooterState.DELAY_BEFORE_KICK_1;
// //                     }
// //                     break;
// // 
// //                 case DELAY_BEFORE_KICK_1:
// //                     if (timer.seconds() >= 0.5) {
// //                         kickerServo.setPosition(1.0);
// //                         shooterState = ShooterState.KICK_1;
// //                     }
// //                     break;
// // 
// //                 case KICK_1:
// //                     if (!ballDetected) {
// //                         timer.reset();
// //                         shooterState = ShooterState.DELAY_AFTER_KICK_1;
// //                     }
// //                     break;
// // 
// //                 case DELAY_AFTER_KICK_1:
// //                     if (timer.seconds() >= 0.5) {
// //                         gate1Servo.setPosition(1.0);
// //                         shooterState = ShooterState.WAIT_FOR_BALL_2;
// //                     }
// //                     break;
// // 
// //                 case WAIT_FOR_BALL_2:
// //                     if (ballDetected) {
// //                         timer.reset();
// //                         shooterState = ShooterState.DELAY_BEFORE_KICK_2;
// //                     }
// //                     break;
// // 
// //                 case DELAY_BEFORE_KICK_2:
// //                     if (timer.seconds() >= 0.5) {
// //                         kickerServo.setPosition(1.0);
// //                         shooterState = ShooterState.KICK_2;
// //                     }
// //                     break;
// // 
// //                 case KICK_2:
// //                     if (!ballDetected) {
// //                         timer.reset();
// //                         shooterState = ShooterState.DELAY_BEFORE_GATE_2;
// //                     }
// //                     break;
// // 
// //                 case DELAY_BEFORE_GATE_2:
// //                     if (timer.seconds() >= 0.5) {
// //                         gate2Servo.setPosition(1.0);
// //                         shooterState = ShooterState.WAIT_FOR_BALL_3;
// //                     }
// //                     break;
// // 
// //                 case WAIT_FOR_BALL_3:
// //                     if (ballDetected) {
// //                         timer.reset();
// //                         shooterState = ShooterState.DELAY_BEFORE_KICK_3;
// //                     }
// //                     break;
// // 
// //                 case DELAY_BEFORE_KICK_3:
// //                     if (timer.seconds() >= 0.5) {
// //                         kickerServo.setPosition(1.0);
// //                         shooterState = ShooterState.KICK_3;
// //                     }
// //                     break;
// // 
// //                 case KICK_3:
// //                     shooterMotor.setPower(0.0);
// //                     kickerServo.setPosition(0.0);
// //                     shooterState = ShooterState.IDLE;
// //                     break;
// // 
// //                 case IDLE:
// //                 default:
// //                     break;
// //             }
// // 
// //             telemetry.addData("State", shooterState);
// //             telemetry.addData("Ball Detected", ballDetected);
// //             telemetry.update();
// //         }
// //     }
// // }
// // 
// // 
// // package org.firstinspires.ftc.teamcode;
// // 
// // import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// // import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// // import com.qualcomm.robotcore.hardware.DcMotor;
// // import com.qualcomm.robotcore.hardware.Servo;
// // import com.qualcomm.robotcore.util.ElapsedTime;
// // import com.qualcomm.robotcore.hardware.DistanceSensor;
// // 
// // import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
// // 
// // @TeleOp(name = "Full TeleOp", group = "TeleOp")
// // public class FullTeleOp extends LinearOpMode {
// // 
// //     // Drive motors
// //     DcMotor frontLeft, frontRight, backLeft, backRight;
// // 
// //     // Mechanisms
// //     DcMotor intakeMotor, shooterMotor;
// //     Servo kickerServo, gate1Servo, gate2Servo;
// //     DistanceSensor distanceSensor;
// // 
// //     ElapsedTime timer = new ElapsedTime();
// // 
// //     static final double BALL_DISTANCE_CM = 5.0;
// // 
// //     enum ShooterState {
// //         IDLE,
// //         WAIT_FOR_BALL_1,
// //         DELAY_BEFORE_KICK_1,
// //         KICK_1,
// //         DELAY_AFTER_KICK_1,
// //         OPEN_GATE_1,
// //         WAIT_FOR_BALL_2,
// //         DELAY_BEFORE_KICK_2,
// //         KICK_2,
// //         DELAY_BEFORE_GATE_2,
// //         OPEN_GATE_2,
// //         WAIT_FOR_BALL_3,
// //         DELAY_BEFORE_KICK_3,
// //         KICK_3
// //     }
// // 
// //     ShooterState shooterState = ShooterState.IDLE;
// // 
// //     @Override
// //     public void runOpMode() {
// // 
// //         // Drive hardware
// //         frontLeft  = hardwareMap.get(DcMotor.class, "frontLeft");
// //         frontRight = hardwareMap.get(DcMotor.class, "frontRight");
// //         backLeft   = hardwareMap.get(DcMotor.class, "backLeft");
// //         backRight  = hardwareMap.get(DcMotor.class, "backRight");
// // 
// //         frontRight.setDirection(DcMotor.Direction.REVERSE);
// //         backRight.setDirection(DcMotor.Direction.REVERSE);
// // 
// //         // Mechanism hardware
// //         intakeMotor  = hardwareMap.get(DcMotor.class, "intakeMotor");
// //         shooterMotor = hardwareMap.get(DcMotor.class, "shooterMotor");
// //         kickerServo  = hardwareMap.get(Servo.class, "kickerServo");
// //         gate1Servo   = hardwareMap.get(Servo.class, "gate1Servo");
// //         gate2Servo   = hardwareMap.get(Servo.class, "gate2Servo");
// //         distanceSensor = hardwareMap.get(DistanceSensor.class, "distanceSensor");
// // 
// //         kickerServo.setPosition(0.0);
// //         gate1Servo.setPosition(0.0);
// //         gate2Servo.setPosition(0.0);
// // 
// //         waitForStart();
// // 
// //         while (opModeIsActive()) {
// // 
// //             // =====================
// //             // DRIVE (MECANUM)
// //             // =====================
// //             double y = -gamepad1.left_stick_y;
// //             double x = gamepad1.left_stick_x;
// //             double rx = gamepad1.right_stick_x;
// // 
// //             double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
// // 
// //             frontLeft.setPower((y + x + rx) / denominator);
// //             backLeft.setPower((y - x + rx) / denominator);
// //             frontRight.setPower((y - x - rx) / denominator);
// //             backRight.setPower((y + x - rx) / denominator);
// // 
// //             // =====================
// //             // SENSOR CHECK
// //             // =====================
// //             boolean ballDetected =
// //                     distanceSensor.getDistance(DistanceUnit.CM) < BALL_DISTANCE_CM;
// // 
// //             // Auto close gates when ball detected
// //             if (ballDetected) {
// //                 gate1Servo.setPosition(0.0);
// //                 gate2Servo.setPosition(0.0);
// //             }
// // 
// //             // =====================
// //             // INTAKE (Button B)
// //             // =====================
// //             intakeMotor.setPower(gamepad1.b ? 1.0 : 0.0);
// // 
// //             // =====================
// //             // START SHOOTER (Button A)
// //             // =====================
// //             if (gamepad1.a && shooterState == ShooterState.IDLE) {
// //                 shooterMotor.setPower(1.0);
// //                 shooterState = ShooterState.WAIT_FOR_BALL_1;
// //             }
// // 
// //             // =====================
// //             // SHOOTER STATE MACHINE
// //             // =====================
// //             switch (shooterState) {
// // 
// //                 case WAIT_FOR_BALL_1:
// //                     if (ballDetected) {
// //                         timer.reset();
// //                         shooterState = ShooterState.DELAY_BEFORE_KICK_1;
// //                     }
// //                     break;
// // 
// //                 case DELAY_BEFORE_KICK_1:
// //                     if (timer.seconds() >= 0.5) {
// //                         kickerServo.setPosition(1.0);
// //                         shooterState = ShooterState.KICK_1;
// //                     }
// //                     break;
// // 
// //                 case KICK_1:
// //                     if (!ballDetected) {
// //                         timer.reset();
// //                         shooterState = ShooterState.DELAY_AFTER_KICK_1;
// //                     }
// //                     break;
// // 
// //                 case DELAY_AFTER_KICK_1:
// //                     if (timer.seconds() >= 0.5) {
// //                         gate1Servo.setPosition(1.0);
// //                         shooterState = ShooterState.WAIT_FOR_BALL_2;
// //                     }
// //                     break;
// // 
// //                 case WAIT_FOR_BALL_2:
// //                     if (ballDetected) {
// //                         timer.reset();
// //                         shooterState = ShooterState.DELAY_BEFORE_KICK_2;
// //                     }
// //                     break;
// // 
// //                 case DELAY_BEFORE_KICK_2:
// //                     if (timer.seconds() >= 0.5) {
// //                         kickerServo.setPosition(1.0);
// //                         shooterState = ShooterState.KICK_2;
// //                     }
// //                     break;
// // 
// //                 case KICK_2:
// //                     if (!ballDetected) {
// //                         timer.reset();
// //                         shooterState = ShooterState.DELAY_BEFORE_GATE_2;
// //                     }
// //                     break;
// // 
// //                 case DELAY_BEFORE_GATE_2:
// //                     if (timer.seconds() >= 0.5) {
// //                         gate2Servo.setPosition(1.0);
// //                         shooterState = ShooterState.WAIT_FOR_BALL_3;
// //                     }
// //                     break;
// // 
// //                 case WAIT_FOR_BALL_3:
// //                     if (ballDetected) {
// //                         timer.reset();
// //                         shooterState = ShooterState.DELAY_BEFORE_KICK_3;
// //                     }
// //                     break;
// // 
// //                 case DELAY_BEFORE_KICK_3:
// //                     if (timer.seconds() >= 0.5) {
// //                         kickerServo.setPosition(1.0);
// //                         shooterState = ShooterState.KICK_3;
// //                     }
// //                     break;
// // 
// //                 case KICK_3:
// //                     shooterMotor.setPower(0.0);
// //                     kickerServo.setPosition(0.0);
// //                     shooterState = ShooterState.IDLE;
// //                     break;
// // 
// //                 case IDLE:
// //                 default:
// //                     break;
// //             }
// // 
// //             telemetry.addData("State", shooterState);
// //             telemetry.addData("Ball Detected", ballDetected);
// //             telemetry.update();
// //         }
// //     }
// // }
// // 
// // 
// // }