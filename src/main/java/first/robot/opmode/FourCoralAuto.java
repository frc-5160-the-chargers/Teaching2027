/*
 * Copyright 2026 FRCSoftware
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package first.robot.opmode;

import first.robot.FieldConstants;
import first.robot.Poses;
import first.robot.Robot;
import first.robot.mechanisms.Drive;
import first.robot.mechanisms.Elevator;
import first.robot.mechanisms.Indexer;
import org.wpilib.command3.Command;
import org.wpilib.command3.button.RobotModeTriggers;
import org.wpilib.math.geometry.Pose2d;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.geometry.Translation2d;
import org.wpilib.opmode.Autonomous;
import org.wpilib.opmode.PeriodicOpMode;

import java.util.List;

import static org.wpilib.units.Units.Seconds;

@Autonomous
public class FourCoralAuto extends PeriodicOpMode {
  private final Drive drive;
  private final Elevator elevator;
  private final Indexer indexer;

  private final Pose2d substationLocation = FieldConstants.handleFlip(new Pose2d(1.6, 0.86, Rotation2d.fromRadians(-2.2 + 3.14)));

  public FourCoralAuto(Robot robot) {
    drive = robot.drive;
    elevator = robot.elevator;
    indexer = robot.indexer;

    drive.setPose(
        FieldConstants.handleFlip(new Pose2d(new Translation2d(1.4, -1.3), Rotation2d.k180deg)));

    var autoCommand = Command.noRequirements(coroutine -> {
      for (var pose :
          List.of(
              FieldConstants.handleFlip(Poses.BLUE_REEF_J),
              FieldConstants.handleFlip(Poses.BLUE_REEF_K),
              FieldConstants.handleFlip(Poses.BLUE_REEF_L),
              FieldConstants.handleFlip(Poses.BLUE_REEF_I))) {
        // Scoring Sequence
        coroutine.fork(
            new Drive.AutoAlignCommand(
                drive, pose.transformBy(Poses.REEF_PREALIGN_TRANSFORM))
                .withRunContinuously(true));
        coroutine.fork(elevator.setPosition(Elevator.Positions.L4));
        coroutine.waitUntil(() -> elevator.isAtPosition(elevator.getSetpoint()));

        Drive.AutoAlignCommand reefAlign =
            new Drive.AutoAlignCommand(drive, pose).withRunContinuously(true);
        coroutine.fork(reefAlign);
        coroutine.waitUntil(reefAlign::atPosition);

        coroutine.wait(Seconds.of(0.25));

        // Intake Sequence
        Drive.AutoAlignCommand intakeAlign = new Drive.AutoAlignCommand(drive, substationLocation);
        coroutine.fork(
            intakeAlign,
            elevator.setPosition(Elevator.Positions.STOW),
            indexer.setVoltage(Indexer.Voltages.INTAKE));
        coroutine.waitUntil(intakeAlign::atPosition);
        coroutine.waitUntil(() -> elevator.isAtPosition(elevator.getSetpoint()));
        coroutine.fork(indexer.setVoltage(Indexer.Voltages.OFF));
      }
    })
      .named("4 Coral Auto");

    RobotModeTriggers.autonomous().onTrue(autoCommand);
  }
}
