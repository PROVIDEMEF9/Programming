//
//Given a string, say S, print it in reverse manner eliminating the repeated characters and spaces.
//
//Example 1:
//
//Input: S = "GEEKS FOR GEEKS"
//Output: "SKEGROF"
//
//Example 2:
//
//Input: S = "I AM AWESOME"
//Output: "EMOSWAI"
//
//
//Your Task:
//You don't need to read input or print anything. Your task is to complete the function reverseString() which takes a string S as input parameter and returns a modified string.
//
//
//Expected Time Complexity: O(|S|), where |S| denotes length of string.
//Expected Auxiliary Space: O(1).




public class StringReversal {
    public static void main(String[] args) {

    }
}
class Solution {
    public String reverseString(String s) {
        char []  ch =s.toCharArray();
        String res="";

        for(int i=ch.length-1;i>=0;i--){
            if(ch[i]=='\u0000')continue;
            for(int j=i-1;j>=0;j--){
                if(ch[i]==ch[j]){
                    ch[j]='\u0000';
                }
            }
            if(ch[i]==' '){
                ch[i]='\u0000';
            }
        }
        for(int i=ch.length-1;i>=0;i--){
            if(ch[i]!='\u0000'){
                res+=ch[i];
            }

        }
        return res;

    }
}
