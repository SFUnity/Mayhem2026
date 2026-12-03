package frc.robot.subsystems.pivot;

import edu.wpi.first.math.util.Units;

public class PivotConstants {
  public static final int pivotID = 18;
  public static final double pivotVolts = 5.0;
  public static final double pivotStatorCurrentThreshold = 20.0;
  public static final double minAngleDegs = Units.degreesToRotations(10);
  public static final double maxAngleDegs = Units.degreesToRotations(180);
  public static final double armLengthMeters = Units.inchesToMeters(15);
  public static final double gearRatio = 45.0 * 34.0 / 12.0;
  public static final int motorID = 0;
  public static final double supplyCurrentLimit = 80.0;
  public static final double kP = 0.1;
  public static final double kD = 0.0;
  public static final double kV = 0.0;
  public static final double acceleration = 90.0;
  public static final double velocity = 45.0;
  public static final double F_DOWN_ANGLE = 0.0;
  public static final double F_L1_ANGLE = 3.82;
  public static final double F_L1Stack_ANGLE = 27.2;
  public static final double F_L2_ANGLE = 50.0;
  public static final double B_L2_ANGLE = 130.0;
  public static final double B_L1Stack_ANGLE = 152.2;
  public static final double B_L1_ANGLE = 176.2;
}
