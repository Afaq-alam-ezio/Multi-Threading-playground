package JavaExecuterFramework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledThreadPool {

    static void main() {

        // here pass count of threads and has an unlimited queue but task performed can be set to execute at any custom delay we want, and we can repeat the execution also
        ScheduledExecutorService exe = Executors.newScheduledThreadPool(2);

        for(int i = 0; i < 6; i++){

            int id = i;

            exe.schedule(() -> {

                System.out.println("Task " + id + " is executed by thread " + Thread.currentThread().getName());}, 2, TimeUnit.SECONDS);
        }

        exe.shutdown();

    }
}
