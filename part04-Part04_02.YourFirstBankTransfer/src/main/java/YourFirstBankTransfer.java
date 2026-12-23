
public class YourFirstBankTransfer {

    public static void main(String[] args) {
        // Do not touch the code in Account.java
        // write your program here

        Account accountMatthews = new Account("Matthews account", 1000);
        Account accountMy = new Account("My account", 0);

        accountMatthews.withdrawal(100);
        accountMy.deposit(100);

        System.out.println(accountMatthews);
        System.out.println(accountMy);
    }
}
