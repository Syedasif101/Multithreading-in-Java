public class Employee extends Thread {

    @Override
    public void run() {
        for(int i=0; i<10; i++)
        {
            System.out.println(Thread.currentThread().getName() + " is working");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

class Test2{
    public static void main(String[] args) {

        Thread e = new Employee();
        e.start();

    }
}
