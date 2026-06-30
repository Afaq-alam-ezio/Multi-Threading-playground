package Locks.intrinsicLock;

public class Bank extends Thread{

    private int balance = 100;

    public synchronized void withdraw(int amount) throws InterruptedException {

        System.out.println(Thread.currentThread().getName() + " is inside () to withdraw, current balance = " + balance);

        sleep(2000);
        System.out.println(Thread.currentThread().getName() + " is doing some DB work");

        balance -= amount;
        System.out.println(Thread.currentThread().getName() + " has done deduction, amount = " + balance);
    }
}
