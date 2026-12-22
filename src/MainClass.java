

class myThread extends Thread {

    static Thread mt;


    @Override
    public void run() {

        for (int i = 0; i < 10; i++) {

            try {
                mt.join();
            } catch (Exception e) {
            }

            System.out.println(" child thread is executing ");

        }
    }
}

public class MainClass {

    public static void main(String[] args) throws Exception {

        myThread.mt = Thread.currentThread();

        myThread t1 = new myThread();
        t1.start();


        for (int i = 0; i < 10; i++) {

            System.out.println(" main thread is executing ");
        }


    }


}
