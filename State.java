public class State{

    // States of thread
    // NEW, RUNNABLE, Running, Blocked, TIMED_WAITING, TERMINATED
    public static void main(String[] args) throws InterruptedException {

        Mythread t = new Mythread();
        System.out.println(t.getState());

        t.start();
        System.out.println(t.getState());

        Thread.sleep(1000);
        System.out.println(t.getState());

        t.join();
        System.out.println(t.getState());


    }
}
 class Mythread extends Thread{

     @Override
     public void run() {
         System.out.println("Running...");
         try {
             Thread.sleep(2000);
         } catch (InterruptedException e) {
             throw new RuntimeException(e);
         }
     }
 }
