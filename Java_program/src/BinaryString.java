public class BinaryString {

    public static int operationsBinaryString (String str)
    {
        if (str == "") {
            return -1;
        }
        int ans=str.charAt(0)-'0';
        for(int i=1;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='A'||ch=='B'||ch=='C'){
                switch (ch){
                    case 'A':
                        ans =ans&(str.charAt(i+1)-'0');
                        break;
                    case 'B':
                        ans=ans|(str.charAt(i+1)-'0');
                        break;
                    case 'C':
                        ans =ans^(str.charAt(i+1)-'0');
                }
            }

        }
        return ans;
    }


    public static void main (String[]args)
    {
        String str = "10C1A1B1C1C1B0A0";
        System.out.println (operationsBinaryString (str));
    }
}
