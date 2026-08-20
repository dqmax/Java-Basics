import java.util.Random;

public class TernaryOperator {
    public static void main(String[] args) {
        Random random = new Random();
        int score = random.nextInt(100);

        String passOrFail = (60 > score) ? "ok" : "no";
        System.out.println(score);
        System.out.println(passOrFail);
    }
}
