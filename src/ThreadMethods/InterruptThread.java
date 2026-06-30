package ThreadMethods;

public class InterruptThread extends Thread{

    public InterruptThread() {
    }

    public InterruptThread(String name) {
        super(name);
    }

    @Override
    public void run() {

        for( ; ; ){

            System.out.println("Hello world");

            try {

                // Even 1ms sleep checks interrupt flag → throws InterruptedException
                // "Sleeping next" never prints because exception fires here itself after printing above print()

                sleep(1);
                System.out.println("Sleeping next");
                sleep(2000);
            }
            catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    static void main() {

        InterruptThread t1 = new InterruptThread("T-1");
        System.out.println(t1.getState());

        t1.start();
        System.out.println(t1.getState());

        t1.interrupt();
        System.out.println(t1.getState());
    }
}
