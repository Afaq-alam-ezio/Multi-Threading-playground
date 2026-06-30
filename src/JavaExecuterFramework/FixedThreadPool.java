package JavaExecuterFramework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

public class FixedThreadPool {

    static void main() {

        // whatever thread count you pass is the total number of thread will be created, and has an unlimited sized queue
        ExecutorService exe = Executors.newFixedThreadPool(1);

        for (int i = 1; i <= 5; i++){

            int id = i;

            exe.execute(() -> {

                System.out.println("Task " + id + " is executed by thread " + Thread.currentThread().getName());
            });
        }

        exe.shutdown();
    }
}
