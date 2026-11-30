package threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorThread {

    public static void main(String[] args){

        ExecutorService executorService= Executors.newFixedThreadPool(2);
        for(int i=1;i<=5;i++){
            int task=i;
            executorService.submit(()->{
                System.out.println("Task"+task+"-"+Thread.currentThread().getName());

        });
    }
    executorService.shutdown();
}
}