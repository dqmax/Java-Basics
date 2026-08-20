import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DateAndTimes {
    static void main() {
        LocalDateTime dateTime = LocalDateTime.now();

        System.out.println("Today: " + dateTime);

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println(dtf.format(dateTime));

        LocalDateTime dateTime2 = LocalDateTime.of(2026, 12, 20, 0 , 0);

        System.out.println(dateTime2);

    }
}
