/*
 * Copyright 2026 FRCSoftware
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package first.robot;

import first.robot.mechanisms.Drive;
import first.robot.mechanisms.Elevator;
import first.robot.mechanisms.Indexer;
import org.wpilib.command3.Scheduler;
import org.wpilib.framework.OpModeRobot;
import org.wpilib.telemetry.Telemetry;

public class Robot extends OpModeRobot {

  public final Drive drive;
  public final Elevator elevator;
  public final Indexer indexer;

  public Robot() {
    drive = new Drive();
    elevator = new Elevator();
    indexer = new Indexer();
  }

  @Override
  public void robotPeriodic() {
    drive.periodic();
    elevator.periodic();
    indexer.periodic();

    Scheduler.getDefault().run();

    Telemetry.log("Scheduler", Scheduler.getDefault());
  }
}
