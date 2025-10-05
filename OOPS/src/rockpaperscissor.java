import java.util.Random;
import java.util.Scanner;

public class rockpaperscissor {
    public static void main(String[] args) {
        //0 for Rock
        //1 for Paper
        //2 for Scissor

        Scanner input = new Scanner(System.in);
        System.out.println("Enter 0 for Rock,1 for Paper,2 for Scissors");
        int choice = input.nextInt();

        Random rand = new Random();
        int computer = rand.nextInt(3);
        System.out.println("Computer Choice: " + computer);

        if (choice == computer) {
            System.out.println("Draw try once again.");
        }
        else if(choice == 0 && computer == 2 || choice == 1 && computer == 0 || choice == 2 && computer == 1){
            System.out.println("Congrats you won.");
        }
        else{
            System.out.println("Sorry, you lost.Better luck next time.");
        }
    }
}
