package BankSimulatorProject;

public class BankAccountSimulator {

    private int balance = 500;

    synchronized void DeductBalance(int withdrawAmount){

        if(balance - withdrawAmount > 0){

            balance = balance - withdrawAmount;
            System.out.println(Thread.currentThread().getName() + " Money withdrawal success,\nAccount Balance = " + balance + "\n");
        }
        else{

            System.out.println(Thread.currentThread().getName() + " Insufficient balance\n");
        }
    }
}
