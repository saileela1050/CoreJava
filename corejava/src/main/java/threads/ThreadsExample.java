package threads;

class MyThread extends Thread{
       public void run(){
           System.out.println("Thread running");
       }
   }
   public class ThreadsExample {

       public static void main(String[] args){

    MyThread myThread=new MyThread();
      //   MyThread myThread=new MyThread();

           myThread.start();
        //   myThread.start();

    System.out.println("Main thraed is runing");
    }
}
