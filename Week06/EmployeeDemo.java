/**
 * SE 217: Object Oriented Programming Lab
 * Week 06 - Dynamic Method Dispatch Demonstration: EmployeeDemo
 *
 * Student Name: Faiaz ul Islam
 * Student ID:   252-35-597
 * Section:      45-H2
 */
public class EmployeeDemo {
    public static void main(String[] args) {
        // Base Employee object via Employee reference
        Employee emp1 = new Employee();
        emp1.work();

        // Dynamic dispatch: Employee reference holding a Manager object
        Employee emp2 = new Manager();
        emp2.work();

        // Dynamic dispatch: Employee reference holding a Developer object
        Employee emp3 = new Developer();
        emp3.work();
    }
}
