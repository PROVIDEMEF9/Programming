import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a range");
        int start= sc.nextInt();
        int end = sc.nextInt();
        System.out.println("Range-----");
        range(start,end);
        System.out.println("Second Largest------------");
        secondLargest(start,end);
        System.out.println("Second Smallest------");
        secondSmallest(start,end);
        System.out.println("odd prime-----------");
        oddPrime(start,end);
        System.out.println("even prime----------");
        evenPrime(start,end);




    }

    public static void range(int st,int end){
        for(int i=st;i<=end;i++){
            if(isPrime(i)){
                System.out.println(i);
            }
        }
    }

    public static  boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        for(int i=2;i<=n/2;i++){
            if(n%i==0){
                return false;

            }
        }
        return true;
    }

    public  static void secondLargest(int st,int end){
        int count=0;
        for(int i =end;i>=st;i--){
            if(isPrime(i)){
                count++;
                if(count==2){
                    System.out.println(i);
                    break;
                }
            }
        }
    }

    public static void secondSmallest(int st,int end){
        int count=0;
        for(int i=st;i<=end;i++){
            if(isPrime(i)){
                count++;
                if(count==2){
                    System.out.println(i);
                    break;
                }
            }
        }
    }

    public static void oddPrime(int st,int end){
        int count=0;
        for(int i=st;i<=end;i++){
            if(isPrime(i)){
                count++;
                if(count%2!=0){
                    System.out.println(i);

                }
            }
        }
    }

    public static void evenPrime(int st,int end){
        int count=0;
        for(int i=st;i<=end;i++){
            if(isPrime(i)){
                count++;
                if(count%2==0){
                    System.out.println(i);
                }
            }
        }
    }
}
