public class CountWords {
    public static void main(String[] args) {
        String s="Java is very easy";
        int count=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==' '||i==s.length()-1){
                count++;
            }
        }
        System.out.println(count);
    }
}
