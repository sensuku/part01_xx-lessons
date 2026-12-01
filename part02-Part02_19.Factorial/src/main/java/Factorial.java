
import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int value = 1;

        System.out.println("Give a number: ");
        int a = Integer.valueOf(scanner.nextLine());

        for(int i = 1; i <= a; i++) {
            value *= i;
        }

        System.out.println("Factorial: "+value);

    }
}
