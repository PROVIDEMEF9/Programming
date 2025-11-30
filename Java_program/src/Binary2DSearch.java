public class Binary2DSearch {
    public static void main(String[] args) {
        int [][] arr={
                {10,20,30,40},
                {15,25,35,45},
                {28,29,37,49},
                {33,34,38,50}
        };
        int target=1;
        int r=0;
        int c=arr.length-1;

        while(r<arr.length && c>0){

            if(target==arr[r][c]){
                System.out.print(r+" "+c);
            }
            if(target<arr[r][c]){
                c--;
            }else{
                r++;
            }

        }
        if(r> arr.length && c<0){
            System.out.println("Element does not exist");
        }

    }
}
