/*
 * Copyright 2026 FRCSoftware
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package first.robot.opmode;

import first.robot.Robot;
import first.robot.mechanisms.Elevator;
import first.robot.mechanisms.Indexer;
import org.wpilib.command3.button.CommandXboxController;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.opmode.Teleop;

@Teleop
public class TeleopMode extends PeriodicOpMode {

  public TeleopMode(Robot robot) {
    CommandXboxController controller = new CommandXboxController(0);

    robot.drive.setDefaultCommand(robot.drive.getDriveCommand(controller));
    robot.indexer.setDefaultCommand(robot.indexer.setVoltage(Indexer.Voltages.OFF));

    controller.a().onTrue(robot.elevator.setPosition(Elevator.Positions.L2));
    controller.b().onTrue(robot.elevator.setPosition(Elevator.Positions.L3));
    controller.y().onTrue(robot.elevator.setPosition(Elevator.Positions.L4));
    controller.x().onTrue(robot.elevator.setPosition(Elevator.Positions.STOW));

    controller.leftTrigger().onTrue(robot.indexer.setVoltage(Indexer.Voltages.INTAKE));
  }
}
