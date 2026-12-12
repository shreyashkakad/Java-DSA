//2. Take name as input and print a greeting message for that particular name.
import java.util.Scanner;

public class Two{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Input your name: ");
        String name = sc.next();

        System.out.println("Ohio Gozaimasu, " + name);
    }
}