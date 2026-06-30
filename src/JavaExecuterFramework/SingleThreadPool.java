package JavaExecuterFramework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThreadPool {

    static void main() {

        //here only a single thread is created which uses an unlimited sized queue
        ExecutorService exe = Executors.newSingleThreadExecutor();

        for(int i = 0; i < 6; i++){

            int id = i;

            exe.execute(() -> {

                System.out.println("Task " + id + " is executed by thread " + Thread.currentThread().getName());
            });
        }

        exe.shutdown();
    }
}
