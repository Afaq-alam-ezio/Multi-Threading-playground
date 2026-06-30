package ThreadCreation;

public class ThreadCreationMainMethod {

    static void main() {

//        Method 1 below of creating new threads
        ThreadCreationMethod1 obj1 = new ThreadCreationMethod1();
        obj1.start();



//        Method 2 below of creating new threads
        ThreadCreationMethod2 obj2 = new ThreadCreationMethod2();

        Thread t1 = new Thread(obj2);
        t1.start();


        for(; ;){

            System.out.println("Thread = " + Thread.currentThread().getName());
        }
    }
}
