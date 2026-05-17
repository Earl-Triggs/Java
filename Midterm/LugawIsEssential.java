import java.util.Scanner;

// Base class (Encapsulation + Polymorphism)
class Lugaw {
    private String name;
    private int price;

    public Lugaw(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public void displayItem() {
        System.out.println(name + " – " + price + " pesos");
    }
}

// Subclasses (Inheritance)
class LugawPlain extends Lugaw {
    public LugawPlain() {
        super("A. Lugaw Plain", 45);
    }
}

class LugawWithRedEgg extends Lugaw {
    public LugawWithRedEgg() {
        super("B. Lugaw w/ Red Egg", 112);
    }
}

class LugawWithChicken extends Lugaw {
    public LugawWithChicken() {
        super("C. Lugaw w/ 1kg Chicken", 458);
    }
}

// Class for money breakdown
class MoneyBreakdown {
    private int change;

    public MoneyBreakdown(int change) {
        this.change = change;
    }

    public void displayBreakdown() {
        int[] bills = {1000, 500, 200, 100, 50, 20, 10, 5, 1};
        String[] labels = {
            "1000 peso bill", "500 peso bill", "200 peso bill",
            "100 peso bill", "50 peso bill", "20 peso bill/coin",
            "10 peso coin", "5 peso coin", "1 peso coin"
        };

        System.out.println("\nMoney Breakdown:");
        for (int i = 0; i < bills.length; i++) {
            int count = change / bills[i];
            change %= bills[i];
            System.out.println(labels[i] + ": " + count);
        }
    }
}

// Main class
public class LugawIsEssential {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Display menu
        System.out.println("Lugaw is ESSENTIAL Menu:");
        Lugaw[] menu = {new LugawPlain(), new LugawWithRedEgg(), new LugawWithChicken()};
        for (Lugaw item : menu) {
            item.displayItem();
        }

        System.out.print("\nEnter order (A, B, or C): ");
        String input = sc.next().toUpperCase();
        char order = input.charAt(0);

        Lugaw selected = null;

        if (order == 'A') {
            selected = new LugawPlain();
        } else if (order == 'B') {
            selected = new LugawWithRedEgg();
        } else if (order == 'C') {
            selected = new LugawWithChicken();
        } else {
            System.out.println("Invalid order! Exiting program...");
            sc.close();
            return;
        }

        System.out.print("Enter cash: ");
        int cash = sc.nextInt();
        int change = cash - selected.getPrice();

        if (change < 0) {
            System.out.println("Not enough cash!");
        } else {
            System.out.println("Your change is: " + change);
            MoneyBreakdown breakdown = new MoneyBreakdown(change);
            breakdown.displayBreakdown();
        }

        sc.close();
    }
}
