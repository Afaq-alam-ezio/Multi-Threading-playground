package JavaExecuterFramework;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecuterDemo {

    static void main() {

        ExecutorService executer = Executors.newFixedThreadPool(2);

        for (int i = 1; i <= 5; i++){

            int finalI = i;
            executer.execute(() -> System.out.println("Thread " + Thread.currentThread().getName() + " has incremented count, now value is = " + finalI));
        }

        executer.shutdown();
    }
}


//T-1 → takes Task 1
//T-2 → takes Task 2
//Task 3, 4, 5 → wait in queue ⏳
//
//T-1 finishes → picks Task 3
//T-2 finishes → picks Task 4
//T-1 finishes → picks Task 5
//
//Output will look like
//Thread pool-1-thread-1 has incremented count = 2
//Thread pool-1-thread-2 has incremented count = 3
//Thread pool-1-thread-1 has incremented count = 4
//Thread pool-1-thread-2 has incremented count = 5
//Thread pool-1-thread-1 has incremented count = 6