public class CheckingAccount extends BankAccount {
    private double overdraftLimit;

    public CheckingAccount(String accountNumber, String accountHolderName, double overdraftLimit) {
        super(accountNumber, accountHolderName);
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        if (overdraftLimit >= 0) {
            this.overdraftLimit = overdraftLimit;
        }
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return false;
        }

        double newBalance = getBalance() - amount;

        if (newBalance >= 0) {
            setBalance(newBalance);
            return true;
        }

        if (Math.abs(newBalance) <= overdraftLimit) {
            setBalance(newBalance);
            System.out.println("Overdraft used. Current Balance: ₹" + String.format("%.2f", getBalance()));
            return true;
        }

        System.out.println("Overdraft limit exceeded.");
        return false;
    }

    @Override
    public String getAccountDetails() {
        return String.format(
                "Checking Account #%s, Balance: ₹%.2f, Limit: ₹%.2f",
                getAccountNumber(),
                getBalance(),
                overdraftLimit
        );
    }
}
