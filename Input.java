import java.util.Scanner;

public class Input {
    private static final Scanner UserInput = new Scanner(System.in);

    public static int GetInput(){
        int N = 11;
        int total = (int)(Math.random() * N);
        

        System.out.print("Guess What Number I Picked   |" + "  Enter a number: ");
        
        int userNum = UserInput.nextInt();

        if (userNum == total ){
            System.out.print("Correct");
         }
         else{
            System.out.print("Incorrect, the number was " + total);
         }
         return userNum;
    }
}
