// Name: Faiaz Ul Islam | ID: 252-35-597 | Section: H2
// SE 217 Object Oriented Programming Lab — The Canteen Order Log

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CanteenLog {
    public void saveOrders(Order[] orders, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Order order : orders) {
                writer.write(order.toFileLine());
                writer.newLine();
            }
            System.out.println("Saved " + orders.length + " orders to " + fileName);
        } catch (IOException e) {
            System.out.println("Error: Could not save orders to " + fileName + " (" + e.getMessage() + ")");
        }
    }

    public void readOrders(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            System.out.println("----- Daily Canteen Report -----");
            double totalSales = 0.0;
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                String itemName = parts[0];
                int qty = Integer.parseInt(parts[1]);
                double price = Double.parseDouble(parts[2]);

                Order order = new Order(itemName, qty, price);
                double lineTotal = order.getTotal();
                totalSales += lineTotal;

                System.out.printf("%-15s x%-3d = %7.2f Tk%n", order.getItemName(), order.getQuantity(), lineTotal);
            }

            System.out.println("--------------------------------");
            System.out.printf("Total sales: %.2f Tk%n", totalSales);
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found: " + fileName);
        } catch (IOException e) {
            System.out.println("Error: Could not read " + fileName + " (" + e.getMessage() + ")");
        }
    }
}
