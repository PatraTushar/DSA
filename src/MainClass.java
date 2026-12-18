


class myThread extends Thread {

    @Override
    public void run() {

        for (int i = 0; i < 10; i++) {

            System.out.println(" child thread is executing ");

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class MainClass {

    public static void main(String[] args) throws InterruptedException {


        myThread t = new myThread();
        // t.start();
        t.run();

        for (int i = 0; i < 10; i++) {

            System.out.println(" main thread is executing ");
            Thread.sleep(2000);
        }
    }


}
