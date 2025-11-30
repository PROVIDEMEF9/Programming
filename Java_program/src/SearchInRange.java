public class SearchInRange {
    public static void main(String[] args) {
        int arr[]={18,12,-7,4,3,28,16};
        int target=4;
        int ans=range(arr,target);
        if(ans!=0){
            System.out.println("the position "+ans);
        }else {
            System.out.println("Element not found");
        }
    }
    public static int range(int [] arr,int target){
        for (int i = 1; i <=4 ; i++) {
            if(arr[i]==target){
                return i+1;
            }
        }
        return 0;
    }

}
