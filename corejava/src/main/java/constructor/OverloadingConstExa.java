package constructor;

class Empo{

    String name;
    int age;
    double salary;

    Empo(){
       name="Unknwon";
       age=0;
       salary=0;
    }

    Empo(String name,int age){
        this.name=name;
        this.age=age;
    }
    Empo(String name,int age,double salary){
        this.name=name;
        this.age=age;
        this.salary=salary;
    }
void display(){
        System.out.println(name +" "+age+" "+salary);
}
}
public class OverloadingConstExa {

    public static void main(String[] args){


        Empo empo=new Empo();
        Empo empo1=new Empo("sai",19);
        Empo empo2=new Empo("sai",8,2000);
        empo.display();
        empo1.display();
        empo2.display();

    }
}
