public class SentenceReverse {
    public static void main(String[] args) {
        String s ="Java is easy";
        String rev="";
        String res="";
        for(int i=s.length()-1;i>=0;i--){

            if(s.charAt(i)!=' '){
                rev+=s.charAt(i);
            } else{
                for(int j=rev.length()-1;j>=0;j--){
                    res+=rev.charAt(j);
                }
                res+=' ';
                rev="";
            }
        }
        for(int j=rev.length()-1;j>=0;j--){
            res+=rev.charAt(j);
        }

        System.out.println(res);
    }
}
