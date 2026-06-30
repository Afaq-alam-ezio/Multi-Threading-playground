package LockFairness;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import static java.lang.Thread.sleep;

public class BothUnfairAndFairLock {

//    ---------------------------------------IIIIIIIIIIMMMMMMMMMMMMPPPPPPPPPPP BELOW-----------------------------------------
//    private final Lock unfairLock = new ReentrantLock();                              This is Unfair lock and below is fair lock
    private final Lock fairLock = new ReentrantLock(true);


    public void accessResource(){

        fairLock.lock();
        try{

            System.out.println("Lock acquired by " + Thread.currentThread().getName());
            sleep(1000);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        finally {

            System.out.println("Lock released by " + Thread.currentThread().getName());
            fairLock.unlock();
        }
    }

    static void main() {

        BothUnfairAndFairLock obj = new BothUnfairAndFairLock();

        Runnable task = new Runnable() {
            @Override
            public void run() {

                obj.accessResource();
            }
        };

        Thread t1 = new Thread(task, "T-1");
        Thread t2 = new Thread(task, "T-2");
        Thread t3 = new Thread(task, "T-3");

        t1.start();
        t2.start();
        t3.start();
    }
}


//---------------------- OUTPUT BELOW IS ALWAYS RANDOM THREADS ------------------------

// CODE - private final Lock unfairLock = new ReentrantLock();
// OUTPUT 1 BELOW

//Lock acquired by T-2
//Lock released by T-2
//Lock acquired by T-1
//Lock released by T-1
//Lock acquired by T-3
//Lock released by T-3

// OUTPUT 2 BELOW

//Lock acquired by T-1
//Lock released by T-1
//Lock acquired by T-3
//Lock released by T-3
//Lock acquired by T-2
//Lock released by T-2

//---------------------- OUTPUT BELOW IS ALWAYS SEQUENTIAL THREADS ------------------------

// CODE - private final Lock unfairLock = new ReentrantLock(true);
// OUTPUT BELOW

//Lock acquired by T-1
//Lock released by T-1
//Lock acquired by T-2
//Lock released by T-2
//Lock acquired by T-3
//Lock released by T-3