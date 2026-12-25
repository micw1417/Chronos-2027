package frc.robot;

import org.wpilib.framework.RobotBase;

public final class Constants {

  public static final Mode simMode = Mode.SIM;
  public static final Mode currentMode = RobotBase.isReal() ? Mode.REAL : simMode;

  public static enum Mode {
    /** Running on a real robot. */
    REAL,

    /** Running a physics simulator. */
    SIM,

    /** Replaying from a log file. */
    REPLAY
  }

  public final class ShooterConstants {

    public static final int LEFT_LEADER_ID = 6;
    public static final int RIGHT_LEADER_ID = 7;
  }

  public final class IntakeConstants {

    public static final int MOTOR_ID = 3;
    public static final int STALL_LIMIT = 80;
    public static final int FREE_LIMIT = 85;
  }

  public final class DriveConstants {

    public static final double DEADZONE = 0.3;
    public static final double SPEED = 0.3;

    public static final int LEFT_FRONT_MOTOR_ID = 5;
    public static final int LEFT_BACK_MOTOR_ID = 2;
    public static final int RIGHT_FRONT_MOTOR_ID = 9;
    public static final int RIGHT_BACK_MOTOR_ID = 8;
  }

 
}
