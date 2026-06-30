package JavaExecuterFramework;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ManualThreadPool {

    static void main() {

        ThreadPoolExecutor exe = new ThreadPoolExecutor(2, 5, 10, TimeUnit.SECONDS, new ArrayBlockingQueue<>(2));

        for(int i = 1; i <= 5; i++) {

            int taskId = i;

            exe.execute(() -> {

                System.out.println("Task " + taskId + " is now executed by Thread " + Thread.currentThread().getName());
            });

            try{

                Thread.sleep(2000);
            }
            catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        exe.shutdown();
    }
}
