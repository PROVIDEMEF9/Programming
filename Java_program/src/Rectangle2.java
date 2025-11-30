class Conrect{
    double width,height,depth;
    Conrect(){
        width =10;
        height=2;
        depth=3;
    }
    double area(){
        return  width*height*depth;
    }
}
public class Rectangle2 {
    public static void main(String[] args) {
        double vol;
        Conrect con= new Conrect();
        vol=con.area();
        System.out.println(vol);

    }
}
