public class RemoveVowel {
    public static void main(String[] args) {
        String s="java is easy";
        s=s.toLowerCase();
        char [] str =s.toCharArray();
        String res="";
        for(int i=0;i< str.length;i++){
            if(str[i]=='a'||str[i]=='e'||str[i]=='i'||str[i]=='o'||str[i]=='u'){
                continue;
            }
            res+=str[i];
        }
        System.out.println(res);
    }
}
