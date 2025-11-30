public class wordReverse {
    public static void main(String[] args) {
        String s="java is easy";
        String rev="";
        String res="";
        for(int i=0;i<s.length();i++){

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
