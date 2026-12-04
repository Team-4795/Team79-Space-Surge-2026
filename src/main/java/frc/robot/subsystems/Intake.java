package frc.robot.subsystems;

import edu.wpi.first.wpilibj.motorcontrol.MotorController;
import edu.wpi.first.wpilibj.motorcontrol.PWMTalonSRX;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.IntakeConstants;

public class Intake extends SubsystemBase{

    private MotorController intakeMotor = new PWMTalonSRX(IntakeConstants.intakeMotorID);

    public void setIntakePower(double speed) {
        intakeMotor.setVoltage(speed);
    }
}