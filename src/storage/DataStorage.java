package storage;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.File;
import java.util.Scanner;
import java.io.IOException;
import java.util.ArrayList;
import java.time.LocalDate;
import model.Transaction;
import model.Budget;

public class DataStorage {
    
    /*
     * Saves a list of transactions to a CSV file.
     * @param transactions the list of transactions to be saved
     */
    public void saveTransactions(ArrayList<Transaction> transactions) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("data/transactions.csv"));

            for(Transaction t : transactions) {
                writer.println(t.getId() + "," + t.getAmount() + "," + t.getDate() + "," + t.getMerchant() + "," + t.getCategory() + "," + t.isFlagged());
            }
            writer.close();
        }
        catch(IOException e) {
            System.out.println(e.getMessage());
        }
    }
    
    /*
     * Loads a list of transactions from a CSV file.
     * @return a list of transactions loaded from the CSV file
     */
    public ArrayList<Transaction> loadTransactions() {
        ArrayList<Transaction> result = new ArrayList<>();
        File file = new File("data/transactions.csv");
        
        if(!file.exists()) {
            try {
                    file.createNewFile();
                }
                catch(IOException e) {
                    System.out.println(e.getMessage());
            }
            return result;
        }

        try {
            
            Scanner scnr = new Scanner(file);

            while(scnr.hasNextLine()) {
                String line = scnr.nextLine();
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                double amount = Double.parseDouble(parts[1]);
                LocalDate date = LocalDate.parse(parts[2]);
                String merchant = parts[3];
                String category = parts[4];
                boolean flagged = Boolean.parseBoolean(parts[5]);

                Transaction t = new Transaction(id, amount, date, merchant, category, flagged);
                result.add(t);
            }
            scnr.close();
        }
        catch(IOException e) {
            System.out.println(e.getMessage());
        }
        return result;
    }

    /*
     * Saves a list of budgets to a CSV file.
     * @param budgets the list of budgets to be saved
     */
    public void saveBudgets(ArrayList<Budget> budgets) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("data/budgets.csv"));

            for(Budget b : budgets) {
                writer.println(b.getCategory() + "," + b.getMaxAmount() + "," + b.getSpent());
            }
            writer.close();
        }
        catch(IOException e) {
            System.out.println(e.getMessage());
        }
    }

    /*
     * Loads a list of budgets from a CSV file.
     * @return a list of budgets loaded from the CSV file
     */
    public ArrayList<Budget> loadBudgets() {
        ArrayList<Budget> result = new ArrayList<>();
        File file = new File("data/budgets.csv");
        if(!file.exists()) {
            try {
                    file.createNewFile();
                }
                catch(IOException e) {
                    System.out.println(e.getMessage());
            }
            return result;
        }

        try {
            Scanner scnr = new Scanner(file);

            while(scnr.hasNextLine()) {
                String line = scnr.nextLine();
                String[] parts = line.split(",");
                String category = parts[0];
                double maxAmount = Double.parseDouble(parts[1]);
                double spent = Double.parseDouble(parts[2]);

                Budget b = new Budget(category, maxAmount);
                b.setSpent(spent);
                result.add(b);
            }
            scnr.close();
        }
        catch(IOException e) {
            System.out.println(e.getMessage());
        }
        return result;
    }

}
