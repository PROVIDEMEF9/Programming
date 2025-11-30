public class Parameters {
    public static void main(String[] args) {
        String personalised=myGreet("nancy singh");
        System.out.println(personalised);

        String message = greet();
        System.out.println(message);
    }

     static String greet() {
        String greeting ="hello How are you";
        return greeting;
    }

    static String myGreet(String name) {
        String message ="Hello "+name;
        return message;
    }
}
