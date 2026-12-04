// Name: Faiaz Ul Islam | ID: 252-35-597 | Section: H2
// SE 217 Object Oriented Programming Lab — Campus Library Fine Slip

abstract class LibraryItem {
    protected String itemId;
    protected String title;
    protected int daysLate;

    public LibraryItem(String itemId, String title, int daysLate) {
        this.itemId = itemId;
        this.title = title;
        this.daysLate = daysLate;
    }

    public abstract double calculateFine();

    public abstract String itemType();

    public void printFineSlip() {
        System.out.println(
            itemId + " | " + title + " | " + itemType() + " | "
            + daysLate + " days late | Fine: " + calculateFine() + " tk"
        );
    }
}

class Book extends LibraryItem {
    public Book(String itemId, String title, int daysLate) {
        super(itemId, title, daysLate);
    }

    @Override
    public double calculateFine() {
        return daysLate > 0 ? daysLate * 5.0 : 0.0;
    }

    @Override
    public String itemType() {
        return "Book";
    }
}

class Magazine extends LibraryItem {
    public Magazine(String itemId, String title, int daysLate) {
        super(itemId, title, daysLate);
    }

    @Override
    public double calculateFine() {
        double fine = daysLate > 0 ? daysLate * 2.0 : 0.0;
        if (fine > 30.0) {
            fine = 30.0;
        }
        return fine;
    }

    @Override
    public String itemType() {
        return "Magazine";
    }
}

class ThesisCopy extends LibraryItem {
    public ThesisCopy(String itemId, String title, int daysLate) {
        super(itemId, title, daysLate);
    }

    @Override
    public double calculateFine() {
        return daysLate > 0 ? 100.0 : 0.0;
    }

    @Override
    public String itemType() {
        return "Thesis";
    }
}

public class Main {
    public static void main(String[] args) {
        // Compiler error when uncommented:
        // Main.java:83: error: LibraryItem is abstract; cannot be instantiated
        // LibraryItem x = new LibraryItem("X-1", "Test", 1);

        LibraryItem[] items = {
            new Book("B-201", "Java: The Complete Reference", 4),
            new Magazine("M-305", "Tech Monthly", 20),
            new ThesisCopy("T-110", "Smart Campus Energy Study", 2)
        };

        double totalFine = 0.0;
        for (LibraryItem item : items) {
            item.printFineSlip();
            totalFine += item.calculateFine();
        }

        System.out.println("Total fine: " + totalFine + " tk");
    }
}
