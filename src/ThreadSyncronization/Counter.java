package ThreadSyncronization;

public class Counter {

    private int count;

    public synchronized void increment(){

        count++;
    }

    public void getCount(){

        System.out.println("Count = " + count);
    }
}
