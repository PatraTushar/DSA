
class Shared {

    public synchronized void produce() {

        System.out.println(Thread.currentThread().getName() + " producing ");

        try {
            wait(); // wait(); // Compiler treats it as this.wait()
        } catch (Exception e) {
        }

        System.out.println(Thread.currentThread().getName() + " executes after notified ");
    }


    public synchronized void consume() {

        System.out.println(Thread.currentThread().getName() + " consuming ");

        notify();

        System.out.println(Thread.currentThread().getName() + " resumed after notify  ");

    }
}


class Producer extends Thread {

    Shared obj;

    Producer(Shared obj) {

        this.obj = obj;
    }


    @Override
    public void run() {

        obj.produce();
    }
}


class Consumer extends Thread {

    Shared obj;

    Consumer(Shared obj) {

        this.obj = obj;
    }

    @Override
    public void run() {

        try {
            Thread.sleep(20000);
        } catch (Exception e) {
        }

        obj.consume();
    }
}


class Test {

    public static void main(String[] args) {

        Shared obj = new Shared();

        Producer p = new Producer(obj);
        Consumer c = new Consumer(obj);

        p.start();
        c.start();

    }

}
