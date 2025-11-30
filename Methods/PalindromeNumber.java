import java.util.Scanner;

public class PalindromeNumber {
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
        System.out.println("odd palindrome-----------");
        oddPalindrome(start,end);
        System.out.println("even palindrome----------");
        evenPalindrome(start,end);
    }

    public static void range(int st,int end){
        for(int i=st;i<=end;i++){
            if(isPalindrome(i)){
                System.out.println(i);
            }
        }
    }
    public static boolean isPalindrome(int n){
        int pal=0;
        int num=n;
        while(num>0){
            int rem =num%10;
            pal=pal*10+rem;
            num/=10;
        }
        return n==pal;
    }

    public  static void secondLargest(int st,int end){
        int count=0;
        for(int i =end;i>=st;i--){
            if(isPalindrome(i)){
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
            if(isPalindrome(i)){
                count++;
                if(count==2){
                    System.out.println(i);
                    break;
                }
            }
        }
    }

    public static void oddPalindrome(int st,int end){
        int count=0;
        for(int i=st;i<=end;i++){
            if(isPalindrome(i)){
                count++;
                if(count%2!=0){
                    System.out.println(i);

                }
            }
        }
    }

    public static void evenPalindrome(int st,int end){
        int count=0;
        for(int i=st;i<=end;i++){
            if(isPalindrome(i)){
                count++;
                if(count%2==0){
                    System.out.println(i);
                }
            }
        }
    }



}
