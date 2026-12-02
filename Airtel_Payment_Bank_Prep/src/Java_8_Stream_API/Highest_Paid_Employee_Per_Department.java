package Java_8_Stream_API;

import java.util.*;
import java.util.stream.Collectors;

public class Highest_Paid_Employee_Per_Department {
   static class Employee{
        String dept;
        String name;
        Integer salary;

        //constuctor
//        Employee(String dept, String name, Integer salary){
//            this.dept=dept;
//            this.name=name;
//            this.salary=salary;
//        }
        //method simple



    }

    public static void main(String[] args) {
        // A simple record to hold employee data
        record Employee (String dept, String name, Integer salary) {}
        List<Employee> employees=List.of(
                new Employee("Eng", "Asha",90000),
                new Employee("Eng", "Bob", 75000),
                new Employee("Eng", "Charlie", 60000),
                new Employee("Sales", "Diana", 55000),
                new Employee("Sales", "Eve", 45000),
                new Employee("HR", "Fosos", 30000)
        );

        //stream

       Map<String, String> toPaid=employees.stream()
               .collect(Collectors.groupingBy(
                       Employee::dept,
                       Collectors.collectingAndThen(
                               Collectors.maxBy(Comparator.comparingInt(Employee::salary)),
                               opt->opt.map(e->e.name()+"("+e.salary() +")")
                                       .orElse("N/A")
                       )
               ));

        System.out.println(toPaid);

    }
}
