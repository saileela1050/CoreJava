package threads;

public class DeadLockExample {

    public static void main(String[] args){

        Object lock1=new Object();
        Object lock2=new Object();

        Thread t1=new Thread(()-> {
            synchronized (lock1) {
                System.out.println("Thraed 1 :locked lock1");

            synchronized (lock2) {
                System.out.println("Thread 1 :locked lock2");
            }
        }
        });

        Thread t2=new Thread(()->{
            synchronized (lock2){
                System.out.println("thread 2 :locked lock2");
            }
            synchronized (lock1){
                System.out.println("thread2 :locked lock1");
            }
        });

        t1.start();
        t2.start();
    }
}
