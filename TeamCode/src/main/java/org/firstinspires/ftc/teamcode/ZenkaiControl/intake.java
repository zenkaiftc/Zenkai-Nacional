package org.firstinspires.ftc.teamcode.ZenkaiControl;

import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class intake {
    private DcMotorEx intake = null;

    public void configInTake(HardwareMap hardwareMap) {

        intake = hardwareMap.get(DcMotorEx.class, "intake");
        intake.setDirection(DcMotor.Direction.FORWARD);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }
    //----------- Metodos ---------------------
    public void coletar() {
        intake.setPower(1.0);
    }

    public void ejetar() {
        intake.setPower(-1.0);
    }

    public void parar() {
        intake.setPower(0.0);
    }
    // ----------------------------------------
}
