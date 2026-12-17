# FTC Robotics Team #33739 — Build & Control Systems Archive

**Role:** Founder, Team Lead, Lead Programmer & On-Field Driver  
**Affiliation:** Kendriya Vidyalaya Sangathan (First-ever FTC team in KVS history)  
**Competition Results:**
* **National Championship:** Rank #16 & **Judges' Choice Award (National Level)**
* **Regional Qualifier:** Rank #8 & **Judges' Choice Award (State/Regional Level)**

---

### Engineering Overview
Built a full-scale FIRST Tech Challenge competition robot from scratch on a constrained rural budget without pre-existing institutional templates. Led mechanical assembly, sensor integration, hybrid **Java / FTC Blocks** programming, and live pit-crew diagnostics.

### Key Technical Highlights
* **Hybrid Control Workflow (Java + FTC Blocks):** Combined **Java** (for custom drivetrain kinematics, joystick deadzone filtering, and normalized motor power math) with **FTC Blocks** (for rapid pit-side autonomous timing and servo calibration between qualifier matches).
* **Custom Drivetrain & Chassis Fabrication:** Engineered a high-torque drivetrain capable of rapid field navigation and intake actuation using locally sourced hardware and standard FTC actuators.
* **High-Pressure Pit Engineering:** Executed a critical main drive-chain failure repair and control-loop reload within a 90-second match-staging window during qualifiers.

---

### Repository Structure
* `src/DriveKinematicsReference.java` — Java implementation of differential drivetrain kinematics, deadzone filtering, and encoder tick conversion.
* `src/AutonomousBlocksLogic.md` — Structured state-machine breakdown of the 30-second FTC Blocks autonomous sequence used during match tuning.
* `media/` — Build logs, chassis assembly photographs, and competition documentation *(uploading build photos)*.

---

*Note: Original competition workspace files were archived post-season; `src/` documents the exact control architecture and hybrid Java/Blocks logic used during the season.*

---

### Official Media & Journey Documentation
* **Team #33739 Official Instagram:** [@ftc_kvrohtak](https://www.instagram.com/ftc_kvrohtak)
* **School Feature Documentary (7m 15s):** [Watch Team #33739 Build, Arena & National Championship Journey](https://www.instagram.com/reel/DVKoS-Jk4gQ/)
