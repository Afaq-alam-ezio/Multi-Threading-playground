package JavaExecuterFramework;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class SubmitAndGetMethod {

    static void main() {

        ExecutorService exe = Executors.newFixedThreadPool(2);

        Future<Integer> f1 = exe.submit(() -> {

            try{

                Thread.sleep(2500);
            }
            catch (Exception e) {}

            return 10;
        });


        try{

            System.out.println(f1.get());
        }
        catch(Exception e) {}

        exe.shutdown();
    }
}
