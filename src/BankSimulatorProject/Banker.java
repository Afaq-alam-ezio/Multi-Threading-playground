package BankSimulatorProject;

import Locks.ExplicitLock.Bank;

public class Banker implements Runnable{

    BankAccountSimulator obj;
    int amount;

    public Banker(BankAccountSimulator obj, int amount){

        this.obj = obj;
        this.amount = amount;
    }

    @Override
    public void run() {

        obj.DeductBalance(amount);
    }
}