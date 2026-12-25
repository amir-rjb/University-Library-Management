# University Library Management System

A console-based university library management system written in Java with object-oriented programming.

## Run the application

**Requirements:** JDK 8 or newer.

Open a terminal in the `src` directory and run:

```bash
javac *.java
java Main
```

## Source code

All Java source files are available individually in the `src/` directory. You do not need to download or extract a ZIP archive.

- `Main.java` — console menu and application entry point
- `Library.java` — book, member, loan, and report management
- `Book.java` — book information and copy availability
- `Person.java` — abstract member base class
- `Student.java` / `Teacher.java` — member types using inheritance
- `Loan.java` — borrowing and return records
- `Borrowable.java` — borrowing interface
- `LibraryConfig.java` — fixed application settings

## Features

- Add, edit, delete, search, and list books
- Register and manage students and teachers
- Borrow and return books with stock checks
- Student borrowing limit: 3 books; teacher limit: 5 books
- Reports for inventory, members, and borrowing history
- Uses `ArrayList`; no database or file persistence

All data is held in memory and is cleared when the application exits.
