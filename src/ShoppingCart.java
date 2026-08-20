import java.util.Scanner;

public class ShoppingCart {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double a = 12.49;
        double b = 15.49;
        double c = 11.49;

        System.out.println("Welcome to our pizza store!");

        System.out.println("What pizza would you like to buy? (a - Capriocioasa, b - Rancho, c - BBQ): ");
        String choice = scanner.next();

        System.out.println("How many pizza would you like to buy?: ");
        int num = scanner.nextInt();

        switch (choice) {
            case "a" -> System.out.println("Your total is: " + a * num);
            case "b" -> System.out.println("Your total is: " + b * num);
            case "c" -> System.out.println("Your total is: " + c * num);
            default -> System.out.println("Invalid choice. Try again.");
        }

        scanner.close();
    }
}