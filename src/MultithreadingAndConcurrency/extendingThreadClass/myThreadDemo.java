package MultithreadingAndConcurrency.extendingThreadClass;


class myThread extends Thread {

    @Override
    public void run() {

        for (int i = 0; i < 10; i++) {

            System.out.println(" Child Thread");
        }
    }


}

public class myThreadDemo {

    public static void main(String[] args) {

        myThread obj = new myThread();
        obj.start();

        for (int i = 0; i < 10; i++) {

            System.out.println(" Main Thread ");
        }


    }
}


// "When we call start() on a Thread object, the JVM creates a new thread (child thread) and internally invokes its run() method.
// This allows the child thread and the main thread to execute concurrently."