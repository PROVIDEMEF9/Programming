public class BinarySearch {
    public static void main(String[] args) {
        int [] arr={1,2,3,4,5,6,7,10,22,66,78};
        int target=10;
        binary(arr,target);
    }
    public static void binary(int [] arr,int target){
        int start=0;
        int end=arr.length-1;
        if(start>end){
            System.out.println("element not found");
        }
        while(start<=end){
            int mid=(start+end)/2;
            if(arr[mid]>target){
                end=mid-1;
            } else if (arr[mid]==target) {
                System.out.println(mid);
                break;

            }else{
                start=mid+1;
            }
        }

    }
}
