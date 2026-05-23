class Account {

    private double balance;

    public Account(double balance) {
        if (balance > 0.0)
            this.balance = balance;
    }

    public void credit(double amount) {
        balance += amount;
    }

    public void debit(double amount) {

        if (amount > balance) {
            System.out.println("Debit amount exceeded account balance.");
        } else {
            balance -= amount;
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class AccountTest {

    public static void main(String[] args) {

        Account acc1 = new Account(1000);

        System.out.println("Initial Balance: " + acc1.getBalance());

        acc1.debit(300);
        System.out.println("Balance after debit: " + acc1.getBalance());

        acc1.debit(800);
        System.out.println("Final Balance: " + acc1.getBalance());
    }
}