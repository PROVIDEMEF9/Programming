import java.sql.SQLOutput;

public class IndexValues {
    public static void main(String[] args) {
        String s="banana";
        String str="";
        for(int i=0;i<s.length();i++){
            if(!str.contains(s.charAt(i)+"")){
                System.out.print(s.charAt(i)+" = ");
            }

            for(int j=i;j<s.length();j++){
                if(s.charAt(i)==s.charAt(j)){
                    if(!str.contains(s.charAt(i)+"")){
                        System.out.print(j +" ");
                    }


                }
            }
            if(!str.contains(s.charAt(i)+"")) {
                str += s.charAt(i);
            }

            System.out.println();
        }
    }
}
