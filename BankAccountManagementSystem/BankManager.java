import java.util.ArrayList;

public class BankManager {
    public static void main(String[] args) {
        ArrayList<BankAccount> accounts = new ArrayList<>();

        SavingsAccount savings = new SavingsAccount("12345", "Sachin", 0.02);
        CheckingAccount checking = new CheckingAccount("67890", "Rahul", 500.00);

        accounts.add(savings);
        accounts.add(checking);

        for (BankAccount acc : accounts) {
            System.out.println(acc.getAccountDetails());
        }

        savings.deposit(200);
        checking.withdraw(100);

        for (BankAccount acc : accounts) {
            if (acc instanceof SavingsAccount) {
                ((SavingsAccount) acc).applyInterest();
            }
        }

        System.out.println("-------After Transactions-------:");
        for (BankAccount acc : accounts) {
            System.out.println(acc.getAccountDetails());
        }
    }
}
