// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.util.sendable.SendableRegistry;
//import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj.XboxController;

// Marty Notes 
  // Since we are using 4 motors, had to add the two. WPI recommends to make them be a leader and follower (so added that)
  // Might need to find if the Joysticks work or if they need to be swapped to the xbox controls, that isnt too bad
  // Last thing will just to add the climber code incase we do need it

/**
 * This is a demo program showing the use of the DifferentialDrive class. Runs the motors with
 * arcade steering.
 */
public class Robot extends TimedRobot {

  // Left Motors
  private final PWMSparkMax m_leftRearMotor = new PWMSparkMax(0);
  private final PWMSparkMax m_leftFrontMotor = new PWMSparkMax(1);
  // Right Motors 
  private final PWMSparkMax m_rightRearMotor = new PWMSparkMax(5);
  private final PWMSparkMax m_rightFrontMotor = new PWMSparkMax(7);

  private final PWMSparkMax m_climber = new PWMSparkMax(9);

  // note 2,3,4,8 dont work... 

  // still missing something for the climber 

private


  private final DifferentialDrive m_robotDrive =
      new DifferentialDrive(m_leftRearMotor::set, m_rightRearMotor::set);
  private final XboxController m_stick = new XboxController(0);


  

  /** Called once at the beginning of the robot program. */
  public Robot() {
  
        // The Front will follow the rears 
        m_leftRearMotor.addFollower(m_leftFrontMotor) ; 
        m_rightRearMotor.addFollower(m_rightFrontMotor) ; 

        

    // Left Motors
    SendableRegistry.addChild(m_robotDrive, m_leftRearMotor);
    SendableRegistry.addChild(m_robotDrive, m_leftFrontMotor);
    // Right Motors
    SendableRegistry.addChild(m_robotDrive, m_rightRearMotor);
    SendableRegistry.addChild(m_robotDrive, m_rightFrontMotor);



     // We need to invert one side of the drivetrain so that positive voltages
     // result in both sides moving forward. Depending on how your robot's
     // gearbox is constructed, you might have to invert the left side instead.
     m_rightRearMotor.setInverted(true);
    
  }

  @Override
  public void teleopPeriodic() {
    // Drive with arcade drive.
    // That means that the Y axis drives forward
    // and backward, and the X turns left and right.
    m_robotDrive.arcadeDrive(-m_stick.getLeftY()/2, -m_stick.getLeftX()/2);

    m_climber.set(m_stick.getRightTriggerAxis()); 
    m_climber.set(-m_stick.getLeftTriggerAxis()); 


    // // climber go one way 
    // if (m_stick.getLeftBumperButton()) { 
    //   m_climber.setInverted(.7);
    // }
    // else { 
    //   m_climber.set(0);
    // }

    // // climber go another way 
    // if (m_stick.getRightBumperButton()) {
    //   m_climber.set(.7) ; 
    // }
    // else { 
    //   m_climber.set(0);
    // }


  }
}
