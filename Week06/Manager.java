/**
 * SE 217: Object Oriented Programming Lab
 * Week 06 - Method Overriding: Manager Subclass
 *
 * Student Name: Faiaz ul Islam
 * Student ID:   252-35-597
 * Section:      45-H2
 */
public class Manager extends Employee {
    /**
     * Overrides base work() with Manager-specific behavior.
     */
    @Override
    public void work() {
        System.out.println("Manager is working");
    }
}
