public class ThreadDriver {

    public static void main(String[] args) throws InterruptedException {
        Employee emp1 = new Employee();
        emp1.setPriority(1);
        emp1.start();

        Employee emp2 = new Employee();
        emp2.setPriority(2);
        emp2.start();


        emp1.join();

        System.out.println(emp1.getPriority());
        System.out.println(emp2.getPriority());

        System.out.println(emp1.isAlive());
        System.out.println(emp2.isAlive());
    }
}
