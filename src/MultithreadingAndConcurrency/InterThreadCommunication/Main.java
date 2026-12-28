package MultithreadingAndConcurrency.InterThreadCommunication;

class Shared {

    synchronized void produce() {

        // STEP 6: Producer enters the synchronized method and acquires
        // the Shared object's lock.

        System.out.println(Thread.currentThread().getName() + " producing...");

        try {

            // STEP 7: Producer calls wait().
            // It releases the Shared object's lock and enters WAITING state.
            // Now another thread can acquire the same object's lock.

            wait();

        } catch (InterruptedException e) {}

        // STEP 14: After Consumer releases the lock, Producer reacquires it.
        // Producer resumes execution from the statement after wait().

        System.out.println(Thread.currentThread().getName() + " resumed after notify");
    }

    synchronized void consume() {

        // STEP 10: Consumer enters the synchronized method and acquires
        // the Shared object's lock because Producer released it using wait().

        System.out.println(Thread.currentThread().getName() + " consuming...");

        // STEP 11: Consumer calls notify().
        // Producer moves from WAITING state to BLOCKED state.
        // It cannot execute immediately because Consumer still holds the lock.

        notify();

        // STEP 12: Consumer continues execution.
        // Producer remains in BLOCKED state until Consumer releases the lock.

        System.out.println(Thread.currentThread().getName() + " sent notification");

        // STEP 13: Consumer exits the synchronized method and releases the lock.
        // Producer can now acquire the released lock.
    }
}


class Producer extends Thread {

    Shared obj;

    Producer(Shared obj) {
        this.obj = obj;
    }

    public void run() {

        // STEP 5: Producer thread executes its run() method
        // and calls the produce() method.

        obj.produce();
    }
}


class Consumer extends Thread {

    Shared obj;

    Consumer(Shared obj) {
        this.obj = obj;
    }

    public void run() {

        try {

            // STEP 8: Consumer executes sleep(1000).
            // Consumer enters TIMED_WAITING state for 1 second.
            // It does not hold the Shared object's lock.

            Thread.sleep(1000);

        } catch (Exception e) {}

        // STEP 9: Consumer wakes up after 1 second
        // and calls consume().

        obj.consume();
    }
}


public class Main {

    public static void main(String[] args) {

        // STEP 1: Main thread creates the Shared object.

        Shared obj = new Shared();

        // STEP 2: Main thread creates the Producer thread object.

        Producer p = new Producer(obj);

        // STEP 3: Main thread creates the Consumer thread object.

        Consumer c = new Consumer(obj);

        // STEP 4: Main thread starts the Producer thread.
        // Producer becomes eligible for execution.

        p.start();

        // STEP 4 (continued): Main thread starts the Consumer thread.
        // Consumer becomes eligible for execution.

        c.start();
    }
}

//“When a thread enters a synchronized method or block, it acquires the lock, and synchronization comes into play.”
//“After notify() is called, the waiting thread does NOT execute immediately. It only gets moved from WAITING state to BLOCKED state,
// and it will resume execution only after the current thread releases the lock.”