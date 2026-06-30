package ThreadMethods;

public class DaemonThread extends Thread{

    @Override
    public void run(){

        for(int i = 0; i < 10; i++){

            System.out.println("Hello by " + getName());
        }
    }

    static void main() {

        DaemonThread t1 = new DaemonThread();
        DaemonThread t2 = new DaemonThread();

        t2.setDaemon(true);
//        Daemons are slave to UserThreads
//        Above, JVM stays alive → as long as t1 (non-daemon) or non-Daemons are running
//        JVM shuts down → moment t1 finishes its 10 prints
//        t2 dies → whatever count it reached, doesn't matter

        t1.start();
        t2.start();
    }
}
