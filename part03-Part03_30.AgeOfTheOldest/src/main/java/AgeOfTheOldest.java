
import java.util.Scanner;

public class AgeOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int ageOldest = 0;
        String nameOldest = "";

        while (true) {
            String text = scanner.nextLine();
            String[] splitText = text.split(",");
            if (text.equals("") || text.equals(" ")) {
                break;
            } else {
                for (int i = 0; i < splitText.length; i++) {
                    System.out.println(splitText[i]);
                }
            }
            if (ageOldest < Integer.valueOf(splitText[1])) {
                ageOldest = Integer.valueOf(splitText[1]);
            }
        }
        System.out.println("Age of the oldest: " + ageOldest);


    }
}
