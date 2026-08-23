# Medicare Hospital Ward Management System

## Project Overview
A comprehensive Java-based hospital patient admission and bed management system for managing inpatient, outpatient, and emergency patients with ward allocation and occupancy tracking.

## Project Structure
```
PROG6112_Hospital_System/
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── Patient.java
│   │       ├── Inpatient.java
│   │       ├── PatientCategory.java
│   │       ├── WardManager.java
│   │       └── Main.java
│   └── test/
│       └── java/
│           └── WardManagerTest.java
├── pom.xml
└── README.md
```

## Classes

### PatientCategory (Enum)
Defines patient categories:
- INPATIENT
- OUTPATIENT
- EMERGENCY

### Patient (Base Class)
Represents a patient with:
- Patient ID, Name (First & Last), Age, Gender
- Medical Condition
- Category
- Methods: getters, setters, displayDetails()

### Inpatient (Extends Patient)
Represents admitted patients with:
- Ward Number
- Bed Number
- Extended displayDetails() to show bed allocation

### WardManager (Management Class)
Manages all hospital operations:
- Patient Registration/Search/Update/Delete
- Bed Allocation/Release
- Ward Layout Display (4x5 beds)
- Occupancy Tracking
- Patient Sorting (by surname or ID)

### Main (UI Class)
Provides menu-driven interface for:
1. Patient Management (Register, Search, Update, Delete)
2. Bed Management (Allocate, Release, View Layout)
3. Reports (Patient List, Occupancy Summary)

## Features

✅ Patient Management
- Register new patients (Inpatient, Outpatient, Emergency)
- Search patients by ID
- Update patient information
- Delete patients and auto-release beds

✅ Bed Management
- 4x5 ward layout (20 total beds)
- Allocate beds to inpatients
- Release beds automatically
- View available and occupied beds
- Display ward layout with status

✅ Reporting
- List all patients (sorted by surname or ID)
- Calculate ward occupancy percentage
- Summary statistics

## Running the Application

### Using Maven
```bash
# Compile
mvn compile

# Run tests
mvn test

# Run application
mvn exec:java -Dexec.mainClass="Main"

# Package JAR
mvn package
java -jar target/ward-management-system-1.0.0.jar
```

### Direct Compilation
```bash
# Compile all Java files
javac src/main/java/*.java

# Run application
java -cp src/main/java Main

# Compile and run tests (requires JUnit 5)
javac -cp src/main/java:src/test/java:junit-jupiter-api-5.9.2.jar:junit-jupiter-engine-5.9.2.jar src/test/java/WardManagerTest.java
```

## Bug Fixes Applied

✅ **Null Pointer Exception in releaseBed()**: Added null check for bedCode parameter
✅ **Resource Management**: Added scanner.close() in Main class
✅ **Test Organization**: Moved test files to proper src/test/java directory
✅ **Project Structure**: Implemented Maven standard directory layout
✅ **Build Configuration**: Added comprehensive pom.xml for dependency management

## Testing

Comprehensive JUnit 5 test suite covering:
- Patient registration and duplicate prevention
- Patient search and update
- Bed allocation and release
- Occupied bed prevention
- Full ward capacity handling
- Patient sorting functionality

Run tests with: `mvn test`

## Requirements
- Java 11 or higher
- Maven 3.6+ (optional, for Maven builds)
- JUnit 5 (included in pom.xml)

## Author
Siyabonga-19

## License
MIT
