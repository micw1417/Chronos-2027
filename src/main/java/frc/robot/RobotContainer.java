// Copyright (c) 2021-2026 Littleton Robotics
// http://github.com/Mechanical-Advantage
//
// Use of this source code is governed by a BSD
// license that can be found in the LICENSE file
// at the root directory of this project.

package frc.robot;

import org.wpilib.command3.button.CommandXboxController;
import frc.robot.subsystems.Intake;
import frc.robot.subsystems.Shooter;
import frc.robot.subsystems.Vroombase;

public class RobotContainer {

  // Initialize Shooter and Intake

  private final Shooter shooter;
  private final Intake intake;

  // Initialize Drivebase (moves the robot)

  public final Vroombase vroombase = new Vroombase();

  // Xbox Controller (port 0)

  private final CommandXboxController controller = new CommandXboxController(0);

  /**
   * This is the primary function for robots
   *
   * <p>It is called from {@link Robot#Robot()} Which is called by {@link Main#Main()}
   *
   * <p>For more details head to {@link Main#Main()}
   */
  public RobotContainer() {

    // Shooter and Intake

    shooter = new Shooter();
    intake = new Intake();

    // Pass controller inputs into DriveBase
    // Default command means run this unless told otherwise

    vroombase.setDefaultCommand(
        vroombase.moveCommand(() -> controller.getLeftY(), () -> controller.getRightX()));

    // Shooter and Intake

    shooter.setDefaultCommand(shooter.setVoltageCommand(0));
    intake.setDefaultCommand(intake.setVoltageCommand(0));

    // Shooter (ABXY buttons)

    controller.a().whileTrue(shooter.setVoltageCommand(10.0));
    controller.b().whileTrue(shooter.setVoltageCommand(-6.0));
    controller.x().whileTrue(shooter.setVoltageCommand(6.0));
    controller.y().whileTrue(shooter.setVoltageCommand(20.0));
    // Intake

    controller.leftBumper().whileTrue(intake.setVoltageCommand(8));
    controller.rightBumper().whileTrue(intake.setVoltageCommand(-8));
  }
}
