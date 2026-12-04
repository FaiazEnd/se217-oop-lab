// Name: Faiaz Ul Islam | ID: 252-35-597 | Section: H2
// SE 217 Object Oriented Programming Lab — The Library Kiosk That Never Crashes

import java.util.Scanner;

public class KioskApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryKiosk kiosk = new LibraryKiosk();

        int n = Integer.parseInt(sc.next());
        int processed = 0;
        int successful = 0;

        for (int i = 1; i <= n; i++) {
            String bookToken = sc.next();
            String daysToken = sc.next();
            int bookNo = 0;

            try {
                bookNo = Integer.parseInt(bookToken);
                int days = Integer.parseInt(daysToken);
                String result = kiosk.borrowBook(bookNo, days);
                System.out.println("Request " + i + ": " + result);
                successful++;
            } catch (NumberFormatException e) {
                System.out.println("Request " + i + ": Book number and days must be whole numbers.");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Request " + i + ": No book with number " + bookNo + ".");
            } catch (BookUnavailableException e) {
                System.out.println("Request " + i + ": " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Request " + i + ": " + e.getMessage());
            } finally {
                processed++;
            }
        }

        System.out.println("Requests processed: " + processed + ", successful: " + successful);
        sc.close();
    }
}
