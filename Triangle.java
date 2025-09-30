
import java.util.Scanner;

public class Triangle{

    public static void main(String[] args) {
        // pick a random number
        Scanner in = new Scanner(System.in);
        String hello = "world";
        System.out.print("Enter a: ");
        int a = in.nextInt();
        System.out.print("Enter b: ");
        int b = in.nextInt();
        System.out.print("Enter c: ");
        int c = in.nextInt();
       boolean error = false;
       
       if( a <= 0 || b <= 0 || c <= 0) {
           System.out.println("Error!");
           error = true;
       }
        
        if( a + b < c && error == false|| a + c < b  && error == false|| b + c < a  && error == false) {
            System.out.println("You cannot make a triangle.");
        } else if( error == false) {
            System.out.println("You can make a triangle.");
        }
        
        
    }
}