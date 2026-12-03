package org.firstinspires.ftc.teamcode.hardware.subsystems;

import java.util.List;

import org.firstinspires.ftc.teamcode.hardware.devices.Motor;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

public class Conveyor {
    private final List<Motor> motors;

    public Conveyor(Motor... motors) {
        this.motors = List.of(motors);
    }

    public Conveyor(double ppr, DcMotorEx... motors) {
        this.motors = new java.util.ArrayList<>();
        if (motors != null) {
            for (DcMotorEx motor : motors) {
                if (motor != null) {
                    this.motors.add(new Motor(motor, ppr));
                }
            }
        }
    }

    public void setPower(double power) {
        for (Motor m : motors)
            m.setPower(power);
    }

    public double getPower() {
        double sum = 0.0;
        for (Motor m : motors)
            sum += m.getPower();
        return motors.isEmpty() ? 0.0 : sum / motors.size();
    }

    public void setMode(DcMotor.RunMode mode) {
        for (Motor m : motors)
            m.setMode(mode);
    }

    public DcMotor.RunMode getMode() {
        return motors.isEmpty() ? DcMotor.RunMode.RUN_WITHOUT_ENCODER : motors.get(0).getMode();
    }

    public void setZeroPowerBehavior(DcMotor.ZeroPowerBehavior behavior) {
        for (Motor m : motors)
            m.setZeroPowerBehavior(behavior);
    }

    public DcMotor.ZeroPowerBehavior getZeroPowerBehavior() {
        return motors.isEmpty() ? DcMotor.ZeroPowerBehavior.FLOAT : motors.get(0).getZeroPowerBehavior();
    }

    public void setVelocity(double angularRate) {
        for (Motor m : motors)
            m.setVelocity(angularRate);
    }

    public double getVelocity() {
        double sum = 0.0;
        for (Motor m : motors)
            sum += m.getVelocity();
        return motors.isEmpty() ? 0.0 : sum / motors.size();
    }

    public void setRPM(double rpm) {
        for (Motor m : motors)
            m.setRPM(rpm);
    }

    public double getRPM() {
        double sum = 0.0;
        for (Motor m : motors)
            sum += m.getRPM();
        return motors.isEmpty() ? 0.0 : sum / motors.size();
    }

    public void setTargetPosition(int position) {
        for (Motor m : motors)
            m.setTargetPosition(position);
    }

    public int getCurrentPosition() {
        double sum = 0.0;
        for (Motor m : motors)
            sum += m.getCurrentPosition();
        return motors.isEmpty() ? 0 : (int) (sum / motors.size());
    }

    public boolean atSpeed(double targetVelocity) {
        for (Motor m : motors)
            if (!m.atSpeed(targetVelocity))
                return false;
        return true;
    }

    public boolean atSpeedRPM(double targetRPM) {
        for (Motor m : motors)
            if (!m.atSpeedRPM(targetRPM))
                return false;
        return true;
    }
}