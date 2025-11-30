public class CeilingBinarySearch {
    public static void main(String[] args) {
        int [] arr={2,3,9,9,14,16,18};
        int s=0,target=15;
        int e= arr.length-1;

        while(s<=e){
                int mid=(s+e)/2;
                if(target>arr[mid]){
                    s=mid+1;
                }else if(target==arr[mid]){
                     System.out.println(arr[mid]);
                }else{
                    e=mid-1;
                }
            }
        System.out.println(arr[s]);


    }
}
