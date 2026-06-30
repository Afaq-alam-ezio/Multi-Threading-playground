package Locks.ReentrantLockExample;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockExample{

    private final Lock lock = new ReentrantLock();
    int lockCount = 0;

    public void outer(){

        lock.lock();                            //  1 lock count = 1
        lockCount += 1;
        System.out.println("Lock count = " + lockCount);
        try{

            System.out.println("Inside outer");
            inner();
        }
        catch (Exception e){


        }
        finally {

            lockCount -= 1;
            System.out.println("Lock count = " + lockCount);
            lock.unlock();                      // 4 lock count = 0, therefore thread unlocked
        }
    }

    private void inner() {

        lock.lock();                            // 2 lock count = 2
        lockCount += 1;
        System.out.println("Lock count = " + lockCount);
        try{

            System.out.println("Inside inner");
        }
        catch (Exception e){

        }
        finally {

            lockCount -= 1;
            System.out.println("Lock count = " + lockCount);
            lock.unlock();                      // 3 lock count = 1
        }
    }


    static void main() {

        ReentrantLockExample t1 = new ReentrantLockExample();

        t1.outer();
    }
}
