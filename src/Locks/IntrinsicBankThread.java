package Locks;

import Locks.intrinsicLock.Bank;

public class IntrinsicBankThread {

    static void main() {

        Bank obj = new Bank();

        Runnable runner = new Runnable() {

            @Override
            public void run() {

                try {
                    obj.withdraw(50);
                } catch (InterruptedException e) {

                    throw new RuntimeException(e);
                }

            }
        };


        Thread t1 = new Thread(runner, "T-1");
        Thread t2 = new Thread(runner, "T-2");

        t1.start();
        t2.start();
    }

//    ------------------------------------------     AUTO LOCK (SYNC KEYWORD USED)      --------------------------------

//    ------------------------------------------   WHEN SYNCHRONIZED KEYWORD NOT USED   --------------------------------
//    T-2 is inside () to withdraw, current balance = 100   " BOTH THREADS ENTERED THE SAME TIME "
//    T-1 is inside () to withdraw, current balance = 100
//    T-1 is doing some DB work
//    T-1 has done deduction, amount = 50
//    T-2 is doing some DB work
//    T-2 has done deduction, amount = 0

//    ------------------------------------------   WHEN SYNCHRONIZED KEYWORD USED  --------------------------------
//    T-1 is inside () to withdraw, current balance = 100   " SEQUENTIALLY THREADS ACCESSED SAME METHOD "
//    T-1 is doing some DB work
//    T-1 has done deduction, amount = 50
//    T-2 is inside () to withdraw, current balance = 50
//    T-2 is doing some DB work
//    T-2 has done deduction, amount = 0


//    ------------------------------------------     MANUAL LOCK USED   --------------------------------
//    T-1 is inside () to withdraw, current balance = 100   " SEQUENTIALLY THREADS ACCESSED SAME METHOD BUT I CAN DECIDE HOW LONG ONE THREAD WILL WAIT FOR OTHER "
//    T-1 is doing some DB work
//    T-1 has done deduction, amount = 50
//    T-2 is inside () to withdraw, current balance = 50
//    T-2 is doing some DB work
//    T-2 has done deduction, amount = 0

}
