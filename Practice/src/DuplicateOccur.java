public class DuplicateOccur {
    public static void main(String[] args) {
        String s="Hello world";
        char [] str=s.toCharArray();

        int count;
        for(int i=0;i<str.length;i++){
           count=1;
            if(str[i]>='1'&& str[i]<='9'){
                continue;
            }
            for(int j=i+1;j<str.length;j++){
                if(str[i]==str[j]){
                    count++;
                    str[j]=(char)(count+'0');
                }
            }
            if(count>1){
                str[i]='1';
            }
        }
        System.out.println(new String(str));
    }
}
