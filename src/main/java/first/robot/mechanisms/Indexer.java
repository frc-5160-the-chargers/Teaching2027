/*
 * Copyright 2026 FRCSoftware
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package first.robot.mechanisms;

import com.ctre.phoenix6.CANBus;
import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.hardware.bus.CANPort;
import org.wpilib.units.measure.Voltage;

import static org.wpilib.units.Units.Volts;

public class Indexer implements Mechanism {
  private static class Constants {
    static final int MOTOR_ID = 35;
    static final CANBus BUS = new CANBus(CANPort.CAN_S1);

    static final double GEAR_RATIO = (48.0 / 12.0); // One stage, 48:12 reduction

    static final double MOMENT_OF_INERTIA = 0.00001;
  }

  public Indexer() {
    // TODO: Configure the motor, including simulation.
  }

  public void periodic() {
    // TODO: Update the simulation, refresh signals, and log telemetry.
  }

  public void simPeriodic() {
    // TODO: Advance the flywheel simulation.
  }

  public Command setVoltage(Voltage voltage) {
    // TODO: Return a command that applies the voltage.
    return null;
  }

  public Command setVoltage(Voltages voltage) {
    // TODO: Return a command that applies the preset voltage.
    return null;
  }

  public Voltage getAppliedVoltage() {
    // TODO: Return the applied motor voltage.
    return null;
  }

  public enum Voltages {
    OFF(Volts.of(0)),
    INTAKE(Volts.of(12));

    private final Voltage voltage;

    Voltages(Voltage voltage) {
      this.voltage = voltage;
    }
  }
}
