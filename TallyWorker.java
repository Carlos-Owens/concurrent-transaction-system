public class TallyWorker implements Runnable {

    // =========================
    // Fields
    // =========================

    private final TransactionTallier transactionTallier;

    // =========================
    // Constructor
    // =========================

    public TallyWorker(TransactionTallier transactionTallier) {
        this.transactionTallier = transactionTallier;
    }


    // =========================
    // Core Methods
    // =========================

    // Continuously processes transactions until the shared queue is empty
    @Override
    public void run() {
        while (true) {
            String transaction = transactionTallier.getNextTransaction();

            if (transaction == null) {
                return;
            }

            String[] transactionValues = transaction.split(" ");

            String transactionType = transactionValues[0]; // buy or sell
            String item = transactionValues[1].concat(" ").concat(transactionValues[2]);
            int quantity = Integer.parseInt(transactionValues[3]);
            String priceText = transactionValues[5];
            int price = Integer.parseInt(priceText.replace("$", ""));

            int transactionCost = (price * quantity);

            if (transactionType.equals("sell")) {
                transactionTallier.addToTotal(+transactionCost);
            } else if (transactionType.equals("buy")) {
                transactionTallier.addToTotal(-transactionCost);
            }

            transactionTallier.updateCategories(item, quantity);
        }
    }
}