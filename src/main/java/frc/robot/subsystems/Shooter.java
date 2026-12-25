package frc.robot.subsystems;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkFlexConfig;

import frc.robot.Constants.ShooterConstants;

public class Shooter implements Mechanism {

  // Initializing variables for motors

  private final SparkFlex leftLeader =
      new SparkFlex(null, ShooterConstants.LEFT_LEADER_ID, MotorType.kBrushless);

  private final SparkFlex rightLeader =
      new SparkFlex(null, ShooterConstants.RIGHT_LEADER_ID, MotorType.kBrushless);

  // Motor configs

  private final SparkFlexConfig leftConfig = new SparkFlexConfig();
  private final SparkFlexConfig rightConfig = new SparkFlexConfig();

  // Main shooter init function
  // Aka the constructor

  public Shooter() {

    // Setting what the motor does on idle

    leftConfig.idleMode(IdleMode.kCoast);
    rightConfig.idleMode(IdleMode.kCoast);

    // Left is inverted but right is not
    // This is because of its physical setup

    leftConfig.inverted(true);
    rightConfig.inverted(false);

    // Give the configs to the motors

    leftLeader.configure(
        leftConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    rightLeader.configure(
        rightConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }


  // Returns a RunCommand that sets voltage
  public Command setVoltageCommand(double voltage) {
    return run(coroutine -> {
      leftLeader.setVoltage(voltage);
      rightLeader.setVoltage(voltage);
      coroutine.park();
    }).named("Intake.setVoltage");
    // return new RunCommand(() -> setVoltage(voltage), this);
  }
}
