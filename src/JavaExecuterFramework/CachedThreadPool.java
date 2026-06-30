package JavaExecuterFramework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CachedThreadPool {

    static void main() {

        // no need to pass any thread count, here for every task a new thread is created and no queue is used here
        ExecutorService exe = Executors.newCachedThreadPool();

        for (int i = 1; i <= 5; i++){

            int id = i;

            exe.execute(() -> {

                System.out.println("Task " + id + " is executed by thread " + Thread.currentThread().getName());
            });
        }

        exe.shutdown();
    }
}
