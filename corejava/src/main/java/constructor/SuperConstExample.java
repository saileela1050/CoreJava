package constructor;

class Person{

    Person(){
        System.out.println("Parent Constructor");
    }
}
class Child extends Person{

    Child(){
        super();
        System.out.println("Child Constructor");
    }
}
public class SuperConstExample {

    public static void main(String[] args){

        Child child=new Child();
    }
}
