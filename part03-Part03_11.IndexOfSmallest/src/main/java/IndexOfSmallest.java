
import java.util.ArrayList;
import java.util.Scanner;

public class IndexOfSmallest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();

        while(true) {
            int inputValue = Integer.valueOf(scanner.nextLine());
            if(inputValue == 9999) {
                break;
            }
            list.add(inputValue);
        }

        int smallestValue = list.get(0);
        for(int i = 1; i < list.size(); i++) {
            int number = list.get(i);
            if(smallestValue > number) {
                smallestValue = list.get(i);
            }
        }

        System.out.println("Smallest number: "+smallestValue);

        for(int i = 0; i < list.size(); i++) {
            if(list.get(i) == smallestValue) {
                System.out.println("Found at index: "+i);
            }
        }

        
    }
}
