import java.util.HashMap;
public class FrequentElement {
    public static void main(String[] args) {
        int [] arr ={1,4,2,5,1,4,4,6,4,4,4};
        HashMap <Integer,Integer> mp=new HashMap<>();
        for(int el:arr){
            if (!mp.containsKey(el)) {
                mp.put(el,1);
            } else{
                mp.put(el,mp.get(el)+1);
            }
        }
        System.out.println(mp.entrySet());
        int max=0,ansKey=0;
        for(var e:mp.entrySet()){
            if(max<e.getValue()){
                max=e.getValue();
                ansKey=e.getKey();
            }
        }
        System.out.printf("The key = %d and value = %d",ansKey,max);
    }
}
