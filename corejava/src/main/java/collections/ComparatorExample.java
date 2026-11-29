package collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Employee{
    int id;
    String name;
    int salary;

Employee(int id,String name,int salary) {
    this.id = id;
    this.name = name;
    this.salary = salary;
}
public String toString() {
    return id + ":" + name + ":" + salary;
}
}
public class ComparatorExample {

    public static void main(String[] args){

List<Employee> list=new ArrayList<>();
   list.add(new Employee(1,"gue",3000));
        list.add(new Employee(2,"Zay",9000));
        list.add(new Employee(3,"babu",15000));
        Comparator<Employee> salaryComparator=
                (e1,e2)->Integer.compare(e1.salary,e2.salary);
       list.sort(salaryComparator);
       // list.sort(salaryComparator.reversed());
      //  list.sort(Comparator.comparing(e->e.name));

        list.forEach(System.out::println);



    }
}
