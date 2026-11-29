package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Employe implements java.lang.Comparable<Employe> {
    int id;
    String name;

    Employe(int id,String name){
        this.id=id;
        this.name=name;
    }

    @Override
    public int compareTo(Employe other){
        return Integer.compare(this.id,other.id);
    }
    public String toString(){
        return id+":" +name;
    }
}

public class Comparable {

    public static void main(String[] args){

        List<Employe> list=new ArrayList<>();

        list.add(new Employe(10,"sai"));
        list.add(new Employe(4,"leela"));
        list.add(new Employe(1,"jyoti"));

        Collections.sort(list.reversed());
        list.forEach(System.out::println);

    }
}
