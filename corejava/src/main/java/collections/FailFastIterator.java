package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FailFastIterator {

    public static void main(String[] args){

        List<Integer> list=new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);

        Iterator<Integer> iterator=list.iterator();
        while(iterator.hasNext()){
           int number=iterator.next();

        if(number==20){
       list.remove(Integer.valueOf(20));
        }
    }
    }
}
