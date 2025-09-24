# Campus Course & Records Manager (CCRM)

## Project Overview
The Campus Course & Records Manager (CCRM) is a Java CLI application for managing students, courses, enrollments, and grades.  
It demonstrates core Java concepts including OOP, Collections, Enums, File I/O (NIO.2), Exception Handling, and the Singleton pattern.  

## Evolution of Java

- 1995 (Java 1.0): Applets, AWT
- Java 2 (J2SE): Swing, Collections Framework
- Java 5: Generics, Annotations, for-each loop
- Java 8: Lambda expressions, Streams API
- Java 11: LTS release, HTTP Client API
- Java 17/21: Latest LTS versions, pattern matching, sealed classes

### Features
- Add / List Students
- Add / List Courses
- Enroll Students into Courses
- Record Grades
- Print Student Transcripts (with GPA calculation)
- Export Data (creates `exports/export.txt` and timestamped backups)
- Runs in CLI (no GUI required)


## How to Run
java App


### Requirements
- JDK Version: Java SE 17 (or higher)  
- Editor/IDE: Any (tested in VS Code & Eclipse IDE)  

### Compile
javac *.java


### Java Editions: ME vs SE vs EE

- Java SE (Standard Edition):
- Core Java API for desktop and standalone apps. (Used in this project)

- Adds web/enterprise features (Servlets, JSP, EJB, JPA, etc.).

- Java ME (Micro Edition):
- Lightweight Java for mobile/embedded devices.

### JDK, JRE, JVM Explained

 #JVM (Java Virtual Machine): Executes Java bytecode.
#JRE (Java Runtime Environment): JVM + core libraries (to run programs).
#JDK (Java Development Kit): JRE + compiler/tools (to build programs).

#### Windows Installation & Eclipse Setup

JDK Installation (Windows)
1) Download JDK installer (Java SE 17 or higher).
2) Install and set environment variable JAVA_HOME.
3) Add bin folder to PATH.
4) Verify: java -version

Eclipse Setup
1)Install Eclipse IDE for Java Developers.
2)Create new Java Project → name it CCRMProject.
3)Import .java files into src.
4) Right-click App.java → Run As → Java Application.
 (Screenshot: screenshots/eclipse-setup.png)


#### Mapping 

Classes & Objects	- Student.java, Course.java
Collections Framework	- AppConfig.java (HashMap, List)
Enums	- Grade.java, Semester.java
Singleton Pattern	- AppConfig.java (getInstance)
File I/O (NIO.2)	 - Services.exportData()
Exception Handling	- try-catch in exportData() and recordGrade()
Method Overriding	- toString() in Student, Course, Enrollment
Recursion (optional)	- Services.getFolderSize()