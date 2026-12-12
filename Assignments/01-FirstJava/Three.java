//Write a program to input principal, time, and rate (P, T, R) from the user and
//   find Simple Interest.
import java.util.Scanner;

public class Three{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter principal amount: ");
        double principal = sc.nextDouble();

        System.out.println("Enter Time: ");
        double time = sc.nextDouble();

        System.out.println("Enter Rate: ");
        double rate = sc.nextDouble();

        double si = (principal*rate*time)/100;

        System.out.println("Simple Interest: " + si);
    }
}