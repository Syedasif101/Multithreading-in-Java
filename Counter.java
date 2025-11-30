// this program might display unexpected results cause multiple threads are sharing the same resource
// to solve this we can use synchronized

public class Counter {

    int count;


    // to solve this use synchronized keyword or synchronized block

     void increment(){
        synchronized (this) {
            count++;
        }
    }

    int getCount(){
        return count;
    }
}

class CheckErrors extends Thread{

    Counter c;

    public CheckErrors(Counter c) {
        this.c = c;
    }

    @Override
    public void run() {
        for(int i=0; i<1000; i++)
        {
            c.increment();
        }



    }
}

class Count{
    public static void main(String[] args) throws InterruptedException {
       Counter sharedCounter = new Counter();

       CheckErrors t1 = new CheckErrors(sharedCounter);
       CheckErrors t2 = new CheckErrors(sharedCounter);


       t1.start();
       t2.start();

        t1.join();
        t2.join();
        System.out.println("Final Count: " + sharedCounter.getCount());





    }
}
