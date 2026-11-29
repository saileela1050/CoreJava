package java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Emp{

    String name;
    String department;

    Emp(String name,String department){
        this.name=name;
        this.department=department;
    }
}
public class Employees
{

    public static void main(String[] args){

        List<Emp> empList= Arrays.asList(new Emp("rabi","hyy"),
                new Emp("ravi","jhy"),
                new Emp("gti","hfrr")
                );

        Map<String,List<Emp>> result=empList.stream().collect(Collectors.groupingBy(e->e.department));

       result.forEach((department,list)->{
           System.out.println(department+":");
           list.forEach(e->System.out.println(e.name+""));
           System.out.println();
       });


    }

}
