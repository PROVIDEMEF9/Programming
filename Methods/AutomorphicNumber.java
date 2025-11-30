import java.util.Scanner;

public class AutomorphicNumber {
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
        oddAutomorphic(start,end);
        System.out.println("even ----------");
        evenAutomorphic(start,end);
    }

    public static void range(int st,int end){
        for(int i=st;i<=end;i++){
            if(isAutomorphic(i)){
                System.out.println(i);
            }
        }
    }

    public static boolean isAutomorphic(int n){
        int num=n;
        int s=num*num;
        while(num>0){
            if((num%10)!=(s%10)){
                return false;
            }
            n/=10;
            s/=10;
        }
        return true;
    }


    public  static void secondLargest(int st,int end){
        int count=0;
        for(int i =end;i>=st;i--){
            if(isAutomorphic(i)){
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
            if(isAutomorphic(i)){
                count++;
                if(count==2){
                    System.out.println(i);
                    break;
                }
            }
        }
    }

    public static void oddAutomorphic(int st,int end){
        int count=0;
        for(int i=st;i<=end;i++){
            if(isAutomorphic(i)){
                count++;
                if(count%2!=0){
                    System.out.println(i);

                }
            }
        }
    }

    public static void evenAutomorphic(int st,int end){
        int count=0;
        for(int i=st;i<=end;i++){
            if(isAutomorphic(i)){
                count++;
                if(count%2==0){
                    System.out.println(i);
                }
            }
        }
    }
}
