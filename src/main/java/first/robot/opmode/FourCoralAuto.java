/*
 * Copyright 2026 FRCSoftware
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package first.robot.opmode;

import first.robot.FieldConstants;
import first.robot.Robot;
import org.wpilib.math.geometry.Pose2d;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.opmode.Autonomous;
import org.wpilib.opmode.PeriodicOpMode;

@Autonomous
public class FourCoralAuto extends PeriodicOpMode {

  private final Pose2d substationLocation = FieldConstants.handleFlip(new Pose2d(1.6, 0.86, Rotation2d.fromRadians(-2.2 + 3.14)));

  public FourCoralAuto(Robot robot) {
    // On autonomous enable, score four coral using the drivetrain, elevator, and indexer.
    //
    // For each pose in Poses.BLUE_REEF_J, BLUE_REEF_K, BLUE_REEF_L, and BLUE_REEF_I (wrapped in
    // FieldConstants.handleFlip):
    //  - Auto-align to the pose offset by Poses.REEF_PREALIGN_TRANSFORM and move the elevator to
    //    L4 at the same time.
    //  - Wait for the elevator to reach its setpoint.
    //  - Auto-align to the pose itself and wait until the drivetrain is at position.
    //  - Wait briefly for the coral to score.
    //  - Auto-align to the coral at FieldConstants.handleFlip(new Translation2d(7, -3)) while
    //    moving the elevator to stow and running the indexer at its intake voltage.
    //  - Wait for the drivetrain and the elevator to reach their targets, then stop the indexer.
    //
    // Hint: RobotModeTriggers.autonomous() fires when the robot enters autonomous. Use
    // Command.noRequirements to sequence the actions, and Drive.AutoAlignCommand
    // for the alignment moves.
  }
}
