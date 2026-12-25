package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.hardware.bus.CANPort;

import frc.robot.Constants.IntakeConstants;

public class Intake implements Mechanism {

  // Setup motors

  private final SparkMax sparkMax = new SparkMax(CANPort.CAN_S0, IntakeConstants.MOTOR_ID, MotorType.kBrushed);
  private final SparkMaxConfig config = new SparkMaxConfig();

  public Intake() {

    // Set current limits

    config.smartCurrentLimit(IntakeConstants.STALL_LIMIT, IntakeConstants.FREE_LIMIT);

    // On idle dont apply voltage

    config.idleMode(IdleMode.kCoast);

    // Apply config to motor

    sparkMax.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  @Override
  public Command idle() {
    return run(coroutine -> {
          coroutine.awaitAll(hood.idle(), flywheel.idle());
        })
        .named("Shooter.Idle");
      return Mechanism.super.idle();
  }

  // Returns RunCommand that sets voltage
  public Command setVoltageCommand(double voltage) {
    return run(
      coroutine -> {
        sparkMax.setVoltage(voltage);

        coroutine.park();
      }
    ).named("Intake.setVoltage");
  }
}
