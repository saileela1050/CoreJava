package constructor;

class Emps1{
    String name;
    int age;

    Emps1(String name,int age){
        this.name=name;
        this.age=age;

    }
 Emps1(Emps1 emp){
        this.name=emp.name;
        this.age=emp.age;
 }
}
public class CopyConstructor {

    public static void main(String[] args){

        Emps1 emp=new Emps1("heuo",19);
        Emps1 emps=new Emps1(emp);

        System.out.println(emps.name);
        System.out.println(emps.age);


    }
}
