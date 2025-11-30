import java.util.HashMap;
public class ValidAnagram {
    static HashMap<Character,Integer> map(String s){
        HashMap<Character,Integer> mp=new HashMap<>();
        for (int i =0;i<s.length();i++){
            char ch =s.charAt(i);
            if(!mp.containsKey(ch)){
                mp.put(ch,1);
            } else{
                mp.put(ch,mp.get(ch)+1);
            }
        }
        return mp;
    }
    public static boolean anagram(String s,String t){
        if(s.length() != t.length()){
            return false;
        }
        HashMap <Character,Integer> mp1=map(s);
        HashMap <Character,Integer> mp2=map(t);
        if(mp1.equals(mp2)){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        String s="silent";
        String t="listen";
        boolean ans =anagram(s,t);
        System.out.println(ans);
    }
}
