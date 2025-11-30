
public class SumOfNumbers {
    public static void main(String[] args) {
      int rem,digit=0,sum=0,ans;
      int num=199;
      while(num!=0){
           rem =num%10;
           digit=digit+rem;
           num=num/10;
      }
        System.out.println(digit);
          while (digit >9) {
              rem = digit % 10;
              digit = digit / 10;
              digit=digit+ rem;




          }

            System.out.println(digit);
    }


}
