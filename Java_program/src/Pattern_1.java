public class Pattern_1 {
    public static void nStarTriangle(int n) {
        for(int i=1;i<=n;i++){
            for(int j=n;j>=i;j--){
                if(j>i){
                    System.out.print(" ");
                }
                else{
                    System.out.print("*");
                }
            }


            System.out.println();
        }
    }

    public static void main(String[]args){
        int n=3;
        nStarTriangle(n);
    }
}
