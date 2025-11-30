// Creating threads using Thread class
class Thread1 extends Thread{

    @Override
    public void run() {
        System.out.println("Inside the Thread1 thread");
    }
}

public class Main {
    public static void main(String[] args) {

        Thread myRunnable = new Thread(()->{
            System.out.println("Inside the runnable thread");
        });

        Thread myThread = new Thread1();

        // start threads
        myRunnable.start();
        myThread.start();

    }
}
