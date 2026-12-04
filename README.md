# SE 217: Object Oriented Programming Lab

## Student Information
- **Name:** Faiaz ul Islam
- **Student ID:** 252-35-597
- **Section:** 45-H2
- **Course:** SE 217 - Object Oriented Programming Lab
- **Semester:** Fall 2026

---

## Repository Description
This repository contains lab performance tasks, practice solutions, and assignments for the **SE 217: Object Oriented Programming Lab** course at Daffodil International University.

---

## Repository Structure
```text
se217-oop-lab/
|-- README.md
|-- .gitignore
|-- Week01_597/
|   |-- FoodItem.java
|   \-- FoodItemDemo.java
|-- week02/
|   |-- Week02_252-35-597.pdf
|   \-- src/
|       |-- Java01.java ... Java19.java
|-- week3/
|   |-- BusTrip.java
|   \-- BusCounter.java
|-- week4/
|   \-- week4_597.java
|-- Week05/
|   |-- Student.java
|   \-- StudentDemo.java
|-- Week06/
|   |-- Employee.java
|   |-- Manager.java
|   |-- Developer.java
|   \-- EmployeeDemo.java
|-- Week07/
|   |-- 252-35-597_UML.drawio
|   \-- 252-35-597_UML.pdf
|-- Week08/
|   \-- Main.java
|-- Week09/
|   \-- CanteenBill.java
|-- Week10/
|   |-- LabRecord.java
|   |-- MarkSheet.java
|   |-- before.txt
|   \-- after.txt
|-- Week11/
|   |-- Order.java
|   |-- CanteenLog.java
|   \-- CanteenApp.java
\-- Week12/
    |-- BookUnavailableException.java
    |-- LibraryKiosk.java
    \-- KioskApp.java
```

---

## Lab Modules & Weekly Overview

### Week 01 - Performance Task: Canteen Stock Report
- **Directory:** [`Week01_597/`](./Week01_597/)
- **Topics:** Class modeling, instance variables, methods, object instantiation, stock valuation calculation.
- **Files:**
  - [`FoodItem.java`](./Week01_597/FoodItem.java): Models food items with `name`, `price`, and `quantity`, with methods `stockValue()`, `printLine()`, and optional `sell(amount)`.
  - [`FoodItemDemo.java`](./Week01_597/FoodItemDemo.java): Driver class instantiating three items (Khichuri, Tea, Samosa), printing individual line summaries, total stock value, and handling sale transactions.

### Week 02 - Syntax & Core Fundamentals
- **Directory:** [`week02/src/`](./week02/src/)
- **Topics:** Java basic syntax, control structures, loops, arrays, String methods, Scanner input, methods, and CLI applications.
- **Submission PDF:** [`Week02_252-35-597.pdf`](./Week02_252-35-597.pdf)
- **Reference Tutorial:** [Java Basic Syntax Bangla Playlist](https://www.youtube.com/playlist?list=PLdl6zXgLsy3xCae1uL6rJ8Ay9sIiyBy5I)
- **Program Index (19 programs):**
  - Output & Variables: `Java01.java` to `Java04.java`
  - Conditionals & Control Flow: `Java05.java` to `Java07.java`
  - Operators & Loops: `Java08.java` to `Java12.java`
  - Arrays & Strings: `Java13.java` to `Java16.java`
  - Scanner Input & Methods: `Java17.java` to `Java18.java`
  - Calculator Application: `Java19.java`

### Week 03 - Performance Task: Campus Bus Booking
- **Directory:** [`week3/`](./week3/)
- **Topics:** Encapsulation, static members/methods, constructor overloading and chaining (`this(...)`), reference assignment, formatted output (`printf`).
- **Files:**
  - [`BusTrip.java`](./week3/BusTrip.java): Models university bus routes with auto-generated trip codes (`BT-201`, etc.), seat booking logic, and revenue calculation.
  - [`BusCounter.java`](./week3/BusCounter.java): Demonstrates batch bookings, reference aliasing (`busy = trips[3]`), trip search (`findByRoute`), and tracking highest vacancy.

### Week 04 - Performance Task: Result Manager
- **Directory:** [`week4/`](./week4/)
- **Topics:** Object arrays, interactive `Scanner` input, input stream buffer clearing, min/max algorithms, and average calculation.
- **Files:**
  - [`week4_597.java`](./week4/week4_597.java): Implements `Student` class and interactive CLI managing results for 5 students, determining top performer, class average, lowest scorer, and count of above-average students.

### Week 05 - Encapsulation & Data Validation
- **Directory:** [`Week05/`](./Week05/)
- **Topics:** OOP encapsulation, private fields, public getters and setters, domain validation constraints.
- **Files:**
  - [`Student.java`](./Week05/Student.java): Encapsulated student model enforcing marks validation range `[0, 100]`.
  - [`StudentDemo.java`](./Week05/StudentDemo.java): Driver testing valid and invalid mark updates.

### Week 06 - Inheritance & Dynamic Method Dispatch
- **Directory:** [`Week06/`](./Week06/)
- **Topics:** Inheritance (`extends`), method overriding (`@Override`), runtime polymorphism / dynamic method dispatch.
- **Files:**
  - [`Employee.java`](./Week06/Employee.java): Parent class with base `work()` method.
  - [`Manager.java`](./Week06/Manager.java): Child class overriding `work()` (`"Manager is working"`).
  - [`Developer.java`](./Week06/Developer.java): Child class overriding `work()` (`"Developer is writing code"`).
  - [`EmployeeDemo.java`](./Week06/EmployeeDemo.java): Driver demonstrating dynamic dispatch via `Employee` references.

### Week 07 - UML Design: DIU Event Hub
- **Directory:** [`Week07/`](./Week07/)
- **Topics:** Class diagram (visibility, abstract, interface, static, association, aggregation, composition, dependency, generalization, realization) & Use Case diagram (`«include»`, `«extend»`, generalization).
- **Files:** [`252-35-597_UML.drawio`](./Week07/252-35-597_UML.drawio), [`252-35-597_UML.pdf`](./Week07/252-35-597_UML.pdf).

### Week 08 - Abstract Classes: Campus Library Fine Slip
- **Directory:** [`Week08/`](./Week08/)
- **Topics:** Abstract classes, abstract vs concrete methods, polymorphism via `LibraryItem[]`.
- **Files:** [`Main.java`](./Week08/Main.java).

### Week 09 - Interfaces: Canteen Discount Checkout
- **Directory:** [`Week09/`](./Week09/)
- **Topics:** Interfaces, multiple implementations (`StudentDiscount`, `FacultyDiscount`, `FestivalOffer`), interface parameter polymorphism.
- **Files:** [`CanteenBill.java`](./Week09/CanteenBill.java).

### Week 10 - Code Refactoring: Fix the Lab Mark Sheet
- **Directory:** [`Week10/`](./Week10/)
- **Topics:** Replacing parallel arrays with `LabRecord`, single-source total, early-return grading, constants, modular methods, regression verification.
- **Files:** [`LabRecord.java`](./Week10/LabRecord.java), [`MarkSheet.java`](./Week10/MarkSheet.java), [`before.txt`](./Week10/before.txt), [`after.txt`](./Week10/after.txt).

### Week 11 - File Handling: The Canteen Order Log
- **Directory:** [`Week11/`](./Week11/)
- **Topics:** `FileWriter`/`BufferedWriter`, `FileReader`/`BufferedReader`, CSV parsing, `FileNotFoundException` & `IOException` handling.
- **Files:** [`Order.java`](./Week11/Order.java), [`CanteenLog.java`](./Week11/CanteenLog.java), [`CanteenApp.java`](./Week11/CanteenApp.java).

### Week 12 - Exception Handling: The Library Kiosk That Never Crashes
- **Directory:** [`Week12/`](./Week12/)
- **Topics:** Custom checked exception (`BookUnavailableException`), `IllegalArgumentException`, `ArrayIndexOutOfBoundsException`, `NumberFormatException`, ordered `catch` blocks, `finally` block.
- **Files:** [`BookUnavailableException.java`](./Week12/BookUnavailableException.java), [`LibraryKiosk.java`](./Week12/LibraryKiosk.java), [`KioskApp.java`](./Week12/KioskApp.java).

---

## How to Compile & Run

### Week 01 (Canteen Stock Report)
```bash
javac Week01_597/FoodItem.java Week01_597/FoodItemDemo.java
java -cp Week01_597 FoodItemDemo
```

### Week 02 (Syntax Exercises)
```bash
cd week02/src
javac Java01.java
java Java01
```

### Week 03 (Campus Bus Booking)
```bash
javac week3/BusTrip.java week3/BusCounter.java
java -cp week3 BusCounter
```

### Week 04 (Result Manager)
```bash
javac week4/week4_597.java
java -cp week4 week4_597
```

### Week 05 (Encapsulation Demo)
```bash
javac Week05/Student.java Week05/StudentDemo.java
java -cp Week05 StudentDemo
```

### Week 06 (Inheritance & Dynamic Dispatch)
```bash
javac Week06/Employee.java Week06/Manager.java Week06/Developer.java Week06/EmployeeDemo.java
java -cp Week06 EmployeeDemo
```

### Week 08 (Abstract Classes - Library Fine Slip)
```bash
javac Week08/Main.java
java -cp Week08 Main
```

### Week 09 (Interfaces - Canteen Discount Checkout)
```bash
javac Week09/CanteenBill.java
java -cp Week09 CanteenBill
```

### Week 10 (Code Refactoring - Lab Mark Sheet)
```bash
javac Week10/LabRecord.java Week10/MarkSheet.java
java -cp Week10 MarkSheet
```

### Week 11 (File Handling - Canteen Order Log)
```bash
javac Week11/Order.java Week11/CanteenLog.java Week11/CanteenApp.java
java -cp Week11 CanteenApp
```

### Week 12 (Exception Handling - Library Kiosk)
```bash
javac Week12/BookUnavailableException.java Week12/LibraryKiosk.java Week12/KioskApp.java
java -cp Week12 KioskApp
```