interface TVRemote{
    void display();
}
 interface SmartTVRemote extends TVRemote{
    void smartDisplay();

 }

 class TV implements TVRemote {
   public void display(){
       System.out.println("IT IS TV DISPLAY");
    }
 }

 class Smart implements SmartTVRemote{
    public void smartDisplay(){
        System.out.println("The smart TV");
    }

    public void display(){
        System.out.println("The smart display");
    }
 }

public class InterfaceTV {
    public static void main(String[] args) {
     TV obj= new TV();
     obj.display();
     Smart sm = new Smart();
     sm.display();
     sm.smartDisplay();



    }
}
