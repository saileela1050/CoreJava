package constructor;
class Employers{

    String name;
    int age;

    Employers(String name,int age){
        this.name=name;
        this.age=age;
    }
}
public class ParamExample {

    public static void main(String[] args){
        Employers employers=new Employers("fish",90);
        System.out.println(employers.name);
        System.out.println(employers.age);


    }
}
