public class MIssingVowel {
    public static void main(String[] args) {
        String s="aeiouAEIOU";
        String str="India";
        String res="";
        for (int i=0;i<s.length();i++){
            if(!str.contains(s.charAt(i)+"")){
                res+=s.charAt(i);
            }
        }
        System.out.println(res);
    }
}
