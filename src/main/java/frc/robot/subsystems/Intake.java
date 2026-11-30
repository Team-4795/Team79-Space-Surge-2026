package frc.robot.subsystems;

import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.IntakeConstants;

public class Intake extends SubsystemBase{

    private PWMSparkMax intakeMotor = new PWMSparkMax(IntakeConstants.intakeMotorID);

    public Intake() {}

    public void setIntakePower(double speed) {
        intakeMotor.set(speed);
    }
}