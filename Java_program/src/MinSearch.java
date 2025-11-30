public class MinSearch {
    public static void main(String[] args) {
        int [] arr={13,24,8,3,19,2};
        int min=arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(min>arr[i]){
                min=arr[i];
            }
        }
        System.out.println("The minimum number "+min);
    }
}
