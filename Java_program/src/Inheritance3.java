class Base{
    Base(){
        System.out.println("Hi I am Base");
    }
}

class Derived1 extends Base{
    Derived1(){
        System.out.println("Hi I am Derived1");
    }
}

class Derived2 extends  Base{
    Derived2(){
        System.out.println("Hi I am Derived2");
    }
}
public class Inheritance3 {
    public static void main(String[] args) {
        Derived2 obj=new Derived2();
    }
}
