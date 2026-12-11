/*
 * Copyright 2026 FRCSoftware
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package first.robot.opmode;

import first.robot.Robot;
import org.wpilib.command3.button.CommandXboxController;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.opmode.Utility;
import org.wpilib.tunable.TunableDouble;
import org.wpilib.tunable.Tunables;

import static org.wpilib.units.Units.Meters;

@Utility
public class ElevatorTuning extends PeriodicOpMode {
  private final TunableDouble elevatorPositionTunable;

  public ElevatorTuning(Robot robot) {
    CommandXboxController controller = new CommandXboxController(0);

    robot.drive.setDefaultCommand(robot.drive.getDriveCommand(controller));

    elevatorPositionTunable = Tunables.addDouble("Elevator Setpoint", 0);

    controller
        .a()
        .onTrue(
            robot.elevator.setPosition(
                () -> Meters.of(Math.clamp(elevatorPositionTunable.get(), 0, 1.347))));
  }

  @Override
  public void close() {
    Tunables.remove("Elevator Setpoint");
  }
}
