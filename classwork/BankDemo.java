class BankAccount {

    String accountHolder;
    double balance;

    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Deposit cash
    void deposit(double amount) {
        balance += amount;
        System.out.println("Cash Deposited: ₹" + amount);
        System.out.println("Balance: ₹" + balance);
    }

    // Deposit cash with description
    void deposit(double amount, String note) {
        balance += amount;
        System.out.println("Cash Deposited: ₹" + amount);
        System.out.println("Note: " + note);
        System.out.println("Balance: ₹" + balance);
    }

    // Deposit cheque
    void deposit(String chequeNumber, double amount) {
        balance += amount;
        System.out.println("Cheque No: " + chequeNumber);
        System.out.println("Amount: ₹" + amount);
        System.out.println("Balance: ₹" + balance);
    }
}

public class BankDemo {
    public static void main(String[] args) {

        BankAccount account = new BankAccount("Rahul", 5000);

        account.deposit(1000);
        System.out.println();

        account.deposit(2000, "Salary");
        System.out.println();

        account.deposit("CHQ12345", 3000);
    }
}.