public class Compressed {
    public static void main(String[] args) {
        int count=1;
        String str="aaabbbbccddee";
        String ans =" "+str.charAt(0);
        for (int i = 1; i < str.length(); i++) {
            char curr=str.charAt(i);
            char prev=str.charAt(i-1);
            if(curr==prev){
                count++;
            }else{
                if(count>1){
                    ans +=count;
                    ans +=str.charAt(i);
                    count=1;
                }

            }
        }
        if(count>1){
            ans+=count;
        }

        System.out.print(ans);


    }
}
