package Locks;

import Locks.ExplicitLock.Bank;

public class ExplicitBankThread {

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

        Thread t1 = new Thread(runner,"T-1");
        Thread t2 = new Thread(runner,"T-2");

        t1.start();
        t2.start();
    }


}
