import java.util.Scanner;
public class Employees {
    int salary;
    String name;
    int getSalary(int sal){
        salary=sal;
        return salary;
    }

    String getName(){
        return name;
    }

    void setName(String name){
        this.name =name;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employees emp=new Employees();
        emp.setName("Nancy");
        System.out.println("The name of the employee is "+emp.getName());
        System.out.println("The salary of the employee is "+emp.getSalary(2500000));
    }
}
