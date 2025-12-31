// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.util.sendable.SendableRegistry;
import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.drive.MecanumDrive;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;

/** This is a demo program showing how to use Mecanum control with the MecanumDrive class. */
public class Robot extends TimedRobot {
  private static final int kFrontLeftChannel = 5;
  private static final int kRearLeftChannel = 1 ; 
  private static final int kFrontRightChannel = 4;
  private static final int kRearRightChannel = 0;

  private final SparkMax rollerMotor = new SparkMax(5, MotorType.kBrushless) ;

  private final SparkMax ArmRight = new SparkMax(5, MotorType.kBrushless) ;
  private final SparkMax ArmLeft = new SparkMax(5, MotorType.kBrushless) ; 


  // private static final int kIntake = 8; // lol it yelled at me so hard coded
  // private static final int karmleftmotor = 2 ;
  // private static final int karmrightmotor = 6;

  private static final int kJoystickChannel = 0;

  private final MecanumDrive m_robotDrive; 
  private final XboxController m_stick; 
  

  /** Called once at the beginning of the robot program. */
  public Robot() {
    PWMSparkMax frontLeft = new PWMSparkMax(kFrontLeftChannel);
    PWMSparkMax rearLeft = new PWMSparkMax(kRearLeftChannel);
    PWMSparkMax frontRight = new PWMSparkMax(kFrontRightChannel);
    PWMSparkMax rearRight = new PWMSparkMax(kRearRightChannel);

    // PWMSparkMax ArmLeftMtr = new PWMSparkMax(2,MotorType.kBrushless) ; 
    // PWMSparkMax ArmRightMtr = new PWMSparkMax(6,MotorType.kBrushless) ;

    // idk fancy stuff figure it out later 
    // rollerConfig.smartCurrentLimit(35);
    // rollerConfig.voltageCompensation(10);
    // rollerMotor.configure(rollerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    // Invert the right side motors.
    // You may need to change or remove this to match your robot.
    frontRight.setInverted(true);
    rearRight.setInverted(true);

    m_robotDrive = new MecanumDrive(frontLeft::set, rearLeft::set, frontRight::set, rearRight::set);

    m_stick = new XboxController(kJoystickChannel);

    SendableRegistry.addChild(m_robotDrive, frontLeft);
    SendableRegistry.addChild(m_robotDrive, rearLeft);
    SendableRegistry.addChild(m_robotDrive, frontRight);
    SendableRegistry.addChild(m_robotDrive, rearRight);

  }

  @Override
  public void teleopPeriodic() {

    // Drive code for teleop 

    // Use the joystick Y axis for forward movement, X axis for lateral
    // movement, and Z axis for rotation.
    m_robotDrive.driveCartesian(-m_stick.getY(), -m_stick.getX(), -m_stick.getZ());

    // Code for Intake

    if (m_stick.getAButton()) { 
      rollerMotor.set(.75) ;
    }
    else if (m_stick.getBButton()) {
      rollerMotor.set(-.75) ; 
    }

    // Code For Arm


  }
}
