import java.util.Scanner;
class Rectangle3{
    int len,bread;
     Rectangle3(){
        System.out.println("This is Rectangle");
    }
  Rectangle3(int len,int bread){
      this.len=len;
      this.bread=bread;
  }

  public void area(){
      int area = len*bread;
      System.out.println("The area of rectangle = "+area);
  }

}

class Cuboid extends Rectangle3{
    public int height;
    Cuboid(int len,int width,int height){
        super(len,width);
        this.height=height;
    }

    public void surfaceArea(){
        int result=2*len*bread+2*len*height+2*height*bread;
        System.out.println("The surface area of cuboid = "+result);
    }

}

public class Inheritance2 {
    public static void main(String[] args) {
     Rectangle3 rec= new Rectangle3(3,5);
     rec.area();
     Cuboid c= new Cuboid(6,2,3);
     c.surfaceArea();


    }
}
