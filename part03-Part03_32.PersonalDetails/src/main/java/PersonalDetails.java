
import java.util.ArrayList;
import java.util.Scanner;

public class PersonalDetails {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int ageAverage = 0;
        int count = 0;
        int countCharacters = 0;
        String nameLongest = "";

        while (true) {
            String text = scanner.nextLine();
            String[] splitText = text.split(",");
            if (text.equals("") || text.equals(" ")) {
                break;
            }
            if (countCharacters < Integer.valueOf(splitText[0].length())) {
                countCharacters = Integer.valueOf(splitText[0].length());
                nameLongest = splitText[0];
            }
            ageAverage += Integer.valueOf(splitText[1]);
            count++;
        }
        System.out.println("Longest name: " + nameLongest);
        System.out.println("Average of the birth years: " +(double)ageAverage/count);
    }
}
