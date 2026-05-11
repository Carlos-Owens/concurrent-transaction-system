import java.io.File;
import java.io.FileNotFoundException;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Scanner;

public class TransactionReader {
    // =========================
    // Core Methods
    // =========================

    // Loads transactions from a file into a shared processing queue
    public static Queue<String> loadTransactions(String filename) {
        File file = new File(filename);
        Queue<String> transactions = new LinkedList<>();

        try (Scanner reader = new Scanner(file)) {

            while (reader.hasNextLine()) {
                transactions.add(reader.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.err.printf("No such file: \"%s\"\n", filename);

        } catch (Exception e) {
            System.err.println("An unknown error has occurred:");
            System.err.println(e.getMessage());
            return null;
        }

        return transactions;
    }
}