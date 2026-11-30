package threads;

public class ChangeMain {

    public static void main(String[] args){

        Thread.currentThread().setName("MyMainThread");

        System.out.println(Thread.currentThread().getName());
    }
}
