package DeadlockIntro;

//synchronized on any method means → locks the entire OBJECT
//not just the class, not just that method
//entire object is locked for all other synchronized methods

class Pen{

    public synchronized void writeWithPenAndPaper(Paper paper){

        System.out.println(Thread.currentThread().getName() + " is using Pen with paper to write");
        paper.finishWriting();
    }

    public synchronized void finishWriting(){

        System.out.println(Thread.currentThread().getName() + " has finished writing");
    }
}


class Paper{

    public synchronized void writeWithPaperAndPen(Pen pen){

        System.out.println(Thread.currentThread().getName() + " is using Pen with paper to write");
        pen.finishWriting();
    }

    public synchronized void finishWriting(){

        System.out.println(Thread.currentThread().getName() + " has finished writing");
    }
}


class Task1 implements Runnable{

    private Pen pen;
    private Paper paper;

    public Task1(){}

    public Task1(Pen pen, Paper paper){

        this.pen = pen;
        this.paper = paper;
    }

    @Override
    public void run() {

//        paper.writeWithPaperAndPen(pen);        PROBLEM IS HERE AND BELOW AT SAME LEVEL LINE
        synchronized (pen){

            paper.writeWithPaperAndPen(pen);
        }
    }
}


class Task2 implements Runnable{

    private Pen pen;
    private Paper paper;

    public Task2(){}

    public Task2(Pen pen, Paper paper){

        this.pen = pen;
        this.paper = paper;
    }

    public void run() {

        pen.writeWithPenAndPaper(paper);                // HERE IS THE ANOTHER PROBLEMATIC LINE
    }
}


public class DeadlockIntro {

    static void main() {

        Pen pen = new Pen();
        Paper paper = new Paper();

        Thread t1 = new Thread(new Task1(pen, paper), "Thread-1");
        Thread t2 = new Thread(new Task2(pen, paper), "Thread-2");

        t1.start();
        t2.start();
    }

}
