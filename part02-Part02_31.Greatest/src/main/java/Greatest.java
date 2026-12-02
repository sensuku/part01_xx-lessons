
public class Greatest {

    public static int greatest(int number1, int number2, int number3) {
        //write some code here
        int greater = number1;
        if(greater < number2) {
            greater = number2;
        }
        if(greater < number3) {
            greater = number3;
        }
        return greater;
    }

    public static void main(String[] args) {
        int result = greatest(3, 2, 4);
        System.out.println("Greatest: " + result);
    }
}
