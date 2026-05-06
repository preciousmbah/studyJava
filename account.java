public class account {
    String name;
    double balance;

    public account(String name, double balance) {
        this.name = name;
        this.balance = 0;
    }

    public double deposit(double amount) {
        balance = balance + amount;
        return balance;
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("You cannot withdraw more than what is in the account!!!");
            return;
        }
        balance = balance - amount;
    }

}
