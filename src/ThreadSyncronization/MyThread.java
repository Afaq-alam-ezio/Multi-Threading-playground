package ThreadSyncronization;

public class MyThread extends Thread{

    private final Counter count;

    public MyThread(Counter counter){

        this.count = counter;
    }

    @Override
    public void run() {

        for (int i = 0; i < 1000; i++){

            count.increment();
        }
    }
}
