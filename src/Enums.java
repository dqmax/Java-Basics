import java.util.Scanner;

public enum Enums {
    MONDAY(1), TUESDAY(2), WEDNESDAY(3);

    private final int dayNumber;

    Enums(int dayNumber) {
        this.dayNumber = dayNumber;
    }

    public int getDayNumber() {
        return dayNumber;
    }
}

class Day {
    Scanner scanner = new Scanner(System.in);


}