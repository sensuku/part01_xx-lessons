
import java.util.Scanner;

public class AverageOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int value = 0;
        int numberOne = 0;

        while(true) {
            System.out.println("Give a number:");
            int number = Integer.valueOf(scanner.nextLine());
            if(number != 0) {
                value += number;
                numberOne++;
            } else {
                break;
            }
        }
        System.out.println("Average of the numbers: "+(double)value/numberOne);

    }
}
