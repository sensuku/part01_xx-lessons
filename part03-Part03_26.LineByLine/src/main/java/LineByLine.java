
import java.util.Scanner;

public class LineByLine {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        while (true) {
            String text = scanner.nextLine();
            String[] splitText = text.split(" ");
            if (text.equals("") || text.equals(" ")) {
                break;
            } else {
                for (int i = 0; i < splitText.length; i++) {
                    System.out.println(splitText[i]);
                }
            }
        }
    }
}
