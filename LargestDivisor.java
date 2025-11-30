public class LargestDivisor {
    public static void main(String[] args) throws InterruptedException {

        long start = System.currentTimeMillis();

        Worker t1 = new Worker(1,50000);
        Worker t2 = new Worker(50001, 100000);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        int finalNumber, finalDivisors;
        if(t1.maxDivisors > t2.maxDivisors)
        {
            finalDivisors = t1.maxDivisors;
            finalNumber = t1.maxNumber;
        } else {
            finalDivisors = t2.maxDivisors;
            finalNumber = t2.maxNumber;
        }

        long end = System.currentTimeMillis();

        System.out.println("Number with most divisors " + finalNumber);
        System.out.println("Number of divisors  " + finalDivisors);
        System.out.println("Time taken " + (end - start) + " ms");

    }
}

class Worker extends Thread{

    int start,end;
    int maxNumber = 0;
    int maxDivisors = 0;

    public Worker(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        for(int i=start; i<end; i++)
        {


            int count = countDivisors(i);

            if(count > maxDivisors)
            {
                maxDivisors = count;
                maxNumber = i;
            }
        }


    }

    int countDivisors(int num)
    {
        int count = 0;
        for(int i=1; i<=num; i++)
        {

            if(num % i == 0)
            {
                count++;
            }
        }

        return count;

    }
}
