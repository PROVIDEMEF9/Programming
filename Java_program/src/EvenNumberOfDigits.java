public class EvenNumberOfDigits {
    public static void main(String[] args) {
        int [] arr= {437,315,322,431,686,264,442};
        int num,digit=0,count=0;
        for (int i = 0; i < arr.length; i++) {
            num=arr[i];
            while(num!=0){
                int rem=num%10;
                digit++;
                num=num/10;
            }
            if(digit%2==0){
                count++;
            }
        }
        System.out.println(count);
    }
}
