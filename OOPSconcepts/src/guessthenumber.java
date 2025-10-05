
import java.util.Random;
import java.util.Scanner;

class Game{
    public int number;
    public int noOfGuesses;
    public int inputnumber;
    public int getNoOfGuesses() {
        return noOfGuesses;
    }
    public void setNoOfGuesses(int noOfGuesses) {
        this.noOfGuesses = noOfGuesses;
    }
    Game(){
        Random rand=new Random();
        this.number=rand.nextInt(100);
    }
    int takeuserinput(){
        System.out.println("Please enter the number you want to take as a Guess:");
        Scanner sc=new Scanner(System.in);
        inputnumber=sc.nextInt();
        return inputnumber;
    }
    boolean iscorrectnumber(int num) {
        if (inputnumber == num) {
            System.out.println("Correct Guess!");
            return true;
        } else if (num < inputnumber) {
            System.out.println("Too low");
        }
        else if (num > inputnumber) {
            System.out.println("Too high");
        }
            return false;
        }
}
public class guessthenumber {
    public static void main(String[] args) {
Game g=new Game();
boolean b=false;
while(!b) {
    g.takeuserinput();
    b = g.iscorrectnumber(1);
    System.out.println(b);
}
    }
}
