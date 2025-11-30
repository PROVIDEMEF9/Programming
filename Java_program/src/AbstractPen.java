abstract class Pen{
    abstract void write();
    abstract  void refill();
}

class FountainPen extends Pen{
   public  void write(){
       System.out.println("I write with fountain pen");
    }
    public void refill(){
        System.out.println("I used Fountain pen refill");
    }
    public void nib(){
        System.out.println("Fountain pen have thicker nib");
    }
}
public class AbstractPen {
    public static void main(String[] args) {
        FountainPen f=new FountainPen();
        f.write();
        f.refill();
        f.nib();
    }
}
