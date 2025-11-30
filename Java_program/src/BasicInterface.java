interface Animal1{
    void eats();
    void sleep();

}

class Monkey{
    public void jump(){
        System.out.println("The monkey is jumping");
    }
    public void bite(){
        System.out.println("The monkey bites when it feels in danger");
    }
}

class Human extends Monkey implements Animal1{
    public void eats(){
        System.out.println("Human eats");
    }
    public void sleep(){
        System.out.println("Human sleeps");
    }

    @Override
    public void bite() {
        System.out.println("The human bites");
    }

    @Override
    public void jump() {
        System.out.println("The human jumps");
    }
}
public class BasicInterface {
    public static void main(String[] args) {
        Human h=new Human();
        h.eats();
        h.sleep();
        h.bite();
        h.jump();
    }
}
