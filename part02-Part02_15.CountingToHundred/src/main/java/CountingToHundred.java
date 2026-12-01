
import java.util.Scanner;

public class CountingToHundred {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int value = 0;
        int valueAll = Integer.valueOf(scanner.nextLine());

        if(valueAll < 100) {
            for(int i = valueAll; i <= 100; i++) {
                System.out.println(i);
            }
        } else {
            System.out.println("Wrong number");
        }

    }
}
