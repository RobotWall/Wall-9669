// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import com.revrobotics.spark.SparkLowLevel.MotorType;
//import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkMax;
//import com.revrobotics.spark.config.SparkMaxConfig;

// NOTE, since we arent using the fancy stuff will need to insure that the current limits are all set correctly... 

import edu.wpi.first.util.sendable.SendableRegistry;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.drive.MecanumDrive;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;

import edu.wpi.first.wpilibj.XboxController;

// ^ (above) ^ importing repositories, rev and WPI/FIRST
// ~ (below) ~ is starting to define key variables and functions/ the actual code 



/** This is a demo program showing how to use Mecanum control with the MecanumDrive class. */
public class Robot extends TimedRobot {


  // setting drivetrain
  //private static final int kFrontLeftChannel = 4 ;  // these are the ports of the motors
  private static final int kRearLeftChannel  = 0 ;  // if front left dont work move to port 4 
  private static final int kFrontRightChannel= 7 ;
  private static final int kRearRightChannel = 5 ;
  
  // Setting driving control
  private static final int kJoystickChannel = 0; // what port on the computer is the Joystick plugged into

  private final MecanumDrive m_robotDrive;       // the mecanum drive control in WPI lib 
  private final XboxController m_stick;                // assigning the joystick to var m_stick

  // Setting brushless motors 
  private final SparkMax rollerMotor ;
  private final SparkMax ArmRight ;
  private final SparkMax ArmLeft ;
  private final SparkMax frontLeft; // PWM issue caused me to switch this one to CAN 

  // Setting control variables (these will be used to map buttons to actions)
  private double RollerSlow = 0.2; // motor move
  private double RollerSet = 0 ; // motor no move 

  private double ArmSlow = 0.3; 
  private double ArmSet = 0 ; 



  /** Called once at the beginning of the robot program. */
  public Robot() {


    // assigning the CAN channels that the drive motors are connected to
    frontLeft  = new SparkMax(4,MotorType.kBrushed); // F it , // PWM issue caused me to switch this one to CAN 
    PWMSparkMax rearLeft   = new PWMSparkMax(kRearLeftChannel);
    PWMSparkMax frontRight = new PWMSparkMax(kFrontRightChannel);
    PWMSparkMax rearRight  = new PWMSparkMax(kRearRightChannel);

   // adding our motors, the intake is rollerMotor (leftover from base example kitbot code)
   // the Arm motors are the arm left and right

   rollerMotor = new SparkMax(8, MotorType.kBrushless) ;

   ArmRight= new SparkMax(2, MotorType.kBrushless) ;
   ArmLeft = new SparkMax(6, MotorType.kBrushless) ; 
    // Oura bot code had this a private final then the motor name and everything, cus the private was already assigned above... 
    // if fails use full Oura bot use case 
    // Note for CAN, no 0, starts at 1. 1 is the PDH, so start at 2 and go up!


    // Invert the right side motors. (use for drive train)
    // You may need to change or remove this to match your robot.
    frontRight.setInverted(true); // Part of the WPI/FIRST Mecanum Drive Control
    rearRight.setInverted(true);

   // setting Arm Leader and Follower 
   // the Left will follow the right but inversed 
      // lol keeps yelling, think the command is a bit messed up some how, likely a library or formatting issue
    // ArmLeft.follow(ArmRight);
    // ArmLeft.setInverted();

    
    m_robotDrive = new MecanumDrive(frontLeft::set, rearLeft::set, frontRight::set, rearRight::set);
    // this defines the motors that are being set for Mecanum Chassis

    m_stick = new XboxController(kJoystickChannel); 
    // now setting the channel of the joystick to the value set above

    SendableRegistry.addChild(m_robotDrive, frontLeft);
    SendableRegistry.addChild(m_robotDrive, rearLeft);
    SendableRegistry.addChild(m_robotDrive, frontRight);
    SendableRegistry.addChild(m_robotDrive, rearRight);
    // TBH no idea. part of example code, dont mess with it 

  }



  @Override
  public void teleopPeriodic() {



    // Drive code for teleop - controls go here

    // Use the joystick Y axis for forward movement, X axis for lateral movement, and Z axis for rotation.
    m_robotDrive.driveCartesian(-m_stick.getLeftY(), -m_stick.getLeftX(), -m_stick.getRightX());

    // Roller Control 
    if(m_stick.getAButton()) {
      RollerSet = RollerSlow;
      // climber go one way 
    }
    else if(m_stick.getBButton()){
      RollerSet = -RollerSlow;
      // roller go other way 
    }
    else{
      RollerSet = 0 ; 
      // Roller dose nothing...
    }
  
    rollerMotor.set(RollerSet);



    // Arm Control 
    if(m_stick.getLeftBumperButton()) {
      ArmSet = ArmSlow;
      // Arm go one way 
      }
    else if(m_stick.getRightBumperButton()){
      ArmSet = -ArmSlow;
      // Arm go other way 
      }
    else{
      ArmSet = 0 ; 
      // Arm dose nothing... 
      }
    
    ArmRight.set(ArmSet);
    ArmLeft.set(-ArmSet);

    // the arm left and right prob should be set as leader/follower then one be inverted. 
    // But for now this should in theory work, does the same thing...

    // note, in arm config need to be sure set to break mode! 
    

  }
}
