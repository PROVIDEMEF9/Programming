public class Rat_race {
    public static int solve (int r, int unit, int arr[], int n)
    {
        int num=r*unit;
        int count=0;
        int sum=0;
        if(arr==null){
            return -1;
        }
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
            count++;
            if(sum>=num){
                return  count;
            }
        }
        return 0;
    }



    public static void main (String[]args)
    {
        int r=25;
        int unit=2;
        int n=8;
        int [] arr=null;
        System.out.println (solve (r, unit, arr, n));
    }
}
