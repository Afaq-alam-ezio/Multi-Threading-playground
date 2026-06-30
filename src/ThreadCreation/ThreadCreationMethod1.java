package ThreadCreation;

public class ThreadCreationMethod1 extends Thread{

    @Override
    public void run() {

        for( ; ; ){

            System.out.println("Thread = " + Thread.currentThread().getName());
        }
    }
}
