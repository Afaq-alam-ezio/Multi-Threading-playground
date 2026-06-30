package ProducerConsumer;

class SharedResource{

    private int data;
    private boolean hasData = false;

    public synchronized void produce(int value){

        while(hasData){

            try{

                wait();
            }
            catch (InterruptedException e){

                Thread.currentThread().interrupt();
            }
        }

        data = value;
        hasData = true;
        notify();
        System.out.println("Produced = " + data);
    }

    public synchronized void consume(){

        while(!hasData){

            try{

                wait();
            }
            catch (InterruptedException e){

                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Consumed = " + data);
        hasData = false;
        notify();
    }
}

class Producer implements Runnable{

    private final SharedResource resource;

    public Producer(SharedResource resource){

        this.resource = resource;
    }

    @Override
    public void run() {

        for (int i = 1; i <= 10; i++){

            resource.produce(i);
        }
    }
}


class Consumer implements Runnable{

    private final SharedResource resource;

    public Consumer(SharedResource resource){

        this.resource = resource;
    }

    @Override
    public void run() {

        for (int i = 1; i <= 10; i++){

            resource.consume();
        }
    }
}

public class ThreadCommunication{

    static void main() {

        SharedResource resource = new SharedResource();

        Thread t1 = new Thread(new Producer(resource));
        Thread t2 = new Thread(new Consumer(resource));

        t1.start();
        t2.start();
    }
}