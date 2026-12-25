# University Library Management System

A Java console application for managing university library books, members, loans, returns, and reports.

## Project files

The complete source code and Persian run guide are included in `LibraryManagementSystem.zip`. Extract the archive to access the individual Java files:

- `Person.java` (abstract base class)
- `Student.java` and `Teacher.java`
- `Book.java`
- `Borrowable.java`
- `Loan.java`
- `Library.java`
- `LibraryConfig.java`
- `Main.java`
- `README_FA.txt`

## Run

Requires JDK 8 or later. From the extracted project directory:

```bash
javac *.java
java Main
```

The application uses `ArrayList` collections and keeps data in memory only. Data is cleared when the program exits, as required by the assignment.
