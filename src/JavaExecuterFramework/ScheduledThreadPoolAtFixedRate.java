package JavaExecuterFramework;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledThreadPoolAtFixedRate {

    static void main() throws InterruptedException {

        ScheduledExecutorService exe = Executors.newScheduledThreadPool(2);


        for(int i = 0; i < 6; i++){

            int id = i;
            exe.scheduleAtFixedRate(() -> {

                System.out.println("Task " + id + " is executed by thread " + Thread.currentThread().getName());},0, 2, TimeUnit.SECONDS);

        }

        if(!exe.awaitTermination(10, TimeUnit.SECONDS)){

            exe.shutdown();
        }
    }
}
