class Cylinder1{
    int height;
    int radius;
    Cylinder1(int height,int radius){
        this.height=height;
        this.radius=radius;
    }
     void area(){
         double area=2*3.14*radius*height+2*3.24*radius*radius;
         System.out.println("The surface area of cylinder : "+area);
     }
     void vol(){
         double vol=3.14*radius*height*height;
         System.out.println("The volume of cylinder : "+vol);
     }

}

public class CylinderConstructor {
    public static void main(String[] args) {
        Cylinder1 cy= new Cylinder1(2,5);
        cy.area();
        cy.vol();
    }
}
