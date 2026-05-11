import java.util.Map;
import java.util.HashMap;
import java.util.Queue;

public class TransactionTallier {
    // =========================
    // Fields
    // =========================

    // Shared transaction queue accessed by worker threads
    private final Queue<String> transactions;
    private final Map<String, Integer> categories;
    private int runningTotal;

    // =========================
    // Constructor
    // =========================

    public TransactionTallier(Queue<String> transactions) {
        this.transactions = transactions;
        categories = new HashMap<>();
        runningTotal = 0;
    }

    // =========================
    // Getters
    // =========================

    public synchronized Map<String, Integer> getCategories() {
        return categories;
    }

    public synchronized int getTransactionListSize() {
        return transactions.size();
    }

    public synchronized int getRunningTotal() {
        return runningTotal;
    }

    // =========================
    // Core Methods
    // =========================

    // Synchronize access to prevent race conditions between worker threads
    public synchronized void addToTotal(int charge) {
        runningTotal += charge;
    }

    // Removes and returns the next transaction from the shared queue
    protected synchronized String getNextTransaction() {
        if (transactions.isEmpty()) return null;
        return transactions.poll();
    }

    // Updates item quantity across all transactions
    public synchronized void updateCategories(String category, int quantity) {
        int currentQuantity = categories.getOrDefault(category, 0);
        categories.put(category, currentQuantity + quantity);
    }
}