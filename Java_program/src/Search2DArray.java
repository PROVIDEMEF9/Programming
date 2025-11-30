import java.util.Arrays;

public class Search2DArray {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {8, 9, 7}
        };
        int target = 5;
        int[] ans = SearchArray(arr, target);
        System.out.println(Arrays.toString(ans));
    }
    public static int [] SearchArray(int[][]arr,int target){
        for (int i = 0; i < arr.length ; i++) {
            for (int j = 0; j <arr[i].length ; j++) {
                if(arr[i][j]==target){
                    return new int[]{i+1,j+1};
                }
            }

        }
        return new int[]{0,0};
    }
}
