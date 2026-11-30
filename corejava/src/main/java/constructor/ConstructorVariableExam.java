package constructor;

class Employe{

    String name;
    int age;

    Employe(){
        name="Leela";
        age=29;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
}
public class ConstructorVariableExam {

    public static void main(String[] args){

        Employe emp=new Employe();
        emp.display();

    }
}
