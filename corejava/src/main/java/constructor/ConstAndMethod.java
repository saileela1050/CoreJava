package constructor;

class Persons{

    String name;
    Persons(String name){
        this.name=name;
    }
    void display(){
        System.out.println("Employee Name:"+name);
    }
}
public class ConstAndMethod {

    public static void main(String[] args){
        Persons persons=new Persons("fgt");
        persons.display();
    }
}
