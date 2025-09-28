Satellite Command System
Overview
This project is a Java-based terminal application that simulates a satellite command system, developed as a solution for the mini-project exercise. The system allows a user to interactively send commands to a satellite to change its state, such as its orientation and solar panel status, and to collect data.

The primary goal of this exercise is to demonstrate a strong understanding of object-oriented programming (OOP), SOLID principles, and key software design patterns. The application is built to be robust, maintainable, and extensible, adhering to the "Gold Standards" of software development, including logging, exception handling, and clean architectural design.

Key Features
Interactive CLI: A continuous command-line interface that accepts user input in real-time.

State Management: The satellite correctly maintains its state (orientation, solar panels, data collected) across multiple commands.

Command-Based Operations: Users can control the satellite using simple, text-based commands.

rotate <direction>

activatePanels

deactivatePanels

collectData

status

Robust Loop Management: The application's main loop is managed within a dedicated CommandProcessor class, cleanly avoiding the use of primitive boolean flags (like while(true)) in the main method, as per the exercise requirements.

Logging: Every significant action, from command execution to state changes, is logged to the console for clear traceability.

Architectural Design
The architecture of this system is centered around the Command Design Pattern. This behavioral pattern was chosen to decouple the requester of an action (the user entering text) from the object that performs the action (the Satellite instance).

Core Components:
Satellite (Receiver): This class holds the state and the core business logic. It knows how to perform operations like rotating or collecting data.

Command (Interface): A functional interface that declares an execute() method.

Concrete Commands (RotateCommand, ActivatePanelsCommand, etc.): These classes encapsulate a specific request. Each command holds a reference to the Satellite receiver and implements the execute() method to call the appropriate method on the receiver.

SatelliteControlSystem (Invoker): This class holds and executes commands. In this implementation, it processes commands immediately to provide real-time feedback.

CommandProcessor: This class is responsible for the application's main loop. It reads user input, maps the input string to a concrete Command object, and uses the Invoker to execute it. This design cleanly separates the application's runtime management from its core logic.

This structure makes the system highly extensible. Adding a new command (e.g., transmitData) is as simple as creating a new class that implements the Command interface, without modifying any existing classes.

Project Structure
The project follows the standard Maven directory layout, ensuring clarity and adherence to convention.

satellite-command-system/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── satellite/
│   │   │           ├── command/              # Command pattern classes
│   │   │           │   ├── ActivatePanelsCommand.java
│   │   │           │   ├── CollectDataCommand.java
│   │   │           │   ├── Command.java
│   │   │           │   ├── DeactivatePanelsCommand.java
│   │   │           │   └── RotateCommand.java
│   │   │           ├── CommandProcessor.java # Manages the interactive session
│   │   │           ├── Main.java             # Application entry point
│   │   │           ├── Satellite.java        # The Receiver class
│   │   │           └── SatelliteControlSystem.java # The Invoker class
│   │   └── resources/
│   │       └── log4j2.xml                    # Logging configuration
│   └── test/
│       └── java/
│           └── com/
│               └── satellite/
│                   └── SatelliteTest.java    # Unit tests
├── pom.xml                                   # Maven build configuration
└── README.md                                 # Project documentation

Prerequisites
To build and run this project, you will need:

Java Development Kit (JDK) 21 or newer. (The project is configured for the Java 21 LTS release).

Apache Maven (version 3.6 or newer).

How to Run
Clone the Repository:

git clone <your-repository-url>
cd satellite-command-system

Navigate to the Project Root:
Ensure you are in the root directory of the project (the same directory that contains the pom.xml file).

Compile and Run with Maven:
Execute the following command in your terminal:

mvn compile exec:java

Maven will handle compiling all source files, resolving dependencies, and running the application.

Usage Example
Once the application is running, you can interact with it via the command line.

--- Satellite Command System Initialized ---
Current State: Orientation: North, Solar Panels: Inactive, Data Collected: 0
Enter commands (e.g., 'rotate South', 'activatePanels', 'collectData', 'status', 'exit'):
> rotate East
New State: Orientation: East, Solar Panels: Inactive, Data Collected: 0
> activatePanels
New State: Orientation: East, Solar Panels: Active, Data Collected: 0
> collectData
New State: Orientation: East, Solar Panels: Active, Data Collected: 10
> collectData
New State: Orientation: East, Solar Panels: Active, Data Collected: 20
> status
Current State: Orientation: East, Solar Panels: Active, Data Collected: 20
> exit
Shutting down Satellite Command System.
