public class BiggestSubString {
    public static void main(String[] args) {
        String s="Malayalam";
        int max=Integer.MIN_VALUE;
        String res="";
        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<s.length();j++){
                String str=s.substring(i,j+1);
                if(subPal(str)){
                    if(max<str.length()){
                        max=str.length();
                        res=str;
                    }
                }

            }

        }
        System.out.println(res);

    }

    public static boolean subPal(String s){
        int i=0;
        int j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
