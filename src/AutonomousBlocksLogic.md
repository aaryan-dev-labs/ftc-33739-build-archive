# FTC Team #33739 — Autonomous State Machine (FTC Blocks Workflow)

During rapid match-day iteration and pit adjustments, our team utilized **FTC Blocks** alongside **Java** to quickly tune autonomous timing, servo positions, and encoder thresholds without full Gradle rebuild delays.

## Autonomous Execution Sequence (30-Second Period)

1. **Initialization (`waitForStart`):**
   * Set `leftDrive` direction to `REVERSE`, `rightDrive` direction to `FORWARD`.
   * Set `ZERO_POWER_BEHAVIOR` to `BRAKE` on all drivetrain motors to prevent drift on foam tiles.
   * Reset drive encoders (`STOP_AND_RESET_ENCODER`) and set intake servo to `STOWED` position (`0.15`).

2. **Phase 1 — Forward Approach (0.0s – 2.2s):**
   * Set `RUN_TO_POSITION` target = `1650` ticks (~18.5 inches).
   * Apply `0.55` motor power; loop `while (opModeIsActive() && leftDrive.isBusy())` with telemetry output (`Current Ticks`, `Battery Voltage`).

3. **Phase 2 — Mechanism Actuation (2.2s – 3.5s):**
   * Cut drive power to `0.0`.
   * Command arm actuator to `DEPLOY` angle and release game element via intake servo (`0.85`), followed by `400ms` stabilization sleep.

4. **Phase 3 — Alliance Zone Parking (3.5s – 5.5s):**
   * Reverse/strafe to designated parking tile (`-900` ticks at `0.50` power) and hold brake state until TeleOp transition.
