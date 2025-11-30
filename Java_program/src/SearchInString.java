public class SearchInString {
    public static void main(String[] args) {
        String name="nancy";
        char target='c';
        int ans=character(name,target);
         if(ans==0){
             System.out.println("The character is not present");
         }else{
             System.out.println("The character "+target+" is present in position "+ans);
         }
    }
    public static int character(String name ,char target){
        for (int i = 0; i<name.length(); i++) {
            if(name.charAt(i)==target){
               return i+1;
            }
        }
        return 0;
    }
}
