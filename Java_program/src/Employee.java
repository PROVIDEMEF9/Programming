import java.util.Scanner;
class Employee1{
    int a,b;
    void salary(int sal){
        System.out.println("The salary of employee = "+sal);
    }
    int getSalary(int salary){
        return salary;
    }

    void name(String name){
        System.out.println("The name of employee = "+name);
    }

    String getName(String n){
        return n;
    }

    String setName(String name){
        String n= "Vaasu";
        return n;
    }
    void cal(){
        System.out.println("The sum  ");
        System.out.println(a+b);
    }
}
public class Employee {
    public static void main(String[] args) {

        int sal = 1000000;
        String name = "Nancy";
        Employee1 emp = new Employee1();
        emp.salary(sal);
        System.out.println("The get name = "+emp.getName(name));
        emp.name(name);
        System.out.println("The get salary = "+emp.getSalary(sal));
        System.out.println("The set name = "+emp.setName(name));
     emp.a=10;
     emp.b=10;
     emp.cal();
}}
