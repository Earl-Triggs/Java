import java.util.Scanner;

// Base class for Lugaw items (Encapsulation + Polymorphism)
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

// Subclasses showing Inheritance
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

// Money breakdown computation class
class MoneyBreakdown {
    private int change;

    public MoneyBreakdown(int change) {
        this.change = change;
    }

    public void displayBreakdown() {
        int[] denominations = {1000, 500, 200, 100, 50, 20, 10, 5, 1};
        String[] names = {
            "1000 peso bill", "500 peso bill", "200 peso bill",
            "100 peso bill", "50 peso bill", "20 peso bill/coin",
            "10 peso coin", "5 peso coin", "1 peso coin"
        };

        System.out.println("\nMoney Breakdown:");
        for (int i = 0; i < denominations.length; i++) {
            int count = change / denominations[i];
            change %= denominations[i];
            System.out.println(names[i] + ": " + count);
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

        // Get user order
        System.out.print("\nEnter order (A, B, or C): ");
        char order = sc.next().toUpperCase().charAt(0);

        Lugaw selected = null;
        switch (order) {
            case 'A':
                selected = new LugawPlain();
                break;
            case 'B':
                selected = new LugawWithRedEgg();
                break;
            case 'C':
                selected = new LugawWithChicken();
                break;
            default:
                System.out.println("Invalid order!");
                sc.close();
                return;
        }

        // Get payment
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
