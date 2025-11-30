public class UniqueChar {
    public static void main(String[] args) {
        String s1="jspiders";
        for(int i=0;i<s1.length();i++){
            char ch =s1.charAt(i);
            for(int j=i+1;j<s1.length();j++){
                if(ch==s1.charAt(j)){
                    s1=s1.replace(ch+"","");
                }
            }
        }
        System.out.println(s1);

    }
}
