//lets make a guessing game with java
import java.util.Random;
//this package will allow us to generate random numbers
import java.util.Scanner;
//this package will allow us to take input from the user
public class GuessingGame{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int secret = random.nextInt(100) + 1;//generates random number between 1 -99
        int attempts = 0;
        int guess = 0;
        System.out.println ("I'm thinking of a number between 1 and 100.");

        while(guess != secret){//the loop will continue to run until the condition becomes false 
            System.out.print("Your guess: ");
            //reads the input as an integer
            guess = scanner.nextInt();
            //increases the attempt count by one once a guess has been scanned

            attempts++;
            if (guess < secret){
                System.out.println("Too low! Try again.");
            }else if (guess > secret){
                System.out.println("Too high! Try again.");
            }else{
                System.out.println("Congratulations! You've guessed the number in " + attempts + " attempts.");
            }
        }
        scanner.close();
        //after getting the correct answer and coming out of the loop now we need to stop taking input from the user
        //lets compile and see if it works
        

    }
}
//it works as expected ..