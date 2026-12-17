# FTC Robotics Team #33739 — Build & Control Systems Archive

**Role:** Founder, Team Lead, Lead Programmer & On-Field Driver  
**Affiliation:** Kendriya Vidyalaya Sangathan (First-ever FTC team in KVS history)  
**Competition Results:**
* **National Championship:** Rank #16 & **Judges' Choice Award (National Level)**
* **Regional Qualifier:** Rank #8 & **Judges' Choice Award (State/Regional Level)**

---

### Engineering Overview
Built a full-scale FIRST Tech Challenge competition robot from scratch on a constrained rural budget without pre-existing institutional templates. Led mechanical assembly, sensor integration, Java control programming, and live pit-crew diagnostics.

### Key Technical Highlights
* **Custom Drivetrain & Chassis Fabrication:** Engineered a high-torque drivetrain capable of rapid field navigation and intake actuation using locally sourced hardware and standard FTC actuators.
* **Java TeleOp & Autonomous Control:** Programmed driver-controlled TeleOp mapping (arcade/tank kinematics with deadzone filtering) and encoder-based autonomous routines.
* **High-Pressure Pit Engineering:** Executed a critical main drive-chain failure repair and drive-kernel reload within a 90-second match-staging window during qualifiers.

---

### Repository Structure
* `src/DriveKinematicsReference.java` — Clean Java reference implementation of the drivetrain kinematics, joystick deadzone filtering, and proportional encoder-based autonomous positioning used during the season.
* `media/` — Build logs, chassis assembly photographs, and competition documentation.

---

*Note: Original competition match workspace files were archived locally post-season; `src/` contains a clean, documented reference reconstruction of the control architecture.*
