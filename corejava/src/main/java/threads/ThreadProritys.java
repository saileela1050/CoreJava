package threads;

public class ThreadProritys {
    public static void main(String[] args){

        Thread t1=new Thread(()->
            System.out.println("Thread 1"));

        Thread t2=new Thread(()->
                System.out.println("Thread 2"));

        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.MAX_PRIORITY);

        System.out.println(t1.getPriority());
        System.out.println(t2.getPriority());

       // t1.start();
       // t2.start();


    }
}
