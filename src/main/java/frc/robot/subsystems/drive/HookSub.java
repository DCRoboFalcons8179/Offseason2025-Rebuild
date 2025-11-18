// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.drive;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class HookSub extends SubsystemBase {
  /** Creates a new HangSub. */
  private final TalonFX hook = new TalonFX(Constants.HookConstants.hookID);

  private final PositionVoltage positionControl = new PositionVoltage(0);

  public HookSub() {
    TalonFXConfiguration hookConfiguration = new TalonFXConfiguration();

    hookConfiguration.Slot0.kP = Constants.HookConstants.HookPID.kP;
    hookConfiguration.Slot0.kI = Constants.HookConstants.HookPID.kI;
    hookConfiguration.Slot0.kD = Constants.HookConstants.HookPID.kD;

    hook.setNeutralMode(NeutralModeValue.Brake);

    hook.setPosition(0);
  }

  @Override
  public void periodic() {
    
    // This method will be called once per scheduler run
  }

  public void setPosition(double position){
    hook.setControl(positionControl.withPosition(hook.getPosition().getValueAsDouble() + position));
  }

  public void hang(double power){
    hook.set(power);
  }

  public double getCurrentPosition(){
    return hook.getPosition().getValueAsDouble();
  }
}
