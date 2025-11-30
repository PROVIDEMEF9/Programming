public class Anagram {
    public static void main(String[] args) {
        String s1="dog";
        String s2="god";
        s1=s1.toLowerCase();
        s2=s2.toLowerCase();
        boolean flag;
        while(true){
            if(s1.length()!=s2.length()){
                flag=false;
                break;
            }
            if(s1.length()==0 && s2.length()==0){
                flag=true;
                break;
            }
            char c = s1.charAt(0);

            s1 = s1.replace(c + "", "");
            s2 = s2.replace(c + "", "");

        }
        if(flag){
            System.out.println("Is anagram");
        } else{
            System.out.println("is not anagram");
        }
    }
}
