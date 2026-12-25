// Copyright (c) 2021-2026 Littleton Robotics
// http://github.com/Mechanical-Advantage
//
// Use of this source code is governed by a BSD
// license that can be found in the LICENSE file
// at the root directory of this project.

package frc.robot;

import org.wpilib.framework.RobotBase;

/*
 * DO NOT TOUCH THIS FILE
 *
 * This file handles the jump into the Robot
 * It finds RobotContainer and runs it
 *
 * You should not modify this file unless you have to
 * Only if you must run something before the Robot is initialized
 */

public final class Main {

  // Set an empty constructor
  // We do not need it

  private Main() {}

  // Entry function

  public static void main(String... args) {
    // Finds RobotContainer and runs it
    RobotBase.startRobot(Robot::new);
  }
}
