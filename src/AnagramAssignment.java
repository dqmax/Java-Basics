import java.util.Arrays;
import java.util.Scanner;


public class AnagramAssignment {
    public static void main(String[] args) {
        // check if two words are anagrams, ex 'cat' 'act'

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first word: ");
        String firstWord = scanner.nextLine();

        System.out.println("Enter second word: ");
        String secondWord = scanner.nextLine();

        firstWord = firstWord.toLowerCase().trim();
        secondWord = secondWord.toLowerCase().trim();

        if (firstWord.isEmpty() || secondWord.isEmpty()) {
            System.out.println("You should indicate both words.");
            System.exit(0);
        }

        if (firstWord.length() != secondWord.length()) {
            System.out.println("The words are not the same length.");
            System.exit(0);
        }

        char[] firstArray = firstWord.toCharArray();
        char[] secondArray = secondWord.toCharArray();

        Arrays.sort(firstArray);
        Arrays.sort(secondArray);

        if  (Arrays.equals(firstArray, secondArray)) {
            System.out.println("The words are anagrams.");
        } else {
            System.out.println("The words are not anagrams.");
        }

        scanner.close();
    }
}
