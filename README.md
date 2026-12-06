# Customer Support Ticket System

## Project Overview

The Customer Support Ticket System is a Java-based application designed to manage customer complaints and support requests efficiently using fundamental data structures.

The system provides both a console-based interface and a graphical user interface (GUI) developed using Java Swing.

## Features

- Create tickets with unique IDs.
- Display all customer tickets.
- Search for tickets by ID.
- Delete tickets.
- Update ticket status.
- Manage tickets according to priority.
- Process pending tickets.
- View resolved ticket history.
- Undo the last ticket resolution.
- Measure data structure performance.

## Data Structures

| Data Structure | Purpose |
|---|---|
| Linked List | Stores and manages customer tickets. |
| Circular Queue | Manages normal pending tickets using FIFO. |
| Priority Queue | Processes tickets according to urgency. |
| Stack | Stores resolved tickets and supports undo operations using LIFO. |

## Technologies Used

- Java
- Java Swing
- Visual Studio Code
- GitHub Codespaces
- Git and GitHub

## Project Structure

- `src/Main.java` — Console application and data structure implementations.
- `src/CustomerSupportGUI.java` — Graphical user interface.
- `src/PerformanceTest.java` — Data structure performance benchmarking.

## How to Run

Compile the Java source files:

`javac src/*.java`

Run the console application:

`java -cp src Main`

Run the graphical interface on a desktop environment:

`java -cp src CustomerSupportGUI`

Run the performance benchmark:

`java -cp src PerformanceTest`

## Ticket Priority Levels

- 1 — High priority
- 2 — Medium priority
- 3 — Low priority

## Performance Analysis

The project includes performance benchmarking to evaluate the execution time of different data structure operations.

## Limitations

- Tickets are stored in memory.
- Data is not retained after the application closes.
- The graphical interface requires a graphical desktop environment.
- Automated unit tests are not currently included.

## Conclusion

This project demonstrates the practical application of fundamental data structures in a real-world customer support scenario, including ticket management, priority scheduling, searching and undo operations.