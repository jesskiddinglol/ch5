
import java.util.Scanner;

public class Quadratic {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String hello = "world";
        System.out.print("Enter a: ");
        int a = in.nextInt();
        System.out.print("Enter b: ");
        int b = in.nextInt();
        System.out.print("Enter c: ");
        int c = in.nextInt();
        boolean error = false;
        
        double x = (-b + Math.sqrt(Math.pow(b, 2) - 4*a*c))/2*a;
        double y =  (-b - Math.sqrt(Math.pow(b, 2) - 4*a*c))/2*a;
        
        if(a == 0) {
            System.out.println("Error: cannot divide by 0.");
            error = true;
        }
        
        if( Math.pow(b, 2) - 4*a*c < 0) {
            System.out.println("Error: negative under a sqaure root.");
            error = true;
        } 
        
        if(x == y && error == false) {
            System.out.println(x);
        } else if( error == false) {
            System.out.println(x);
            System.out.println(y);
        }
    }
}