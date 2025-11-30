import java.util.Scanner;

public class PerfectNumber {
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
        System.out.println("odd perfect-----------");
        oddPerfect(start,end);
        System.out.println("even perfect----------");
        evenPerfect(start,end);

    }

    public static void range(int st,int end){
        for(int i=st;i<=end;i++){
            if(isPerfect(i)){
                System.out.println(i);
            }
        }
    }

    public static boolean isPerfect(int n){
        int sum=0;
        for(int i=1;i<=n/2;i++){
            if(n%i==0){
                sum+=i;
            }
        }
        return sum==n;
    }

    public  static void secondLargest(int st,int end){
        int count=0;
        for(int i =end;i>=st;i--){
            if(isPerfect(i)){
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
            if(isPerfect(i)){
                count++;
                if(count==2){
                    System.out.println(i);
                    break;
                }
            }
        }
    }

    public static void oddPerfect(int st,int end){
        int count=0;
        for(int i=st;i<=end;i++){
            if(isPerfect(i)){
                count++;
                if(count%2!=0){
                    System.out.println(i);

                }
            }
        }
    }

    public static void evenPerfect(int st,int end){
        int count=0;
        for(int i=st;i<=end;i++){
            if(isPerfect(i)){
                count++;
                if(count%2==0){
                    System.out.println(i);
                }
            }
        }
    }
}
