package threads;

class MyThreads implements Runnable{

    public void run(){
        System.out.println("thread is running");
    }
}

public class ThreadImplents {

    public static void main(String[] args){
        MyThreads myThreads=new MyThreads();
        MyThreads myThreads1=new MyThreads();

        Thread t1=new Thread(myThreads);
        Thread t2=new Thread(myThreads1);
        t1.start();
        t2.start();

    }
}
