

class myRunnable implements Runnable {

    @Override
    public void run() {

        for (int i = 0; i < 10; i++) {

            System.out.println(" child thread ");

            try {
                Thread.sleep(2000);
            } catch (Exception e) {
            }
        }
    }
}

class Test {

    public static void main(String[] args) throws Exception {

        myRunnable r = new myRunnable();

        Thread t = new Thread(r);
        t.start();

        for (int i = 0; i < 10; i++) {

            System.out.println(" main thread ");

            Thread.sleep(3000);

        }


    }

}
