 class MyThread implements Runnable{

     @Override
     public void run() {
         System.out.println("Thread is running...");
     }
 }


public class UsingRunnable {

    public static void main(String[] args) {

        MyThread t = new MyThread();
        Thread thread = new Thread(t);
        thread.start();




    }
}
