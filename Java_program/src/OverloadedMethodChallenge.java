public class OverloadedMethodChallenge {
    static double convertToCentimeters(int inches){
        double centi=2.54*inches;
        return centi;
    }

    static double convertToCentimeters(int feet,int inches){
        int inch= (12*feet)+inches;
        return convertToCentimeters(inch);
    }
    public static void main(String[] args) {
        double centimeter=convertToCentimeters(6,00);
        System.out.println("The feet and inches into centimeter ="+centimeter);
    }
}
