import java.util.HashMap;

public class Mapping {
    public static void main(String[] args) {
        HashMap<String,Integer> mp =new HashMap<>();
        mp.put("Akash",21);
        mp.put("Yash",16);
        mp.put("Lav",17);
        mp.put("Rishika",19);
        mp.put("Harry",18);
        System.out.println(mp.get("Akash"));
        mp.put("Akash",25);
        System.out.println(mp.get("Akash"));
        mp.remove("Rishika");
        System.out.println(mp.get("Rishika"));
        System.out.println(mp.containsKey("Lav"));
        System.out.println(mp.containsKey("Rishika"));
        mp.putIfAbsent("Yashika",30);
        System.out.println(mp.keySet());
        System.out.println(mp.entrySet());
        System.out.println(mp.values());

    }
}
