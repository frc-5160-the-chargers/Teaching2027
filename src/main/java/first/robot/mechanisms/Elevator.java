/*
 * Copyright 2026 FRCSoftware
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package first.robot.mechanisms;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.hardware.bus.CANPort;
import org.wpilib.units.measure.Distance;
import org.wpilib.units.measure.LinearVelocity;
import org.wpilib.units.measure.Voltage;

import java.util.function.Supplier;

import static org.wpilib.units.Units.Meters;

public class Elevator implements Mechanism {

  private static class Constants {
    static final int LEADER_ID = 20;
    static final int FOLLOWER_ID = 21;
    static final CANBus BUS = new CANBus(CANPort.CAN_S1);

    static final InvertedValue LEADER_INVERSION = InvertedValue.Clockwise_Positive;
    static final MotorAlignmentValue FOLLOWER_ALIGNMENT = MotorAlignmentValue.Opposed;

    static final double GEAR_RATIO =
        (44.0 / 14.0) * (42.0 / 22.0); // Two stage, 14:44, 22:44 reductions
    static final Distance PULLEY_CIRCUMFERENCE =
        Meters.of(24 * 0.005); // Convert 24t pulley to circumference, in m

    static final double kS = 0;
    static final double kG = 0.294;
    static final double kV = 0.118;
    static final double kA = 0.001;
    static final double kP = 25;
    static final double kI = 0;
    static final double kD = 3.2;

    static final Distance POSITION_TOLERANCE = Meters.of(0.5);
  }

  public Elevator() {
    // TODO: Configure the leader and follower motors.
  }

  public void periodic() {
    // TODO: Update the simulation, signals, and telemetry.
  }

  public Command setVoltage(Voltage voltage) {
    // TODO: Return a command that applies the voltage.
    return null;
  }

  public Command setPosition(Distance position) {
    // TODO: Return a command that moves to the position.
    return null;
  }

  public Command setPosition(Supplier<Distance> position) {
    // TODO: Return a command that tracks the supplied position.
    return null;
  }

  public Command setPosition(Positions position) {
    // TODO: Return a command that moves to the preset position.
    return null;
  }

  public Distance getPosition() {
    // TODO: Return the elevator position.
    return null;
  }

  public LinearVelocity getVelocity() {
    // TODO: Return the elevator velocity.
    return null;
  }

  public Voltage getAppliedVoltage() {
    // TODO: Return the applied motor voltage.
    return null;
  }

  public Distance getSetpoint() {
    // TODO: Return the current setpoint.
    return null;
  }

  public boolean isAtPosition(Distance position) {
    // TODO: Return whether the elevator is at the position.
    return false;
  }

  public boolean isAtSetpoint() {
    // TODO: Return whether the elevator is at its setpoint.
    return false;
  }

  public enum Positions {
    STOW(Meters.of(0)),
    L2(Meters.of(0.1)),
    L3(Meters.of(0.5)),
    L4(Meters.of(1.2));

    private final Distance position;

    Positions(Distance position) {
      this.position = position;
    }
  }
}
