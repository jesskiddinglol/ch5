import java.util.Random;
import java.util.Scanner;

public class GuessMyNumber {

    public static void main(String[] args) {
        // pick a random number
        Scanner in = new Scanner(System.in);
        Random random = new Random();
        int number = random.nextInt(100) + 1;
        int retry = 0;
        System.out.println("I'm thinking of a number between 1 and 100 (including both). Can you guess what it is?");
    
        System.out.print("Type a number: ");
         int name = in.nextInt();
         
         if(name > number && retry < 3) {
            System.out.println("Too high");
            retry += 1;
        } else if(name < number && retry < 3) {
             System.out.println("Too low");
             retry += 1;
        } else if(name == number && retry < 3) {
        System.out.println("Congratulations, you guessed it");
        } else {
            return;
        }
        
        System.out.print("Type a number: ");
         name = in.nextInt();
         
         if(name > number && retry < 3) {
            System.out.println("Too high");
            retry += 1;
        } else if(name < number && retry < 3) {
             System.out.println("Too low");
             retry += 1;
        } else if(name == number && retry < 3) {
        System.out.println("Congratulations, you guessed it");
        } else {
        return;
        }
        
        System.out.print("Type a number: ");
         name = in.nextInt();
         
         if(name > number && retry < 3) {
            System.out.println("Too high");
            retry +=1;
        } else if(name < number && retry < 3) {
             System.out.println("Too low");
             retry += 1;
        } else if(name == number && retry < 3) {
        System.out.println("Congratulations, you guessed it");
        } else {
        return;
        }
        }
}
                 