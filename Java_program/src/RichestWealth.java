public class RichestWealth {
    public static void main(String[] args) {
        int [][] arr= {
                {1,5},
                {7,3},
                {3,5}
        };
        int count=0,max=0;
        for (int i = 0; i <arr.length ; i++) {
            for (int j = 0; j <arr[i].length ; j++) {
              count=count+arr[i][j];
            }
            if(max==count){
                max=count;
            } else if (max<count) {
               max=count;
            }
            count=0;
        }
        System.out.println(max);
    }
}
