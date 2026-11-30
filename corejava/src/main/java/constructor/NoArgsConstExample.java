package constructor;

class Employer{

    String name;
    int age;

    Employer(){
        name="jan";
        age=90;
    }
}
public class NoArgsConstExample {

    public static void main(String[] args){

        Employer employer=new Employer();
        System.out.println(employer.name);
        System.out.println(employer.age);

    }
}
