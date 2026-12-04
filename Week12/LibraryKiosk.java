// Name: Faiaz Ul Islam | ID: 252-35-597 | Section: H2
// SE 217 Object Oriented Programming Lab — The Library Kiosk That Never Crashes

public class LibraryKiosk {
    private String[] titles = {"Java Basics", "Data Structures", "Clean Code"};
    private boolean[] availability = {true, false, true};

    public String borrowBook(int bookNo, int days) throws BookUnavailableException {
        if (days < 1 || days > 14) {
            throw new IllegalArgumentException("Invalid days: " + days + ". Allowed range is 1 to 14.");
        }

        String title = titles[bookNo - 1];

        if (!availability[bookNo - 1]) {
            throw new BookUnavailableException("Sorry, \"" + title + "\" is already borrowed.");
        }

        availability[bookNo - 1] = false;
        return "Borrowed \"" + title + "\" for " + days + " days.";
    }
}
