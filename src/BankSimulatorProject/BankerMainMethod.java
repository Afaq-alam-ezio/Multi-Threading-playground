package BankSimulatorProject;

import java.util.Scanner;

public class BankerMainMethod{

    public static void main(String[] args) {

        BankAccountSimulator obj = new BankAccountSimulator();
        int amount = 100;

        Thread t1 = new Thread(new Banker(obj, amount), "T-1");
        t1.start();


        Thread t2 = new Thread(new Banker(obj, amount), "T-2");
        t2.start();
    }
}
