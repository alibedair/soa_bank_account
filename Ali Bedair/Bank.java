
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Bank {

    private double balance;
    private final Map<String, List<Double>> transactions = new HashMap<>();

    public Bank(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.computeIfAbsent("deposit", key -> new ArrayList<>()).add(amount);
        }
    }

    public double getTransactionAmount() {
        double total = 0;
        List<Double> withdrawals = transactions.get("withdraw");
        if (withdrawals != null) {
            for (double amount : withdrawals) {
                total += amount;
            }
        }
        return total;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance && amount <= 500 && getTransactionAmount() <500) {
            balance -= amount;
            transactions.computeIfAbsent("withdraw", key -> new ArrayList<>()).add(amount);
            return true;
        }
        return false;
    }

    public String[] getTransactionHistory() {
        int size = 0;
        for (List<Double> amounts : transactions.values()) {
            size += amounts.size();
        }
        String[] history = new String[size];
        int index = 0;
        for (Map.Entry<String, List<Double>> entry : transactions.entrySet()) {
            String type = entry.getKey();
            for (double amount : entry.getValue()) {
                history[index++] = type + ": " + amount;
            }
        }
        return history;
    }
}
