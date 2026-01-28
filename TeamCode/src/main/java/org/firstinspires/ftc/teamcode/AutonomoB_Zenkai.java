package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.Range;
<<<<<<< HEAD
import org.firstinspires.ftc.teamcode.ZenkaiControl.DriveTrain;
import org.firstinspires.ftc.teamcode.ZenkaiControl.Shooter;
import org.firstinspires.ftc.teamcode.ZenkaiControl.intake;
import org.firstinspires.ftc.teamcode.ZenkaiControl.IMUKai;
import org.firstinspires.ftc.teamcode.ZenkaiControl.Constants;
=======
import org.firstinspires.ftc.teamcode.ZenkaiControl;
>>>>>>> 34c41697c6a87c3837a368c1e93c55600f6f5c00


@Autonomous(name="Autonomo Blue goal", group="Concept")
public class AutonomoB_Zenkai extends LinearOpMode {
    
    private Shooter shooter;
    private intake inTake;
    private DriveTrain driveTrain;
<<<<<<< HEAD
    private IMUKai imu;
    private Constans constans;
=======
    private IMUKai imu;
>>>>>>> 34c41697c6a87c3837a368c1e93c55600f6f5c00



    @Override
    public void runOpMode() {

<<<<<<< HEAD
        shooter = new Shooter();
        inTake = new intake();
        driveTrain = new DriveTrain();
        imu = new IMUKai();
        
        
        shooter.configShooter(hardwareMap);
        driveTrain.configDriveTrain(hardwareMap);
        inTake.configInTake(hardwareMap);
        imu.configIMU(hardwareMap);
=======
        shooter = new configShooter(hardwareMap);
        driveTrain = new configDriveTrain(hardwareMap);
        intake = new configInTake(hardwareMap);
        imu = new configIMU(hardwareMap);
>>>>>>> 34c41697c6a87c3837a368c1e93c55600f6f5c00



        waitForStart();

        driveTrain.move(50, 0.6, 5)
        shooter.shooterOFT(1.6);
        intake.coletar();
        shooter.shooterOFT(1.7);
        intake.parar();
    }


}
