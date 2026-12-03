package org.firstinspires.ftc.teamcode.constants;

/**
 * Enum containing all hardware device names as defined in the port mapping document.
 * Uses CH_ prefix for Control Hub devices and EH_ prefix for Expansion Hub devices.
 * The config on the Control Hub and Expansion Hub should match these names.
 */
public enum DeviceNames {

  // === CONTROL HUB MOTORS ===
  CH_MOTOR_0("CH_MOTOR_0"),//this is the left rear. The black / red are reversed!
  CH_MOTOR_1("CH_MOTOR_1"),//this is the right rear. The black / red are reversed!
  CH_MOTOR_2("CH_MOTOR_2"),//this the front left
  CH_MOTOR_3("CH_MOTOR_3"),//this is the right front

  // === EXPANSION HUB MOTORS ===
  EH_MOTOR_0("EH_MOTOR_0"),//this is the shooter
  EH_MOTOR_1("EH_MOTOR_1"),//this is the top intake
  EH_MOTOR_2("EH_MOTOR_2"),//this is the conveyor
  EH_MOTOR_3("EH_MOTOR_3"),//

  // === CONTROL HUB SERVOS ===
  CH_SERVO_0("CH_SERVO_0"),//this is the left intake. for the pollen
  CH_SERVO_1("CH_SERVO_1"),//right intake. for the pollen
  CH_SERVO_2("CH_SERVO_2"),//
  CH_SERVO_3("CH_SERVO_3"),//
  CH_SERVO_4("CH_SERVO_4"),//

  // === EXPANSION HUB SERVOS ===
  EH_SERVO_0("EH_SERVO_0"),//
  EH_SERVO_1("EH_SERVO_1"),//
  EH_SERVO_2("EH_SERVO_2"),//
  EH_SERVO_3("EH_SERVO_3"),//
  EH_SERVO_4("EH_SERVO_4"),//

  // === CONTROL HUB ANALOG
  CH_ANALOG_0("CH_ANALOG_0"),//
  CH_ANALOG_1("CH_ANALOG_1"),//

  // === CONTROL HUB I2C ===
  CH_I2C_0("CH_I2C_0"),//
  CH_I2C_1("CH_I2C_1"),//
  CH_I2C_2("CH_I2C_2"),//
  CH_I2C_3("CH_I2C_3"),//

  // === EXPANSION HUB ANALOG
  EH_ANALOG_0("EH_ANALOG_0"),//
  EH_ANALOG_1("EH_ANALOG_1"),//

  // === EXPANSION HUB I2C ===
  EH_I2C_0("EH_I2C_0"),//
  EH_I2C_1("EH_I2C_1"),//
  EH_I2C_2("EH_I2C_2"),//
  EH_I2C_3("EH_I2C_3"),//

  // === CONTROL HUB DIGITAL ===
  CH_DIGITAL_0("CH_DIGITAL_0"),
  CH_DIGITAL_1("CH_DIGITAL_1"),
  CH_DIGITAL_2("CH_DIGITAL_2"),
  CH_DIGITAL_3("CH_DIGITAL_3"),
  CH_DIGITAL_4("CH_DIGITAL_4"),
  CH_DIGITAL_5("CH_DIGITAL_5"),
  CH_DIGITAL_6("CH_DIGITAL_6"),
  CH_DIGITAL_7("CH_DIGITAL_7"),

  // === EXPANSION HUB DIGITAL ===
  EH_DIGITAL_0("EH_DIGITAL_0"),
  EH_DIGITAL_1("EH_DIGITAL_1"),
  EH_DIGITAL_2("EH_DIGITAL_2"),
  EH_DIGITAL_3("EH_DIGITAL_3"),
  EH_DIGITAL_4("EH_DIGITAL_4"),
  EH_DIGITAL_5("EH_DIGITAL_5"),
  EH_DIGITAL_6("EH_DIGITAL_6"),
  EH_DIGITAL_7("EH_DIGITAL_7"),

  // === CAMERAS ===
  WEBCAM_1("Webcam 1");

  private final String deviceName;

  DeviceNames(String deviceName) {
    this.deviceName = deviceName;
  }

  public String getDeviceName() {
    return deviceName;
  }

  @Override
  public String toString() {
    return deviceName;
  }
}