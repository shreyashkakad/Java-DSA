//Take in two numbers and an operator (+, -, *, /) and calculate the value.
import java.util.Scanner;

public class Four{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 1st Number: ");
        int n1 = sc.nextInt();

        System.out.println("Enter 2nd Number: ");
        int n2 = sc.nextInt();

        System.out.println("Enter which operation to perform: ");
        System.out.println("1.Addition.");
        System.out.println("2. Subtraction.");
        System.out.println("3. Multiplication.");
        System.out.println("4. Division.");

        int userSelection = sc.nextInt();

        if(userSelection == 1){
            System.out.println("Addition: " + (n1 + n2));
        } else if (userSelection == 2) {
            System.out.println("Subtraction: " + (n1 - n2));
        } else if (userSelection == 3) {
            System.out.println("Multiplication: " + (n1 * n2));
        } else if (userSelection == 4) {
            System.out.println("Division: " + (n1 / n2));
        }
    }
}