## Overview
This project is a Java-based terminal application that simulates a satellite command system, developed as a solution for the mini-project exercise. The system allows a user to interactively send commands to a satellite to change its state, such as its orientation and solar panel status, and to collect data.

The primary goal of this exercise is to demonstrate a strong understanding of object-oriented programming (OOP), SOLID principles, and key software design patterns. The application is built to be robust, maintainable, and extensible, adhering to the "Gold Standards" of software development, including logging, exception handling, and clean architectural design.

## Key Features
-  **Interactive CLI**: A continuous command-line interface that accepts user input in real-time.
-  **State Management**: The satellite correctly maintains its state (orientation, solar panels, data collected) across multiple commands.
-  **Command-Based Operations**: Users can control the satellite using simple, text-based commands like `rotate`, `activatePanels`, etc.
-  **Robust Loop Management**: The application's main loop is managed within a dedicated `CommandProcessor` class, cleanly avoiding the use of primitive boolean flags (like `while(true)`) in the main method, as per the exercise requirements.
-  **Logging**: Every significant action is logged to the console for clear traceability using Log4j 2.

## Architectural Design
The architecture of this system is centered around the Command Design Pattern. This behavioral pattern was chosen to decouple the requester of an action (the user entering text) from the object that performs the action (the Satellite instance).

### Core Components:
- **Satellite (Receiver)**: This class holds the state and the core business logic.
- **Command (Interface)**: A functional interface that declares an `execute()` method.
- **Concrete Commands (RotateCommand, etc.)**: These classes encapsulate a specific request.
- **SatelliteControlSystem (Invoker)**: This class holds and executes commands.
- **CommandProcessor**: This class is responsible for the application's main loop and user input parsing.

This structure makes the system highly extensible. Adding a new command is as simple as creating a new class that implements the Command interface, without modifying any existing classes.

## Project Structure
<details>
<summary>Click to view the project file structure</summary>

The project follows the standard Maven directory layout, ensuring clarity and adherence to convention.

```
satellite-command-system/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── satellite/
│   │   │           ├── command/
│   │   │           │   ├── ActivatePanelsCommand.java
│   │   │           │   ├── CollectDataCommand.java
│   │   │           │   ├── Command.java
│   │   │           │   ├── DeactivatePanelsCommand.java
│   │   │           │   └── RotateCommand.java
│   │   │           ├── CommandProcessor.java
│   │   │           ├── Main.java
│   │   │           ├── Satellite.java
│   │   │           └── SatelliteControlSystem.java
│   │   └── resources/
│   │       └── log4j2.xml
│   └── test/
│       └── java/
│           └── com/
│               └── satellite/
│                   └── SatelliteTest.java
├── pom.xml
└── README.md
```
</details>

## Prerequisites
| Technology | Version       |
|------------|---------------|
| JDK        | 21 (LTS)      |
| Maven      | 3.6 or newer  |

## How to Run
1. Clone the Repository:
   ```bash
   git clone https://github.com/Harsh-Dhandhukiya/satellite-command-system.git
   cd satellite-command-system
   ```

2. Compile and Run with Maven:
   Execute the following command from the project's root directory:
   ```bash
   mvn compile exec:java
   ```

## Usage Example
Once the application is running, you can interact with it via the command line.

```
--- Satellite Command System Initialized ---
Current State: Orientation: North, Solar Panels: Inactive, Data Collected: 0
Enter commands (e.g., 'rotate South', 'activatePanels', 'collectData', 'status', 'exit'):
> rotate East
New State: Orientation: East, Solar Panels: Inactive, Data Collected: 0
> activatePanels
New State: Orientation: East, Solar Panels: Active, Data Collected: 0
> collectData
New State: Orientation: East, Solar Panels: Active, Data Collected: 10
> status
Current State: Orientation: East, Solar Panels: Active, Data Collected: 10
> exit
Shutting down Satellite Command System.
```
```
