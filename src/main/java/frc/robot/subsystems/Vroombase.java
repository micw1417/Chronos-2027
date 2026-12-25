package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import frc.robot.Constants.DriveConstants;
import java.util.function.DoubleSupplier;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.hardware.bus.CANPort;

public class Vroombase implements Mechanism {

  // Assign motors

  public SparkMax leftBack = new SparkMax(CANPort.CAN_S0, DriveConstants.LEFT_BACK_MOTOR_ID, MotorType.kBrushless);
  public SparkMax rightBack =
      new SparkMax(CANPort.CAN_S0, DriveConstants.RIGHT_BACK_MOTOR_ID, MotorType.kBrushless);
  public SparkMax leftFront =
      new SparkMax(CANPort.CAN_S0, DriveConstants.LEFT_FRONT_MOTOR_ID, MotorType.kBrushless);
  public SparkMax rightFront =
      new SparkMax(CANPort.CAN_S0,  DriveConstants.RIGHT_FRONT_MOTOR_ID, MotorType.kBrushless);

  public SparkMaxConfig leftBackConfig = new SparkMaxConfig();
  public SparkMaxConfig rightBackConfig = new SparkMaxConfig();
  public SparkMaxConfig leftFrontConfig = new SparkMaxConfig();
  public SparkMaxConfig rightFrontConfig = new SparkMaxConfig();

  public Vroombase() {

    // Set idle modes for each motor

    rightFrontConfig.idleMode(IdleMode.kCoast);
    leftFrontConfig.idleMode(IdleMode.kCoast);
    rightBackConfig.idleMode(IdleMode.kCoast);
    leftBackConfig.idleMode(IdleMode.kCoast);

    // Give the configs to each motor

    rightFront.configure(
        rightFrontConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    leftFront.configure(
        leftFrontConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    rightBack.configure(
        rightBackConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    leftBack.configure(
        leftBackConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  // Moves the left side

  public void leftSide(double speed) {
    leftBack.setThrottle(DriveConstants.SPEED * speed);
    leftFront.setThrottle(DriveConstants.SPEED * speed);
  }

  // Moves the right side

  public void rightSide(double speed) {
    rightBack.setThrottle(DriveConstants.SPEED * speed);
    rightFront.setThrottle(DriveConstants.SPEED * speed);
  }

  // Moves the motor based on movement and turning
  // Classic Arcade Drive

  public void move(double move, double turn) {

    // This prevents small stick drift from moving the robot
    // If either variable is smaller than DEADZONE set it to 0

    if (Math.abs(move) < DriveConstants.DEADZONE) move = 0;
    if (Math.abs(turn) < DriveConstants.DEADZONE) turn = 0;

    // Setting math variables

    double mx = Math.max(Math.abs(move), Math.abs(turn));
    double total = move + turn;
    double diff = move - turn;

    // Math responsible for moving and turning the robot

    if (move > 0) {

      if (turn > 0) {
        leftSide(mx);
        rightSide(diff);
      } else {
        leftSide(total);
        rightSide(mx);
      }

    } else {

      if (turn > 0) {
        leftSide(total);
        rightSide(-1.0 * mx);
      } else {
        leftSide(-1.0 * mx);
        rightSide(diff);
      }
    }
  }

  // Supplies a RunCommand that moves the robot

  public Command moveCommand(DoubleSupplier left, DoubleSupplier right) {
    return run(coroutine -> {
        move(right.getAsDouble(), left.getAsDouble());
        coroutine.park();
    }).named("Vroombase.Move");
  }
}
