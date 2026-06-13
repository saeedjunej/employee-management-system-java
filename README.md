# CareerTrack Employee Management System

CareerTrack is a professional Java desktop management system built with Java Swing.

It is designed as a portfolio project for beginner and junior Java developers who want a complete project to upload to GitHub or run locally.

## Features

- Add employee records
- Edit existing employee records
- Delete employee records
- Search employees by name, email, department, role, or location
- Filter employees by status
- View dashboard summary cards
- Save data automatically to CSV
- Load data automatically when the app starts
- Clean package structure
- No external dependencies

## Technologies

- Java 17 or newer
- Java Swing
- CSV file storage
- Object-oriented programming
- Maven project file for IntelliJ IDEA

## Open in IntelliJ IDEA

1. Unzip the project.
2. Open IntelliJ IDEA.
3. Choose `File > Open`.
4. Select the folder named `professional-employee-management-system`.
5. If IntelliJ asks, choose `Open as Project`.
6. Open `src/main/java/com/careertrack/Main.java`.
7. Click the green run button beside `public static void main`.

## Project Structure

```text
careertrack-employee-management-system/
  README.md
  pom.xml
  run.sh
  run.bat
  src/
    main/java/com/careertrack/
      Main.java
      model/
      repository/
      service/
      ui/
      util/
    test/java/com/careertrack/
      EmployeeServiceTest.java
  data/
```

## How to Run on macOS or Linux

Open the project folder in a terminal and run:

```bash
chmod +x run.sh
./run.sh
```

## How to Run on Windows

Double-click:

```text
run.bat
```

Or run it from Command Prompt:

```bat
run.bat
```

## Manual Compile Command

```bash
javac -d out $(find src/main/java -name "*.java")
java -cp out com.careertrack.Main
```

## Run Test

```bash
javac -d out $(find src/main/java src/test/java -name "*.java")
java -cp out com.careertrack.EmployeeServiceTest
```

## GitHub Repository Name Suggestion

```text
careertrack-employee-management-system-java
```

## Good Next Improvements

- Add login screen
- Add PostgreSQL database
- Add Spring Boot REST API
- Add JUnit tests
- Add PDF export
- Add Docker support
