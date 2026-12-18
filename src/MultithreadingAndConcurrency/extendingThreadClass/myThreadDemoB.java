package MultithreadingAndConcurrency.extendingThreadClass;

// Not overriding run() method
class myThreadB extends Thread{


}
public class myThreadDemoB {

    public static void main(String[] args) {

        myThreadB obj=new myThreadB();
        obj.start();

    }
}


 // If we do not override run(), JVM invokes the inherited Thread class run() method, which does nothing by default.