package ThreadMethods;

import java.util.function.DoubleToIntFunction;

public class ThreadMethods extends Thread{

    public ThreadMethods(){

    }

    public ThreadMethods(String name){

        super(name);
    }

    @Override
    public void run() {

        int time = 2000;
        for(int i = 0 ; i < 10 ; i++){

            try {
//                Thread.currentThread().sleep(time);   Can use -> directly sleep() as this class knows itself's thread
                sleep(time);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println("Slept for " + time/1000 + " seconds and value is = " + i);
            System.out.println("Thread name = " + getName() + " , Priority = " + getPriority());

        }
    }

    static void main() {

        ThreadMethods t1 = new ThreadMethods("afaq");

        t1.start();

    }
}
