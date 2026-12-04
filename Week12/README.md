# Week 12 - Exception Handling: The Library Kiosk That Never Crashes

## Student Information
- **Name:** Faiaz ul Islam
- **Student ID:** 252-35-597
- **Section:** 45-H2
- **Course:** SE 217 - Object Oriented Programming Lab
- **Semester:** Fall 2026

## Files
- [`BookUnavailableException.java`](./BookUnavailableException.java) — Checked custom exception extending `Exception`.
- [`LibraryKiosk.java`](./LibraryKiosk.java) — `borrowBook()` validating days, indexing books, and throwing appropriate exceptions.
- [`KioskApp.java`](./KioskApp.java) — Driver handling `NumberFormatException`, `ArrayIndexOutOfBoundsException`, `BookUnavailableException`, and `IllegalArgumentException` with a `finally` counter.

## Compile & Run
```bash
javac BookUnavailableException.java LibraryKiosk.java KioskApp.java
java KioskApp
```
