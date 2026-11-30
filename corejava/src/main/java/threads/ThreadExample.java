package threads;

class MyThreade extends Thread{

    public void run(){
        System.out.println("running:"+Thread.currentThread().getName());
    }
}
public class ThreadExample {

    public static void main(String[] args){

MyThreade t1=new MyThreade();
t1.start();//new thraed
t1.run();//same thraed
t1.run();
System.out.println("Thraeds");
    }
}
