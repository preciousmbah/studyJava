public class account {
    String name;
    double balance;

    public account(String name, double balance) {
        this.name = name;
        this.balance = 0;
    }

    public double deposit(double amount) {
        if (amount < 1) {
            System.out.println("Must deposit valid money");
        } else {
            balance += amount;
        }

        return balance;
    }

    public double withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Cannot withdraw more that what is in the account");
        } else if (amount < 0) {
            System.out.println("Amount to withdraw must be valid");
        } else {
            amount -= balance;
        }
        return balance;

    }

}
