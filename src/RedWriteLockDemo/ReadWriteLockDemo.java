package RedWriteLockDemo;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

import static java.lang.Thread.sleep;


public class ReadWriteLockDemo {

    private int count = 0;
    private final ReadWriteLock  lock = new ReentrantReadWriteLock(true);

    private final Lock readLockObj = lock.readLock();
    private final Lock writeLockObj = lock.writeLock();


    public void increment(){


        writeLockObj.lock();
        System.out.println("Thread " + Thread.currentThread().getName() + " got writeLock");

        try{

            for (int i = 0; i < 10; i++){

                count += 1;
                System.out.println("Thread " + Thread.currentThread().getName() + " has increased value to " + count);
                sleep(1000);
            }
        }
        catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        finally {

            System.out.println("Thread " + Thread.currentThread().getName() + " got unlocked");
            writeLockObj.unlock();
        }

    }

    public void getCount(){

        readLockObj.lock();
        System.out.println("Thread " + Thread.currentThread().getName() + " got readLock");

        try{

            for (int i = 0; i < 10; i++) {

//                count += 1;    NEVER DO THIS AS BOTH THREADS IN READLOCK GETS SIMULTANEOUS ACCESS SO BOTH WILL INCREMENT THUS YOU SAW BAD OUTPUT
                System.out.println("Thread " + Thread.currentThread().getName() + " just read and count = " + count);
            }
        }
        catch (Exception e){

        }
        finally {

            readLockObj.unlock();
            System.out.println("Thread " + Thread.currentThread().getName() + " got unlocked");
        }
    }

    static void main() throws InterruptedException {

        ReadWriteLockDemo obj = new ReadWriteLockDemo();

        Runnable task1  = new Runnable() {
            @Override
            public void run() {

                obj.increment();
            }
        };

        Runnable task2 = new Runnable() {
            @Override
            public void run() {

                obj.getCount();
            }
        };

        Thread WriteThread = new Thread(task1, "T-1");
        Thread ReadThread1 = new Thread(task2, "T-2");
        Thread ReadThread2 = new Thread(task2, "T-3");

        WriteThread.start();
        ReadThread1.start();
        ReadThread2.start();

        WriteThread.join();
        ReadThread1.join();
        ReadThread2.join();

    }
}
