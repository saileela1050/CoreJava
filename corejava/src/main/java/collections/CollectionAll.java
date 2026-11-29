package collections;


import java.util.*;

public class CollectionAll {

    public static void main(String[] args){

        List<String> names=new ArrayList<>();
        names.add("Rahul");
        names.add("Rahul");
        names.add("Ravi");
        names.add("Zami");
        names.add(null);


        System.out.println("List:"+names);


        Set<Integer> set=new HashSet<>();
        set.add(10);
        set.add(10);
        set.add(20);
        set.add(90);
        set.add(null);
        set.add(null);

        System.out.println("Set:"+set);

        Map<Integer,String> maps=new HashMap<>();
        maps.put(5,"ravi");
        maps.put(5,"yam");
        maps.put(4,"yam");
        maps.put(1,"rahul");
        maps.put(3,"sai");
        maps.put(null,null);
        maps.put(null,"lo");

        System.out.println("Map:"+maps);
    }
}
