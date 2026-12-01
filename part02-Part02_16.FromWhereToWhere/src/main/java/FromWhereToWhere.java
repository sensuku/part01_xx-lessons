
import java.util.Scanner;

public class FromWhereToWhere {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        int valueTo = Integer.valueOf(scanner.nextLine());
        int valueFrom = Integer.valueOf(scanner.nextLine());
        for(int i = valueFrom;i <= valueTo; i++) {
            System.out.println(i);
        }
    }
}
