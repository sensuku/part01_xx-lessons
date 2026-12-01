
import java.util.Scanner;

public class SumOfASequenceTheSequel {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int value = 0;

        System.out.println("First number?");
        int a = Integer.valueOf(scanner.nextLine());
        System.out.println("Last number?");
        int b = Integer.valueOf(scanner.nextLine());

        for (int i = a; i <= b ; i++) {
            value += i;
        }
        System.out.print("The sum is: "+value);

    }
}
