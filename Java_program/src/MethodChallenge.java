import java.util.Scanner;
public class MethodChallenge {
    static void displayHighScorePosition(String name,int position){
        System.out.println(name+" managed to get into position "+position+" in high score list");
    }

    static int calculateHighScorePosition(int score){
        if(score>=1000){
            return 1;
        } else if (score>=500 && score<1000) {
            return 2;
        } else if (score>=100 && score<500) {
            return 3;
        }else{
         return 4;
    }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter player's name : ");
        String name =sc.nextLine();
        System.out.print("Enter score of the player : ");
        int Score = sc.nextInt();
        int result=calculateHighScorePosition(Score);
        displayHighScorePosition(name,result);


    }
}
