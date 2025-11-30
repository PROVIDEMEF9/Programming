public class BitMani {
    public static void main(String[] args) {
        int [] arr={2,2,1,1,1};
        int xor= 0;
        for (int i = 0; i < arr.length ; i++) {
            xor^=arr[i];
        }
        System.out.println(xor);
    }
}
