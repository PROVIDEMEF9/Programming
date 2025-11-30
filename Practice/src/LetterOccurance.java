public class LetterOccurance {
    public static void main(String[] args) {
        String s="javaiseasy";
        char [] str=s.toCharArray();
        int count;
        for(int i=0;i<str.length;i++){
             count=1;
             if(str[i]=='\u0000')continue;
             for(int j=i+1;j<str.length;j++){
                 if(str[i]==str[j]){
                     count++;
                     str[j]='\u0000';
                 }
             }
            System.out.println(str[i]+"="+count);
        }
    }
}
