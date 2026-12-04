# Week 06 - Object Oriented Programming: Inheritance & Dynamic Method Dispatch

## Student Information
- **Name:** Faiaz ul Islam
- **Student ID:** 252-35-597
- **Section:** 45-H2
- **Course:** SE 217 - Object Oriented Programming Lab
- **Semester:** Fall 2026

---

## Scenario
This module demonstrates the OOP principles of **Inheritance**, **Method Overriding**, and **Dynamic Method Dispatch** (runtime polymorphism). A parent class `Employee` defines a `work()` method, while child classes `Manager` and `Developer` override it with their own behavior. Assigning a `Manager` (or `Developer`) instance to an `Employee` reference and calling `work()` proves that Java resolves the overridden method at runtime.

---

## File Overview

| File | Type | Description |
|:---|:---|:---|
| [`Employee.java`](./Employee.java) | Parent Class | Defines base `work()` method printing `"Employee is working"`. |
| [`Manager.java`](./Manager.java) | Child Class | Extends `Employee` and overrides `work()` to print `"Manager is working"`. |
| [`Developer.java`](./Developer.java) | Child Class | Extends `Employee` and overrides `work()` to print `"Developer is writing code"`. |
| [`EmployeeDemo.java`](./EmployeeDemo.java) | Driver Class | Assigns `Manager` and `Developer` objects to `Employee` references and invokes `work()` to demonstrate dynamic dispatch. |

---

## How to Compile & Run

Open terminal in this directory:
```bash
# Compile all Java source files
javac Employee.java Manager.java Developer.java EmployeeDemo.java

# Run demo
java EmployeeDemo
```

---

## Expected Output
```text
Employee is working
Manager is working
Developer is writing code
```

---

## Viva & Code Explanation Points
1. **Inheritance (`extends`):**
   `Manager` and `Developer` inherit from `Employee`, establishing an *is-a* relationship.
2. **Method Overriding (`@Override`):**
   Subclasses redefine `work()` with the same signature to specialize behavior.
3. **Dynamic Method Dispatch:**
   In `Employee emp2 = new Manager(); emp2.work();`, the compile-time type is `Employee`, but the JVM invokes `Manager.work()` at runtime based on the actual object.
