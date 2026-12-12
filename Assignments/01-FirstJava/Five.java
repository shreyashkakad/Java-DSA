//Take 2 numbers as input and print the largest number.

import java.util.Scanner;

public class Five {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 1st Number: ");
        int n1 = sc.nextInt();

        System.out.println("Enter 2nd Number: ");
        int n2 = sc.nextInt();

        if(n1 > n2) {
            System.out.println(n1 + " is greatest.");
        } else if (n1 == n2) {
            System.out.println(n1 + " and " + n2 + " both are equal.");
        }
        else {
            System.out.println(n2 + " is greatest.");
        }
    }
}