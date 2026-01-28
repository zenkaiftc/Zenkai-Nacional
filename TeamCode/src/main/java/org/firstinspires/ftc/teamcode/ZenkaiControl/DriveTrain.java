package org.firstinspires.ftc.teamcode.ZenkaiControl;

<<<<<<< HEAD
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.Range;

public class DriveTrain {
    private DcMotorEx leftDrive = null;
    private DcMotorEx rightDrive = null;

    /*
    Para importar essa classe coloque 
    import org.ftc.firstinspires.teamcode.(se tiver uma pasta a mais cooque aqui).DriveTrain;
    ja dentro da class do codigo coloque "private DriveTrain drivetrain" isso define uma palavra pra você usar a classe
    antes de qualquer comando dentro dessa classe, use "drivetrain"
    exemplo "drivetrain.leftDrive.setPower(1.0);"
    
    */ 


    // ------- CONSTANTES DE MOVIMENTAÇÃO ENCODER -----------

    private double diametroRoda = 9.0;
    private double circuferenciaRoda = diametroRoda * Math.PI;
    private double TicksDoMotor = 28;
    private double reducaoMotor = 12.0;
    private double TicksPorVolta = TicksDoMotor * reducaoMotor;
    private double TickPorCm = TicksPorVolta / circuferenciaRoda;

    // ------------------------------------------------------

    // Configurando o robô, isso deve ser chamando no runOpMode()
    public void configDriveTrain(HardwareMap hardwareMap) {
        leftDrive = hardwareMap.get(DcMotorEx.class, "leftMotor");
        rightDrive = hardwareMap.get(DcMotorEx.class, "rightMotor");

        leftDrive.setDirection(DcMotor.Direction.FORWARD);
        rightDrive.setDirection(DcMotor.Direction.REVERSE);

        leftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        leftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }


    
    public boolean move(int Cm, double power, double timeoutSeconds) {
        ElapsedTime timer = new ElapsedTime();
        
        leftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        
        int CmMove = (int)(Cm * TickPorCm);
        leftDrive.setTargetPosition(CmMove);
        rightDrive.setTargetPosition(CmMove);
        
        leftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        
        leftDrive.setPower(Math.abs(power));
        rightDrive.setPower(Math.abs(power));
        
        timer.reset();
        

        while (leftDrive.isBusy() || rightDrive.isBusy()) {

            if (timer.seconds() >= timeoutSeconds) {

                leftDrive.setPower(0);
                rightDrive.setPower(0);
                return false; 
            }
            
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        }
        

        leftDrive.setPower(0);
        rightDrive.setPower(0);
        return true;
    }
    /*
    no runOpMode sete os valores de drive e turn
    geralmente drive analogico esquerdo turn direito
    */
    public void driveOpMode(double drive, double turn) {

        drive = applyDeadzone(drive);
        turn  = applyDeadzone(turn);
        
        double leftPower  = Range.clip(drive + turn, -1.0, 1.0);
        double rightPower = Range.clip(drive - turn, -1.0, 1.0);
        
        leftDrive.setPower(leftPower);
        rightDrive.setPower(rightPower);
    }
    
    private double applyDeadzone(double value) {
        if (Math.abs(value) < 0.1) {
            return 0.0;
        }
        return value;
    }
}
=======
import org.w3c.dom.ranges.Range;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class DriveTrain {
    private DcMotorEx leftDrive = null;
    private DcMotorEx rightDrive = null;

    /*
    Para importar essa classe coloque 
    import org.ftc.firstinspires.teamcode.(se tiver uma pasta a mais cooque aqui).DriveTrain;
    ja dentro da class do codigo coloque "private DriveTrain drivetrain" isso define uma palavra pra você usar a classe
    antes de qualquer comando dentro dessa classe, use "drivetrain"
    exemplo "drivetrain.leftDrive.setPower(1.0);"
    
    */ 


    // ------- CONSTANTES DE MOVIMENTAÇÃO ENCODER -----------

    private double diametroRoda = 9.0;
    private double circuferenciaRoda = diametroRoda * Math.PI;
    private double TicksDoMotor = 28;
    private double reducaoMotor = 12.0;
    private double TicksPorVolta = TicksDoMotor * reducaoMotor;
    private double TickPorCm = TicksPorVolta / circuferenciaRoda;

    // ------------------------------------------------------

    // Configurando o robô, isso deve ser chamando no runOpMode()
    public configDriveTrain(HardwareMap hardwareMap) {
        leftDrive = hardwareMap.get(DcMotorEx.class, "leftMotor");
        rightDrive = hardwareMap.get(DcMotorEx.class, "rightMotor");

        leftDrive.setDirection(DcMotor.Direction.FORWARD);
        rightDrive.setDirection(DcMotor.Direction.REVERSE);

        leftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        leftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }


    
    public boolean move(int Cm, double power, double timeoutSeconds) {
        ElapsedTime timer = new ElapsedTime();
        
        leftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        
        int CmMove = (int)(Cm * TickPorCm);
        leftDrive.setTargetPosition(CmMove);
        rightDrive.setTargetPosition(CmMove);
        
        leftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        
        leftDrive.setPower(Math.abs(power));
        rightDrive.setPower(Math.abs(power));
        
        timer.reset();
        

        while (leftDrive.isBusy() || rightDrive.isBusy()) {

            if (timer.seconds() >= timeoutSeconds) {

                leftDrive.setPower(0);
                rightDrive.setPower(0);
                return false; 
            }
            
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        }
        

        leftDrive.setPower(0);
        rightDrive.setPower(0);
        return true;
    }
    /*
    no runOpMode sete os valores de drive e turn
    geralmente drive analogico esquerdo turn direito
    */
    public void driveOpMode(double drive, double turn) {

        drive = applyDeadzone(drive);
        turn  = applyDeadzone(turn);
        
        double leftPower  = Range.clip(drive + turn, -1.0, 1.0);
        double rightPower = Range.clip(drive - turn, -1.0, 1.0);
        
        leftDrive.setPower(leftPower);
        rightDrive.setPower(rightPower);
    }
    
    private double applyDeadzone(double value) {
        if (Math.abs(value) < 0.1) {
            return 0.0;
        }
        return value;
    }
}
>>>>>>> 34c41697c6a87c3837a368c1e93c55600f6f5c00