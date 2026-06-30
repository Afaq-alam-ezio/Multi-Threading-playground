package Locks.ExplicitLock;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Bank extends Thread{

    private final Lock lock = new ReentrantLock();

    private int balance = 100;

    public void withdraw(int amount) throws InterruptedException {

        try{

//            if(lock.tryLock() && balance >= amount) {     try to get lock for locking and execute else return

//            if(lock.tryLock(2000, TimeUnit.MILLISECONDS)){      try to wait 2 seconds so to get lock but later 2 seconds just leave

            lock.lock();
            if(balance >= amount){
                try {
                    System.out.println(Thread.currentThread().getName() + " is inside () to withdraw, current balance = " + balance);

                    sleep(2000);
                    System.out.println(Thread.currentThread().getName() + " is doing some DB work");

                    balance -= amount;
                    System.out.println(Thread.currentThread().getName() + " has done deduction, amount = " + balance);
                } catch (Exception e) {

                    Thread.currentThread().interrupt();         // IMP AS IF THREAD GOT DEAD OR INTERRUPTED THAT INFO WE NEED HERE TO BE SAVED THEREFORE WRITTEN HERE

                }
                finally {

                    lock.unlock();
                }
            }
            else{

                lock.unlock();
                System.out.println(Thread.currentThread().getName() + " got locked withdraw()");
            }
        }
        catch (Exception e){


        }
    }
}
