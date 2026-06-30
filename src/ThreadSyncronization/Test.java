package ThreadSyncronization;

public class Test {

    static void main() throws InterruptedException {

        Counter count = new Counter();

        MyThread t1 = new MyThread(count);
        MyThread t2 = new MyThread(count);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        count.getCount();
    }
}
