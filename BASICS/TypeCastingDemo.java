public class TypeCastingDemo {
    public static void main(String[] args) {
        System.out.println((int)'0');
        System.out.println((int) '2');
        System.out.println('2'-'0');
        char c='D';
        char c1=(char) (c+32);
        System.out.println(c1);
        char ch='A';
        if(ch>='A' && ch<='Z'){
            char c2=(char) (ch+32);
            System.out.println(c2);
        }
    }
}
