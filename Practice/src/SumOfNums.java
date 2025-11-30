public class SumOfNums {
    public static void main(String[] args) {
        int sum=0;
        String s="Ram@1234";
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='0'&&s.charAt(i)<='9'){
                int num=s.charAt(i)-'0';
                sum+=num;
            }
        }
        System.out.println(sum);
    }
}
