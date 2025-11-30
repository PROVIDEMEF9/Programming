public class CharacterOccurance {
    public static void main(String[] args) {
        String s1="Java";
        String s2="";
        while(s1.length()>0){
          char ch=s1.charAt(0);
          s2=s1.replace(ch+"","");
          int occur=s1.length()-s2.length();
          System.out.println(ch+" = "+occur);
          s1=s2;
        }
    }
}
