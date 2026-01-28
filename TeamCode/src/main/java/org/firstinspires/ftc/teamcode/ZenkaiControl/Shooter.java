package org.firstinspires.ftc.teamcode.ZenkaiControl;

<<<<<<< HEAD
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

public class Shooter {
    public DcMotorEx shooter = null;
    
    // ----------- Constants PD shooter -----------
    private double Kp = 0.0085; // Valor exemplo, precisa calibrar
    private double Kd = 0.0000380; // Valor exemplo, precisa calibrar
    private double targetRPM = 1350;
    private double shooterPower = 0.7; // Potência base
    
    public double ultimoErro = 0;
    public ElapsedTime timerPD = new ElapsedTime();
    public boolean shooterLigado = false;
    public boolean estadoAnteriorRBumper = false;
    
    public ElapsedTime SOFT;

    // --------------------------------------------
    
    public void configShooter(HardwareMap hardwareMap) {
        shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        shooter.setDirection(DcMotor.Direction.REVERSE);
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }
    
    // ------------ metodo de ligar o shooter -------------
    public void shooterOFT(double seconds) {
        SOFT = new ElapsedTime();
        SOFT.reset();

        while (SOFT.seconds() < seconds) {
            shooterOn();
        }

        shooterOff();
    }
    
    public void shooterOn() {
        double rpmAtual = shooter.getVelocity(); 
        
        double erro = targetRPM - rpmAtual;
        
        double derivativo = (erro - ultimoErro) / timerPD.seconds();
        
        double correcaoP = Kp * erro;
        double correcaoD = Kd * derivativo;
        double correcaoTotal = correcaoP + correcaoD;
        
        double potenciaCalculada = shooterPower + correcaoTotal;
        double potenciaFinal = Math.max(0.0, Math.min(1.0, potenciaCalculada));
        
        shooter.setPower(potenciaFinal);
        
        ultimoErro = erro;
        timerPD.reset();
    }
    
    public void shooterOff() {
        shooter.setPower(0.0);
        ultimoErro = 0;
    }
    
    // --------- sistema switch -------------------
    /*boolean cliqueAtualRBumper = gamepad2.right_bumper; // Copia e cola isso no while(opModeIsActive)
        
        // Toggle com Right Bumper
        if (cliqueAtualRBumper && !estadoAnteriorRBumper) {
            shooterLigado = !shooterLigado;
            
            if (shooterLigado) {
                // Liga o shooter
                telemetry.addData("Shooter", "LIGADO (PD Control)");
            } else {
                // Desliga o shooter
                shooter.setPower(0);
                ultimoErro = 0;  // Reseta o PD
                telemetry.addData("Shooter", "DESLIGADO");
            }
        }
        estadoAnteriorRBumper = cliqueAtualRBumper;
    */
    // ---------------- Métodos para telemetria -----------
    public double getRPMAtual() {
        return shooter.getVelocity();
    }
    
    public double getTargetRPM() {
        return targetRPM;
    }
    
    public double getShooterPower() {
        return shooter.getPower();
    }
}
=======
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

public class Shooter {
    public DcMotorEx shooter = null;
    
    // ----------- Constants PD shooter -----------
    private double Kp = 0.0005; // Valor exemplo, precisa calibrar
    private double Kd = 0.0001; // Valor exemplo, precisa calibrar
    private double targetRPM = 1350;
    private double shooterPower = 0.8; // Potência base
    
    private double ultimoErro = 0;
    private ElapsedTime timerPD = new ElapsedTime();
    private boolean shooterLigado = false;
    public boolean estadoAnteriorRBumper = false;

    // --------------------------------------------
    
    public Shooter(HardwareMap hardwareMap) {
        shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        shooter.setDirection(DcMotor.Direction.FORWARD);
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }
    
    // ------------ metodo de ligar o shooter -------------
    public void shooterOFT(double seconds) {
        ElapsedTime SOFT = new ElapsedTime();
        SOFT.reset();

        while (SOFT < seconds) {
            shooterOn();
        }

        shooterOff();
    }
    
    public void shooterOn() {
        double rpmAtual = shooter.getVelocity(); 
        
        double erro = targetRPM - rpmAtual;
        
        double derivativo = (erro - ultimoErro) / timerPD.seconds();
        
        double correcaoP = Kp * erro;
        double correcaoD = Kd * derivativo;
        double correcaoTotal = correcaoP + correcaoD;
        
        double potenciaCalculada = shooterPower + correcaoTotal;
        double potenciaFinal = Math.max(0.0, Math.min(1.0, potenciaCalculada));
        
        shooter.setPower(potenciaFinal);
        
        ultimoErro = erro;
        timerPD.reset();
    }
    
    public void shooterOff() {
        shooter.setPower(0.0);
        ultimoErro = 0;
    }
    
    // --------- sistema switch -------------------
    /*boolean cliqueAtualRBumper = gamepad2.right_bumper; // Copia e cola isso no while(opModeIsActive)
        
        // Toggle com Right Bumper
        if (cliqueAtualRBumper && !estadoAnteriorRBumper) {
            shooterLigado = !shooterLigado;
            
            if (shooterLigado) {
                // Liga o shooter
                telemetry.addData("Shooter", "LIGADO (PD Control)");
            } else {
                // Desliga o shooter
                shooter.setPower(0);
                ultimoErro = 0;  // Reseta o PD
                telemetry.addData("Shooter", "DESLIGADO");
            }
        }
        estadoAnteriorRBumper = cliqueAtualRBumper;
    */
    // ---------------- Métodos para telemetria -----------
    public double getRPMAtual() {
        return shooter.getVelocity();
    }
    
    public double getTargetRPM() {
        return targetRPM;
    }
    
    public double getShooterPower() {
        return shooter.getPower();
    }
}
>>>>>>> 34c41697c6a87c3837a368c1e93c55600f6f5c00