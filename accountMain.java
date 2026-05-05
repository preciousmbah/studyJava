import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class accountMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<account> accounts = new ArrayList<>();

        boolean running = true;

        while (running) {
            System.out.println("(a) Create an account");
            System.out.println("(b) Make a deposit");
            System.out.println("(c) Withdraw some money");
            System.out.println("(d) View all account");
            System.out.println("(e) Exit");
            System.out.println("Choose an option: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "a":
                    System.out.println("-----Creating an account------");
                    System.out.println("Enter your name: ");
                    String name = scanner.nextLine();
                    name = name.trim();

                    while (true) {
                        if (!name.matches("[a-zA-Z]+")) {
                            System.out.println("Please enter a valid name: ");
                            name = scanner.nextLine();
                            continue;

                        } else if (name.isEmpty()) {
                            System.out.println("You must enter an actual name: ");
                            name = scanner.nextLine();
                            continue;

                        } else {
                            for (account acc : accounts) {
                                if (acc.name.equalsIgnoreCase(name)) {
                                    System.out.println("That account already exist, Enter another name:  ");
                                    name = scanner.nextLine();
                                    continue;
                                }
                            }
                        }
                        accounts.add(new account(name, 0));
                        System.out.println("Congrats - Account has been successfully created!!!");
                        break;
                    }
                    break;

                case "b":

                    System.out.println("-----Making a deposit------");
                    System.out.println("Enter your account name: ");
                    String aName = scanner.nextLine();
                    aName = aName.trim();
                    account target = null;
                    for (account i : accounts) {
                        if (i.name.equalsIgnoreCase(aName)) {
                            target = i;
                            break;
                        }
                    }

                    if (target == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    double amount = 0;
                    while (true) {
                        System.out.println("How much would you like to deposit: ");
                        try {
                            amount = scanner.nextDouble();
                            scanner.nextLine();

                            if (amount < 0) {
                                System.out.println("Amount cant be less than 0!");
                                amount = scanner.nextDouble();
                                continue;

                            } else if (amount > 10000) {
                                System.out.println("Amount cannot be more than 10k!");
                                amount = scanner.nextDouble();
                                continue;
                            }
                            break;

                        } catch (InputMismatchException e) {
                            System.out.println("Input a valid amount: ");
                            amount = scanner.nextDouble();
                        }
                    }
                    target.deposit(0);
                    System.out.println("Deposit successful - wooohoo");
                    break;

                case "c":
                    System.out.println("-----Making a withdrawal-----");
                    System.out.println("Enter your account name: ");
                    String bName = scanner.nextLine();
                    bName = bName.trim();
                    account aim = null;
                    for (account i : accounts) {
                        if (i.name.equalsIgnoreCase(bName)) {
                            break;
                        }
                    }

                    if (aim == null) {
                        System.out.println("Account is not in the system.");
                        break;
                    }

                    double withdraww = 0;
                    while (true) {
                        System.out.println("how much would you like to withdraw: ");
                        try {
                            withdraww = scanner.nextDouble();
                            if (withdraww <= 0) {
                                System.out.println("You cannot withdraw £0 or less: ");
                                withdraww = scanner.nextDouble();
                                continue;

                            }

                        } catch (InputMismatchException e) {
                            System.out.println("Invalid money format. Try again");
                            withdraww = scanner.nextDouble();
                        }
                    }
                    aim.withdraw(withdraww);
                    System.out.println("Withdrawal completed!!!");
                    break;

                case "d":
                    System.out.println("-----Viewing all accounts-----");
                    for (account i : accounts) {
                        if (accounts.isEmpty()) {
                            System.out.println("There are no accounts in the system.");
                        } else {
                            System.out.println("Name: " + i.name + " | Balance: " + i.balance);
                        }
                    }
                    break;

                case "e":
                    System.out.println("-----Exiting------");
                    running = false;
                    break;
            }
        }
        scanner.close();
    }
}
