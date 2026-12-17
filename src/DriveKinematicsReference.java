package org.firstinspires.ftc.teamcode;

/**
 * FTC Team #33739 - Post-Season Control Architecture Reference
 * Demonstrates differential drivetrain kinematics, joystick deadzone filtering,
 * and proportional encoder-based autonomous distance control.
 */
public class DriveKinematicsReference {

    // Hardware configuration constants (28 PPR motor * 40:1 gearbox = 1120 ticks/rev)
    private static final double TICKS_PER_MOTOR_REV = 1120.0;
    private static final double WHEEL_DIAMETER_INCHES = 4.0;
    private static final double TICKS_PER_INCH = TICKS_PER_MOTOR_REV / (WHEEL_DIAMETER_INCHES * Math.PI);
    private static final double JOYSTICK_DEADZONE = 0.05;

    /**
     * Computes normalized left and right motor powers for TeleOp arcade drive.
     */
    public static double[] computeTeleOpPower(double forwardInput, double turnInput) {
        double forward = applyDeadzone(forwardInput);
        double turn = applyDeadzone(turnInput);

        double leftPower = forward + turn;
        double rightPower = forward - turn;

        // Normalize powers so neither motor exceeds [-1.0, 1.0]
        double maxMagnitude = Math.max(Math.abs(leftPower), Math.abs(rightPower));
        if (maxMagnitude > 1.0) {
            leftPower /= maxMagnitude;
            rightPower /= maxMagnitude;
        }

        return new double[]{leftPower, rightPower};
    }

    /**
     * Converts target linear travel distance (inches) into encoder tick targets.
     */
    public static int inchesToEncoderTicks(double targetInches) {
        return (int) Math.round(targetInches * TICKS_PER_INCH);
    }

    /**
     * Filters minor analog stick drift around center zero.
     */
    private static double applyDeadzone(double value) {
        return (Math.abs(value) < JOYSTICK_DEADZONE) ? 0.0 : value;
    }
}
