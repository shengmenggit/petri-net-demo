import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

public class RandomSleepExample {
    public RandomSleepExample(int temp,int begin,int end) {
        for (int i = 0; i < temp; i++) {
            try {
                int delay = ThreadLocalRandom.current().nextInt(begin, end);
                TimeUnit.NANOSECONDS.sleep(delay);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}



