import java.util.Scanner;

public class LuckyTicket {
    public static void main(String[] args) {
        // nr1 + nr2 + nr3 == nr4 + nr5 + nr6 - lucky ticket

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number of ticket (6 numbers): ");
        String ticketNumber = scanner.nextLine();

        if (!ticketNumber.matches("\\d{6}")) {
            System.out.println("This is not a valid ticket number");
            System.exit(0);
        }

//        int firstSum = ticketNumber.charAt(0) + ticketNumber.charAt(1) + ticketNumber.charAt(2);
//        int secondSum = ticketNumber.charAt(3) + ticketNumber.charAt(4) + ticketNumber.charAt(5);

        int firstSum = 0;
        int secondSum = 0;

        for (int i = 0; i < 3; i++) {
            firstSum += ticketNumber.charAt(i);
        }

        for (int i = 3; i < 6; i++) {
            secondSum += ticketNumber.charAt(i);
        }

        System.out.println("First sum: " + firstSum);
        System.out.println("Second sum: " + secondSum);

        if (firstSum == secondSum){
            System.out.println("Lucky ticket!");
        } else {
            System.out.println("Not lucky. Maybe another time :)");
        }

    }
}