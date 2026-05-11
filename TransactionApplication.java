import java.util.InputMismatchException;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;

public class TransactionApplication {

    // =========================
    // Main Method
    // =========================

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("[Transaction Tallier]\n");

        System.out.print("Enter file name: ");
        String file = scanner.nextLine();

        Queue<String> transactions = TransactionReader.loadTransactions(file);

        if (transactions == null) {
            return;
        }

        TransactionTallier transactionTallier = new TransactionTallier(transactions);

        System.out.println("Transactions loaded.");
        int amountOfWorkers = 0;

        boolean validInput = false;
        while (!validInput) {
            System.out.print("Create how many workers? ");

            try {
                amountOfWorkers = scanner.nextInt();

                if (amountOfWorkers <= 0) {
                    System.out.println("Please enter a number greater than 0.");
                    continue;
                }

                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("\n!!!Please enter a number for the amount of workers\n");
                scanner.nextLine();
                continue;
            }
            validInput = true;
        }

        // Create and initialize worker threads
        Thread[] workers = new Thread[amountOfWorkers];

        for (int i = 0; i < amountOfWorkers; i++) {
            TallyWorker worker = new TallyWorker(transactionTallier);
            workers[i] = new Thread(worker, "Worker-" + (i + 1));
        }

        System.out.print("Workers created. Press 'enter' to start tallying...\n");
        scanner.nextLine();

        System.out.println("Starting workers...");
        for (Thread worker : workers) {
            System.out.println("Worker " + worker.getName() + " is about to start...");
            worker.start();

        }

        for (Thread worker : workers) {
            try {
                worker.join();
                System.out.println("Worker " + worker.getName() + " is done working.");
            } catch (InterruptedException e) {
                System.out.println("A thread was interrupted.");
            }
        }

        System.out.println("\nAll workers are done working.");
        System.out.println("Transaction total is $" + transactionTallier.getRunningTotal() + "\n");

        System.out.println("Categories and their quantities:");

        Map<String, Integer> categories = transactionTallier.getCategories();

        for (String category : categories.keySet()) {
            System.out.println(category + ": " + categories.get(category));
        }
        System.out.println("\nProgram complete.");

    }
}