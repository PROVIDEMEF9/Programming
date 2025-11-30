public class CountPairs {
    public static void main(String[] args) {
        String s="aaaa";
        String key="aaa";
        int count=0;
        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<s.length();j++){
                String str=s.substring(i,j+1);
                if(key.equals(str)){
                    count++;
                }
            }
        }
        System.out.println(key+" = "+count);
    }
}
