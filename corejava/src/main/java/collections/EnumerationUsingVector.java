package collections;

import java.util.Enumeration;
import java.util.Vector;

public class EnumerationUsingVector {

    public static void main(String[] args){

        Vector<String> names=new Vector<>();
        names.add("Ravi");
        names.add("janu");
        names.add("Rami");
        names.add("Chinn");
        names.add("Kavi");

        Enumeration<String> enumeration=names.elements();
        while(enumeration.hasMoreElements()){
            System.out.println(enumeration.nextElement());
        }

    }
}
