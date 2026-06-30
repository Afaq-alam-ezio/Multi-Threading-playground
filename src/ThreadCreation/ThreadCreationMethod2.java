package ThreadCreation;

public class ThreadCreationMethod2 implements Runnable{

    @Override
    public void run() {

        for( ; ; ){

            System.out.println("Thread = " + Thread.currentThread().getName());
        }
    }
}