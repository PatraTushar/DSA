
package MultithreadingAndConcurrency.Deadlock;

class A {

    public synchronized void d1(B b) {

        // STEP 5:
        // Main thread acquires the lock of object 'a'.

        System.out.println("Thread 1 starts execution of d1() method");

        try {
            // STEP 6:
            // Main thread goes to sleep for 5 seconds.
            // Lock of object 'a' is NOT released.

            Thread.sleep(5000);
        } catch (InterruptedException e) {
        }

        // STEP 9:
        // Main thread wakes up.
        // It still holds the lock of object 'a'.
        // Now it tries to acquire the lock of object 'b'.

        System.out.println("Thread 1 trying to call B's last() method");

        // STEP 10:
        // Main thread waits because child thread holds
        // the lock of object 'b'.

        b.last();
    }

    public synchronized void last() {

        // STEP 12:
        // This method cannot execute because
        // the main thread is waiting for object 'a' or 'b'
        // depending on which thread is calling it.

        System.out.println("Inside A, last method");
    }
}

class B {

    public synchronized void d2(A a) {

        // STEP 7:
        // Child thread acquires the lock of object 'b'.

        System.out.println("Thread 2 starts execution of d2() method");

        try {
            // STEP 8:
            // Child thread goes to sleep for 5 seconds.
            // Lock of object 'b' is NOT released.

            Thread.sleep(5000);
        } catch (InterruptedException e) {
        }

        // STEP 11:
        // Child thread wakes up.
        // It still holds the lock of object 'b'.
        // Now it tries to acquire the lock of object 'a'.

        System.out.println("Thread 2 trying to call A's last() method");

        // STEP 12:
        // Child thread waits because main thread holds
        // the lock of object 'a'.

        a.last();
    }

    public synchronized void last() {

        System.out.println("Inside B, last method");
    }
}

class DeadlockDemo extends Thread {

    A a = new A();
    B b = new B();

    public void m1() {

        // STEP 1:
        // Main thread starts the child thread.

        this.start();

        // STEP 3:
        // Main thread calls d1() and tries to acquire
        // the lock of object 'a'.

        a.d1(b);
    }

    public void run() {

        // STEP 2:
        // Child thread starts executing run().
        // It calls d2() and tries to acquire
        // the lock of object 'b'.

        b.d2(a);
    }

    public static void main(String[] args) {

        // STEP 0:
        // JVM starts execution with the main thread.

        DeadlockDemo d = new DeadlockDemo();

        d.m1();
    }
}
