import java.util.Scanner;

public class Armstrong{
    public  static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a range");
        int st=sc.nextInt();
        int end = sc.nextInt();
        range(st,end);
        System.out.println("------------------------------------------------");
        secondLargest(st,end);
        System.out.println("-------------------------------------------------");
        oddPrime(st,end);
        System.out.println("-------------------------------------------------");
        evenPrime(st,end);
        System.out.println("--------------------------------------------------");
        secondSmallest(st,end);
        System.out.println("---------------------------------------------------");

    }
    public  static void secondSmallest(int st,int end){
        int count=0;
        for(int i = st;i<=end;i++){
            if(isArmstrong(i)){
                count++;
                if(count==2){
                    System.out.println(i);
                }

            }

        }
    }
    public static void evenPrime(int st,int end){
        int count=0;
        for(int i = st;i<=end;i++){
            if(isArmstrong(i)){
                count++;
                if(count%2==0){
                    System.out.println(i);
                }

            }

        }
    }

    public static void oddPrime(int st,int end){
        int count=0;
        for(int i = st;i<=end;i++){
            if(isArmstrong(i)){
                count++;
                if(count%2!=0){
                    System.out.println(i);
                }

            }

        }
    }
     public static void secondLargest(int st ,int end){
        int count=0;
         for(int i = end;i>=st;i--){
             if(isArmstrong(i)){
                 count++;
                 if(count==2){
                     System.out.println(i);
                 }

             }

         }

     }

    public static void range(int st,int end){
        for(int i = st;i<=end;i++){
            if(isArmstrong(i)){
                System.out.println(i);
            }

        }
    }
    public static boolean isArmstrong(int n){
        int length =len(n);
        int num=n;
        int sum=0;
        while(num>0){
            int rem =num%10;
            int prod=1;
            for(int i =1;i<=length;i++){
                prod*=rem;
            }
            sum=sum+prod;
            num/=10;
        }
         return n==sum;


    }
    public static int len(int n){
        int count=0;
        while(n>0){
            count++;
            n/=10;
        }
        return count;
    }
}