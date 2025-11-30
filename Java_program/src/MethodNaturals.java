public class MethodNaturals {

 static int naturals(int num){
      int sum=0;
    for(int i=1;i<=num;i++){
         sum=sum+i;
    }
      return sum ;
}
    public static void main(String[] args) {
int n= naturals(6);
        System.out.println(n);
    }
}
