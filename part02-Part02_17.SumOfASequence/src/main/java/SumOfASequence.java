
import java.util.Scanner;

public class SumOfASequence {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Last number?");
        int value = Integer.valueOf(scanner.nextLine());
        int valueSum = 0;
        for(int i = 0; i <= value; i++) {
            valueSum += i;
        }
        System.out.println("The sum is "+valueSum);
    }
}
