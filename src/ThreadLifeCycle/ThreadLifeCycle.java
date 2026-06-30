package ThreadLifeCycle;

public class ThreadLifeCycle extends Thread{

    @Override
    public void run() {

        System.out.println("Hello! am running");

        try {
            Thread.sleep(2000);
            System.out.println(Thread.currentThread().getState());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }


    static void main() throws InterruptedException {

        ThreadLifeCycle t1 = new ThreadLifeCycle();
        System.out.println(t1.getState());

        t1.start(); // executes after below statement as CPU time waiting he's doing here while being in Runnable state, also there is no Running Enum state in STATES
        System.out.println(t1.getState());

        Thread.sleep(1500);
        System.out.println(t1.getState());
        System.out.println(Thread.currentThread().getState());

        t1.join();
        System.out.println(t1.getState());
        System.out.println(Thread.currentThread().getState());

    }
}
