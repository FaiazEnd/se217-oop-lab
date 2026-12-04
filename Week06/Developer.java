/**
 * SE 217: Object Oriented Programming Lab
 * Week 06 - Method Overriding: Developer Subclass
 *
 * Student Name: Faiaz ul Islam
 * Student ID:   252-35-597
 * Section:      45-H2
 */
public class Developer extends Employee {
    /**
     * Overrides base work() with Developer-specific behavior.
     */
    @Override
    public void work() {
        System.out.println("Developer is writing code");
    }
}
