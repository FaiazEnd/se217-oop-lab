// Name: Faiaz Ul Islam | ID: 252-35-597 | Section: H2
// SE 217 Object Oriented Programming Lab — Canteen Discount Checkout

interface Discount {
    double apply(double bill);
    String label();
}

class StudentDiscount implements Discount {
    @Override
    public double apply(double bill) {
        return bill * 0.10;
    }

    @Override
    public String label() {
        return "Student (10%)";
    }
}

class FacultyDiscount implements Discount {
    @Override
    public double apply(double bill) {
        return bill * 0.15;
    }

    @Override
    public String label() {
        return "Faculty (15%)";
    }
}

class FestivalOffer implements Discount {
    @Override
    public double apply(double bill) {
        return bill >= 300.0 ? 50.0 : 0.0;
    }

    @Override
    public String label() {
        return "Festival (50 tk off on 300+)";
    }
}

public class CanteenBill {
    public static void checkout(double bill, Discount d) {
        double discount = d.apply(bill);
        double pay = bill - discount;
        System.out.println(
            "Bill: " + bill + " tk | " + d.label()
            + " | Discount: " + discount + " tk | Pay: " + pay + " tk"
        );
    }

    public static void main(String[] args) {
        Discount[] discounts = {
            new StudentDiscount(),
            new FacultyDiscount(),
            new FestivalOffer()
        };

        for (Discount d : discounts) {
            checkout(320, d);
        }

        checkout(200, new FestivalOffer());
    }
}
