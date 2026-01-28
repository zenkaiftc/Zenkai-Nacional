<<<<<<< HEAD
package org.firstinspires.ftc.teamcode;
=======
package org.firstinspires.ftc.teamcode.ZenkaiControl;
>>>>>>> 34c41697c6a87c3837a368c1e93c55600f6f5c00

<<<<<<< HEAD
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class IMUKai {
    private IMU imu;

    public IMUKai() { }

    public void configIMU(HardwareMap hwmap) {
        imu = hwmap.get(IMU.class, "imu");
        RevHubOrientationOnRobot orientation = new RevHubOrientationOnRobot(
            RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
            RevHubOrientationOnRobot.UsbFacingDirection.UP
        );
        imu.initialize(new IMU.Parameters(orientation));
    }

    public double getHeading(AngleUnit angleUnit) {
        return imu.getRobotYawPitchRollAngles().getYaw(angleUnit);
    }
}
=======
public class IMUKai {
    //configurando IMU

    public void configIMU(HardwareMap HardwareMap) {

    }
}

>>>>>>> 34c41697c6a87c3837a368c1e93c55600f6f5c00