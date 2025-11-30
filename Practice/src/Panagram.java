public class Panagram {
    public static void main(String[] args) {
        String s="a quick brow fox jumps over the lazy dog";
        boolean flag=true;
        for(char ch='a';ch<='z';ch++){
            if(!s.contains(ch+"")){
                System.out.println("It is not a panagram");
                flag=false;
                break;
            }
        }
        if(flag){
            System.out.println("It is a panagram");
        }

    }
}
