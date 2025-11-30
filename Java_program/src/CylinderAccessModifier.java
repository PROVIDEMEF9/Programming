import java.util.Scanner;
class Cylinder{
    private int radius;
    private int height;

      void setHeight(int height){
        this.height=height;

    }

    int getHeight(){
        return height;
    }

    void setRadius(int radius){
        this.radius=radius;
    }

    int getRadius(){
          return radius;
    }
}

public class CylinderAccessModifier {
    public static void main(String[] args) {
      Cylinder cy= new Cylinder();
      double pi=3.14;
      cy.setHeight(4);
      int h=cy.getHeight();
      cy.setRadius(2);
      int r= cy.getRadius();
      double area=2*3.14*r*h+2*3.24*r*r;
      double vol=3.14*r*r*h;
        System.out.println("The surface area of cylinder : "+area);
        System.out.println("The volume of cylinder : "+vol);
    }
}
