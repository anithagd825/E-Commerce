import java.util.Scanner;

public class ECommerce {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] products = {"Mobile", "Laptop", "Headphones"};
        int[] prices = {15000, 50000, 2000};
        int total = 0;

        System.out.println("Welcome to E-Commerce Store");
        System.out.println("----------------------------");

        while (true) {
            System.out.println("\nProducts Available:");
            for (int i = 0; i < products.length; i++) {
                System.out.println((i + 1) + ". " + products[i] + " - Rs." + prices[i]);
            }
            System.out.println("4. Checkout");

            System.out.print("Choose a product: ");
            int choice = sc.nextInt();

            if (choice == 4) {
                break;
            }

            if (choice >= 1 && choice <= 3) {
                total += prices[choice - 1];
                System.out.println(products[choice - 1] + " added to cart.");
            } else {
                System.out.println("Invalid choice!");
            }
        }

        System.out.println("\nTotal Amount: Rs." + total);
        System.out.println("Thank you for shopping!");

        sc.close();
    }
}
