// Name: Faiaz Ul Islam | ID: 252-35-597 | Section: H2
// SE 217 Object Oriented Programming Lab — The Canteen Order Log

public class CanteenApp {
    public static void main(String[] args) {
        Order[] orders = {
            new Order("Khichuri", 2, 60),
            new Order("Singara", 5, 10),
            new Order("Tea", 3, 15),
            new Order("Chicken Roll", 1, 50)
        };

        CanteenLog log = new CanteenLog();
        log.saveOrders(orders, "orders.txt");

        System.out.println();
        log.readOrders("orders.txt");

        System.out.println();
        log.readOrders("missing.txt");
    }
}
