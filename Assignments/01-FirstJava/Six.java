//Input currency in rupees and output in USD.

import java.util.Scanner;

public class Six {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter currency in Indian Rupees: ");
        double rupees = sc.nextInt();

        double dollars;
        dollars = (0.011 * rupees);

        System.out.println("₹" + rupees + " is = $" + dollars);
    }
}