public class LinearSearch {
    public static void main(String[] args) {
        int arr[] = {1, 2, 13, 4, 5};
        int target = 13;
        int ans = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                ans = i;
            }
        }
        if (ans == 0) {
            System.out.println("element does not exist");
        } else {
            System.out.println("The element " + target + " found at the position " + (ans+1));
        }
    }
}
