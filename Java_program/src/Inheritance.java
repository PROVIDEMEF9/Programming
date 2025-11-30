class Lion{
    void roar(){
        System.out.println("Lion roars");
    }
}

class Cat extends Lion{
    void meow(){
        System.out.println("Cat meows");
    }
}
public class Inheritance {
    public static void main(String[] args) {
        Lion l= new Lion();
        Cat c= new Cat();
        l.roar();
        c.meow();
        c.roar();
    }
}
