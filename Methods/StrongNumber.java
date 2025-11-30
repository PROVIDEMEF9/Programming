import java.util.Scanner;

public class StrongNumber {
    public static void main(String[] args){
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
        System.out.println("odd -----------");
        oddStrong(start,end);
        System.out.println("even ----------");
        evenStrong(start,end);
    }

    public static void range(int st,int end){
        for(int i=st;i<=end;i++){
            if(isStrong(i)){
                System.out.println(i);
            }
        }
    }

    public static boolean isStrong(int n){
        int num=n; int sum=0;
        while(num>0){
            int rem =num%10;
            int prod=1;
            for(int i=rem;i>=1;i--){
                prod*=i;
            }
            num/=10;
            sum+=prod;
        }
        return sum==n;
    }

    public  static void secondLargest(int st,int end){
        int count=0;
        for(int i =end;i>=st;i--){
            if(isStrong(i)){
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
            if(isStrong(i)){
                count++;
                if(count==2){
                    System.out.println(i);
                    break;
                }
            }
        }
    }

    public static void oddStrong(int st,int end){
        int count=0;
        for(int i=st;i<=end;i++){
            if(isStrong(i)){
                count++;
                if(count%2!=0){
                    System.out.println(i);

                }
            }
        }
    }

    public static void evenStrong(int st,int end){
        int count=0;
        for(int i=st;i<=end;i++){
            if(isStrong(i)){
                count++;
                if(count%2==0){
                    System.out.println(i);
                }
            }
        }
    }
}
