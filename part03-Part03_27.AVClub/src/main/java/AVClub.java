
import java.util.Scanner;

public class AVClub {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            String text = scanner.nextLine();
            String[] splitText = text.split(" ");
            if (text.equals("") || text.equals(" ")) {
                break;
            } else {
                for (int i = 0; i < splitText.length; i++) {
                    if (splitText[i].contains("av")) {
                        System.out.println(splitText[i]);
                    }
                }
            }
        }


    }
}
