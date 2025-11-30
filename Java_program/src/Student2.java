import java.util.Scanner;
import java.lang.Exception;
import java.io.*;
class InvalidAgeException extends Exception{
    public String toString(){
        return "This is age exception";
    }

    public String getMessage(){
        return "Age either less than 21 or greater than 15 ";
    }
}

class InvalidNameException extends Exception{
    public String toString(){
        return "This is Name exception";
    }

    public String getMessage(){
        return "There should not be digit or special character";
    }
}
class Student{
    String name;
    int roll;
    int age;
    String course;
    public Student(String name ,int roll, int age,String course){
        this.name=name;
        this.age=age;
        this.course=course;
        this.roll=roll;

    }

    public void year() throws InvalidAgeException{
        if(age>=15 && age<=21){
            System.out.println(age);

        }else {
            throw new InvalidAgeException();
        }
    }

    public void Naam()throws InvalidNameException{
        for (int i = 0; i < name.length() ; i++) {
            if(Character.isDigit(name.charAt(i))){
                throw new InvalidNameException();
            }
        }
        System.out.println(name);
    }
}

public class Student2 {
    public static void main(String[] args) {
    Student s= new Student("Nancy",259,22,"MCA");
    try{
        s.Naam();
        s.year();

    }catch (Exception e){
        System.out.println(e.getMessage());
    }
        System.out.println("Code Executed.....");
    }
}