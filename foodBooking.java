
import java.util.*;

class FoodItem {
    int id;
    String name;
    double price;

    FoodItem(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

class foodBooking {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // -----------------------
        // FOOD MENU
        // -------------------------
        ArrayList<FoodItem> menu = new ArrayList<>();
        menu.add(new FoodItem(1, "Chicken Biryani", 180));
        menu.add(new FoodItem(2, "Veg Fried Rice", 120));
        menu.add(new FoodItem(3, "Paneer Butter Masala", 150));
        menu.add(new FoodItem(4, "Dosa", 60));
        menu.add(new FoodItem(5, "Tea", 15));

        System.out.println("=====================================");
        System.out.println("      HOTEL ONLINE FOOD BOOKING      ");
        System.out.println("=====================================");

        ArrayList<FoodItem> cart = new ArrayList<>();
        char choice;

        // -----------------------
        // ORDER LOOP
        // -------------------------
        do {
            System.out.println("\n----- MENU -----");
            for (FoodItem f : menu) {
                System.out.println(f.id + ") " + f.name + " - ₹" + f.price);
            }

            System.out.print("\nEnter food ID to add in cart: ");
            int id = sc.nextInt();

            boolean found = false;
            for (FoodItem f : menu) {
                if (f.id == id) {
                    cart.add(f);
                    System.out.println(f.name + " added to cart!");
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Invalid Item ID!");
            }

            System.out.print("Add more items? (y/n): ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        // -----------------------
        // BILL CALCULATION
        // -------------------------
        System.out.println("\n============== BILL RECEIPT ==============");
        double subtotal = 0;

        for (FoodItem item : cart) {
            System.out.println(item.name + " - ₹" + item.price);
            subtotal += item.price;
        }

        double gst = subtotal * 0.05;          // 5% GST
        double serviceCharge = subtotal * 0.1; // 10% service charge
        double total = subtotal + gst + serviceCharge;

        System.out.println("------------------------------------------");
        System.out.println("Subtotal       : ₹" + subtotal);
        System.out.println("GST (5%)       : ₹" + gst);
        System.out.println("Service Charge : ₹" + serviceCharge);
        System.out.println("Total Amount   : ₹" + total);
        System.out.println("------------------------------------------");
        System.out.println("Thank you for ordering!");

        sc.close();
    }
}

