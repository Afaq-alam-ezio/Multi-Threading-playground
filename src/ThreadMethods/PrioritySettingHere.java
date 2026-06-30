package ThreadMethods;

public class PrioritySettingHere extends Thread{

    public PrioritySettingHere() {
    }

    public PrioritySettingHere(String name) {
        super(name);
    }

    @Override
    public void run() {

        System.out.println("Running = " + getName() + " , Priority = " + getPriority());
    }

    static void main() {

        PrioritySettingHere lowPriorityThread = new PrioritySettingHere("low");
        PrioritySettingHere midPriorityThread = new PrioritySettingHere("mid");
        PrioritySettingHere highPriorityThread = new PrioritySettingHere("high");

        // Below assigning priorities is just a hint and not rules to JVM
        // Output order is NOT guaranteed even with priorities
        // JVM/OS scheduler has final say
        // On most modern systems you may see random order
        // But at end execution finish will look like -> 1st : High 2nd : Norm, 3rd : Low

        lowPriorityThread.setPriority(1);                       // lowPriorityThread.setPriority(Thread.MIN_PRIORITY);
        midPriorityThread.setPriority(Thread.NORM_PRIORITY);    // midPriorityThread.setPriority(5);
        highPriorityThread.setPriority(Thread.MAX_PRIORITY);    // highPriorityThread.setPriority(10)

        lowPriorityThread.start();
        midPriorityThread.start();
        highPriorityThread.start();
    }
}
