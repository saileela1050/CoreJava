package threads;

class Counters{
    int count=0;
    synchronized void increment(){
        count++;
    }
}
public class WithSynchronization {

    public static void main(String[] args) throws InterruptedException {

        Counters counters=new Counters();
        Thread t1=new Thread(()->{
            for(int i=0;i<1000;i++){
                counters.increment();
            }
        });

        Thread t2=new Thread(()->{
            for(int i=0;i<1000;i++){
                counters.increment();
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(counters.count);
    }
}
