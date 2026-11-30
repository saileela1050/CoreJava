package threads;

public class ThreadAlive {

    public static void main(String[] args) throws InterruptedException {

        Thread t1=new Thread(()->{
            System.out.println("Child thread runing");
        });

        System.out.println(t1.isAlive());
        t1.start();
        t1.join();
        System.out.println(t1.isAlive());
    }
}
