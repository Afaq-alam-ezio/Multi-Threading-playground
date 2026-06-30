package JavaExecuterFramework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class RunnableCallableException {

    static void main() {

        ExecutorService exe = Executors.newFixedThreadPool(2);

        try {
            exe.execute(() -> {int x = 10/0;});
        }
        catch (Exception e) {
            System.out.println("Exception found in execute");
        }

        Future<Integer> f1 = exe.submit(() -> {

            return 10/0;
        });

        try{

            f1.get();
        }
        catch (Exception e) {
            System.out.println("Exception in submit");
        }

        exe.shutdown();
    }
}
