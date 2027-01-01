package Timer;

import java.util.Timer;
import java.util.TimerTask;

public class Main {
    public static void main() {
        /*
        Timer = Class that schedules tasks at specific times or periodically
                Useful for: sending notifications, scheduled updates, repetitive actions

        TimerTask = Represents the task that will be executed by the Timer
                    You will extend the TimerTask class to define your task
                    Create a subclass of TimerTask and @0verride run()
     */

        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            int count = 3;

            @Override
            public void run() {

                System.out.println("Hello");
                count--;
                if (count <= 0) {
                    System.out.println("task complete");
                    timer.cancel();
                }
            }
        };

        timer.schedule(task, 0, 1000);// first is the delay
        // Then the second is the delay between each task
    }
}

