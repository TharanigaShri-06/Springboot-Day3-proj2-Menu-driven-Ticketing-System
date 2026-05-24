📌 Ticketing System (Console-Based Java Project)
📖 Overview

This is a console-based Ticketing System developed using Core Java + Maven.
It follows a modular package structure with proper separation of concerns like models, services, and exceptions.

The project demonstrates:

Object-Oriented Programming (OOP)
Custom Exception Handling
Service-based architecture
Menu-driven console application
🏗️ Project Structure
day3proj2
│
├── src
│   ├── main/java/com/day3proj2
│   │   ├── App.java
│   │   │
│   │   ├── models
│   │   │   ├── Ticket.java
│   │   │   └── User.java
│   │   │
│   │   ├── services
│   │   │   ├── TicketService.java
│   │   │   └── LoggerService.java
│   │   │
│   │   └── exceptions
│   │       ├── InvalidTitleException.java
│   │       └── InvalidUserException.java
│   │
│   └── test/java/com/day3proj2
│       └── AppTest.java
│
├── pom.xml
└── target
🚀 Features
Create and manage tickets
User validation system
Custom exception handling
Logging service for events
Modular code structure
Test support using JUnit structure
🛠️ Technologies Used
Java (JDK 8+)
Maven
OOP Concepts
Exception Handling
JUnit (test folder included)
▶️ How to Run the Project
1️⃣ Clean and compile
mvn clean compile
2️⃣ Run application
mvn exec:java
⚙️ Maven Configuration

Make sure your pom.xml contains:

<plugin>
    <groupId>org.codehaus.mojo</groupId>
    <artifactId>exec-maven-plugin</artifactId>
    <version>3.6.3</version>
    <configuration>
        <mainClass>com.day3proj2.App</mainClass>
    </configuration>
</plugin>