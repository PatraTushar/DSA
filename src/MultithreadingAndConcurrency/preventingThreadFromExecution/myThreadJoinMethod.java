package MultithreadingAndConcurrency.preventingThreadFromExecution;


// case:1 -> Waiting of Main Thread until Completing Child Thread
// If we comment Line 1 then both main thread ad child thread will be executed concurrently and we can't expect exact output
// If we are not commenting Line 1 then main thread calls join() method on child thread object hence main thread will wait until completing child thread.In this case output is child thread  10 times followed by main thread 10 times
class myThreadA extends Thread {

    public void run() {

        for (int i = 0; i < 10; i++) {

            System.out.println(" Child Thread ");

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {}

            }


        }

    }

    public class myThreadJoinMethod {

        public static void main(String[] args) throws InterruptedException {

            myThreadA obj = new myThreadA();

            obj.start();

            // Main Thread waits until child Thread Completes Execution

            obj.join();  // Line 1

           // obj.join(10000);


            for (int i = 0; i < 10; i++) {

                System.out.println(" Main Thread ");
            }


        }
    }

// myThreadA extends Thread class, hence obj represents a separate child thread when started using start().
// Main thread creates and starts this child thread.

//When the programmer calls start(), JVM starts a new thread of execution.
//The JVM internally executes the run() method on that new thread.
//The programmer is responsible for overriding run() to define the task that the child thread should perform.

// Main thread: JVM automatically creates the main thread when the program starts executing the main() method.
// The programmer does not need to create it explicitly.


//Child thread: The programmer needs to create a thread object and call start() to start a new thread of execution.



// - Inside which thread join() is called → That thread will wait.
//- On which thread object join() is called → That thread's completion is awaited; it continues executing.


// Code	Who waits?
//obj.join() called by main	Main thread waits
//t1.join() called by t2	t2 waits
//t2.join() called by t1	t1 waits


// Note:"t.start() starts a new thread of execution, known as a child thread, and t refers to that child thread."