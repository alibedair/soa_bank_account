import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank(1000.0);
        System.out.println("Balance: " + bank.getBalance());
        System.out.println("Welcome to NTI Bank!");
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Please enter 1 for deposit ");
            System.out.println("Please enter 2 for withdrawal ");
            System.out.println("Please enter 0 to know your balance ");
            int choice = scanner.nextInt();
            if (choice == 1) {
                System.out.println("Please enter the amount to deposit: ");
                double amount = scanner.nextDouble();
                bank.deposit(amount);
                System.out.println("Deposit successful. Balance: " + bank.getBalance());
            } else if (choice == 2) {
                System.out.println("Please enter the amount to withdraw: ");
                double amount = scanner.nextDouble();
                if (amount == 0) {
                    break;
                }
            boolean success = bank.withdraw(amount);
            if (!success) {
                System.out.println("Withdrawal failed due to transaction limits or insufficient funds. Balance: " + bank.getBalance());
                break;
            }
            System.out.println("Withdrawal successful. Balance: " + bank.getBalance());
            }
                else if (choice == 0) {
                    System.out.println("Current Balance: " + bank.getBalance());
            }
            else {
                System.out.println("Invalid choice. Please try again.");
            }
            System.out.println("Do you want to continue? (y/n)");
            String continueChoice = scanner.next();
            if (!continueChoice.contains("y")) {
                break;
            }
        }
        System.out.println("Transaction History:");
        for (String transaction : bank.getTransactionHistory()) {
            System.out.println(transaction);
        }
    }
}
