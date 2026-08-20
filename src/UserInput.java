import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print ("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.print("Enter your gpa: ");
        double gpa = scanner.nextDouble();

        System.out.println("Your name: " + name);
        System.out.println("Your age: " + age);
        System.out.println("Your gpa: " + gpa);

        if (gpa > 7.5) {
            System.out.println("You are enrolled in our university!");
        } else {
            System.out.println("You are not enrolled in our university!");
        }

        scanner.close();
    }
}
