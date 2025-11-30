public class Cellphone {
    void ring(){
        System.out.println("The cellphone is ringing....");
    }

    void vibrate(){
        System.out.println("The cellphone is vibrating...");
    }

    public static void main(String[] args) {
        Cellphone cell = new Cellphone();
        cell.ring();
        cell.vibrate();

    }
}
