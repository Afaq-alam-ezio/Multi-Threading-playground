package ThreadMethods;

public class yieldMethod extends Thread{

    public yieldMethod() {
    }

    public yieldMethod(String name) {

        super(name);
    }

    @Override
    public void run() {

//        for( ; ; ){
//
//            System.out.println("Hello by " + getName());
//        }

        // above outputs ->   Hello by T-2  AS NO YIELD USED
                            //Hello by T-2
                            //Hello by T-2
                            //Hello by T-2
                            //Hello by T-2
                            //Hello by T-2
                            //Hello by T-2
                            //Hello by T-2
                            //Hello by T-1
                            //Hello by T-1
                            //Hello by T-1
                            //Hello by T-1
                            //Hello by T-1
                            //Hello by T-1
                            //Hello by T-1
                            //Hello by T-1
                            //Hello by T-2

        for( ; ; ){

            System.out.println("Hello by " + getName());
//            yield();        // currently ambiguous with that switch yield therefore better use below method
            Thread.yield();   // or can use Thread.currentThread().yield();
        }

        // above outputs ->   Hello by T-2  AS YIELD USED
//                            Hello by T-2
//                            Hello by T-2
//                            Hello by T-2
//                            Hello by T-2
//                            Hello by T-1
//                            Hello by T-2
//                            Hello by T-1
//                            Hello by T-2
//                            Hello by T-1
//                            Hello by T-2

    }

    static void main() {

        yieldMethod t1 = new yieldMethod("T-1");
        yieldMethod t2 = new yieldMethod("T-2");

        t1.start();
        t2.start();
    }
}
