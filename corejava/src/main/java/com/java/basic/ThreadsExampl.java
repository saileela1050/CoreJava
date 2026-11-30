package com.java.basic;

class Shared{

    synchronized void waitMethod(){
        try{
            System.out.println("Thraed waiting");
            wait();
            System.out.println("thread resumed");
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }

    synchronized void notifyMethod(){
        System.out.println("sending notifcation");
        notify();
    }

}
public class ThreadsExampl {

    public static void main(String[] args) throws InterruptedException {

        Shared shared=new Shared();
        Thread t1=new Thread(shared::waitMethod);
        Thread t2=new Thread(shared::notifyMethod);
        t1.start();
        t2.run();
        Thread.sleep(1000);
        synchronized (shared) {
            shared.notify();
        }
        t1.join();
    }
}
