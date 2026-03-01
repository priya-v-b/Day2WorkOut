
class ATM {
    private double balance;

    ATM(double balance) {
        this.balance = balance;
    }
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful. Remaining balance: $" + balance);
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public double getBalance() {
        return balance;
    }
}
public class AtmEg {
    public static void main(String[] args) {
        ATM atm = new ATM(1000);

        atm.withdraw(300);   
        atm.withdraw(800);   
    }
}
