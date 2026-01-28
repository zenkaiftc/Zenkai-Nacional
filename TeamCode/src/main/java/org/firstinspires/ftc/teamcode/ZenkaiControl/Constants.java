// Constantes
package org.firstinspires.ftc.teamcode;


public final class Constants {

    public static final class Controller{
        public static final double deadband = 0.025;

    }

    public static final class DriveConstants{
        public static final double ACCELERATION_RATE = 0.2;
        public static final double reducaoGeral = 0.8;
        public static final boolean isBrakeMode = false;
        public static final double motorMaxVelocity = 1900;
    }

    public static final class ShooterConstants{
        public static final double shooterVelocityNear = 10; //-1300-1340
        public static final double shooterVelocityFar = 10; // 
    }
    public static final class PositionConstants {
        public static final double a = 1; // so de placeholder por enquanto
    }
    public static final class IntakeConstants {
        public static final double intakeVelocity = 1;
    }
}