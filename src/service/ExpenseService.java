package service;

import java.util.ArrayList;
import model.Transaction;

public class ExpenseService {
    
    private ArrayList<Transaction> transactions;

    public ExpenseService() {
        this.transactions = new ArrayList<>();
    }

    /*
     * Adds a transaction to the list of transactions.
     * @param transaction the transaction to be added
     */
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    /*
     * Returns a list of all transactions that are not flagged.
     * @return a list of all transactions that are not flagged
     */
    public ArrayList<Transaction> getTransactions() {
        ArrayList<Transaction> result = new ArrayList<>();
        for(Transaction t : transactions) {
            if(!t.isFlagged()) {
                result.add(t);  
            }
        }
        return result;
    }

    /*
     * Flags a transaction with the specified ID.
     * @param id the ID of the transaction to be flagged
     */
    public void flagTransaction(int id) {
        for(Transaction t : transactions) {
            if(t.getId() == id) {
                t.setFlagged(true);
                break;
            }
        }
    }

    /*
     * Returns a list of transactions that belong to the specified category and are not flagged.
     * @param category the category of the transactions to be returned
     * @return a list of transactions that belong to the specified category and are not flagged
     */
    public ArrayList<Transaction> getTransactionsByCategory(String category) {
        ArrayList<Transaction> result = new ArrayList<>();
        for(Transaction t : transactions) {
            if(t.getCategory().equals(category) && !t.isFlagged()) {
                result.add(t);
            }
        }
        return result;
    }

    /*
     * Returns the total amount spent on transactions that are not flagged.
     * @return the total amount spent on transactions that are not flagged
     */
    public double getTotalSpent() {
        double total = 0.0;
        for(Transaction t : transactions) {
            if(!t.isFlagged()) {
                total += t.getAmount();
            }
        }
        return total;
    }

    /*
     * Returns the total amount spent on transactions that belong to the specified category and are not flagged.
     * @param category the category of the transactions to be included in the total
     * @return the total amount spent on transactions that belong to the specified category and are not flagged
     */
    public void setTransactions(ArrayList<Transaction> transactions) {
        this.transactions = transactions;
    }

}
