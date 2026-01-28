package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.Range;
import org.firstinspires.ftc.teamcode.ZenkaiControl;

@TeleOp(name="Operado Zenkai 2026", group="Concept")
public class Operado_Zenkai extends LinearOpMode {
    
    private Shooter shooter;
    private Intake intake;
    private DriveTrain driveTrain;

    @Override
    public void runOpMode() {

        shooter = new configShooter(hardwareMap);
        driveTrain = new configDriveTrain(hardwareMap);
        intake = new configInTake(hardwareMap);

        waitForStart();

        while (opModeIsActive()){

        driveTrain.driveOpMode(-gamepad1.left_stick_y, gamepad1.right_stick_x);
            
        // ------- shooter -------------------
        boolean cliqueAtualRBumper = gamepad2.right_bumper; 
        
        if (cliqueAtualRBumper && !shooter.estadoAnteriorRBumper) {
            shooter.shooterLigado = !shooter.shooterLigado;
            
            if (shooter.shooterLigado) {
                shooter.shooterOn();
                telemetry.addData("Shooter", "LIGADO (PD Control)");
            } else {
                shooter.shooter.setPower(0);
            }
        }
        shooter.estadoAnteriorRBumper = cliqueAtualRBumper;

                // --------------- InTake -------------------

        if (gamepad2.right_trigger > 0.1) {
            intake.coletar();
        } else if (gamepad2.left_trigger > 0.1) {
            intake.ejetar();
        } else {
            intake.parar();
        }

        // -----------------------------------------
        }


    }
}