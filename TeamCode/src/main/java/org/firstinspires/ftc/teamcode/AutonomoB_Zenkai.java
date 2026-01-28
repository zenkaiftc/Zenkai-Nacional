import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.Range;

@Autonomous(name="Autonomo Blue goal", group="Concept")
public class AutonomoB_Zenkai extends LinearOpMode {
    
    private Shooter shooter;
    private intake intake;
    private DriveTrain driveTrain;



    @Override
    public void runOpMode() {

        shooter = new configShooter(hardwareMap);
        driveTrain = new configDriveTrain(hardwareMap);
        intake = new configInTake(hardwareMap);


        waitForStart();

        driveTrain.move(50, 0.6, 5)
        shooter.shooterOFT(1.6);
        intake.coletar();
        shooter.shooterOFT(1.7);
        intake.parar();
    }


}
