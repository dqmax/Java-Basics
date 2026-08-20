import java.util.InputMismatchException;
import java.util.Scanner;

public class TryCatch {
    static void main() {

        try {
            System.out.println("Enter a number: ");
            Scanner scanner = new Scanner(System.in);
            int number = scanner.nextInt();
        } catch (ArithmeticException e)  {
            System.out.println("You can't divide by zero!");
        } catch (InputMismatchException e) {
            System.out.println("Not a number!");
        } finally {
            System.out.println("Goodbye!");
        }
    }
}
