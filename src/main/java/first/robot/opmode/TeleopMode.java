/*
 * Copyright 2026 FRCSoftware
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package first.robot.opmode;

import first.robot.Robot;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.opmode.Teleop;

@Teleop
public class TeleopMode extends PeriodicOpMode {

  public TeleopMode(Robot robot) {
    // Create a CommandXboxController on port 0.
    // Then, set robot.drive.getDriveCommand(controller) as the default command for the drivetrain,
    // and set robot.indexer.setVoltage(Indexer.Voltages.OFF) as the default command for the
    // indexer.

    // Then, configure the elevator presets. Make the A button move the elevator to L2,
    // B to L3, Y to L4, and X to stow.

    // Finally, make the left trigger run the intake.
  }
}
