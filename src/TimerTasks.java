import java.util.Timer;
import java.util.TimerTask;

public class TimerTasks {
    static void main() {
        Timer timer = new Timer();
        TimerTask timerTask = new TimerTask() {
            @Override
            public void run() {
                System.out.println("Hello World");
            }
        };

    timer.schedule(timerTask, 1000, 1000);


    }
}
