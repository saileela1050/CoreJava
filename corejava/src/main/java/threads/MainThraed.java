package threads;

public class MainThraed {

    public static void main(String[] args){

        Thread t1= Thread.currentThread();
        System.out.println("Thread Name:"+t1.getName());
        System.out.println("Thread Is:"+t1.threadId());

    }
}
