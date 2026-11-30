
import java.util.Scanner;

public class NumberAndSumOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numberAll = 0;
        int valueNumber = 0;

        while(true) {
            System.out.println("Give a number:");
            int number = Integer.valueOf(scanner.nextLine());
            if(number != 0) {
                numberAll++;
                valueNumber += number;
            } else {
                break;
            }
        }
        System.out.println("Number of numbers: "+numberAll);
        System.out.println("Sum of the numbers: "+valueNumber);

    }
}
