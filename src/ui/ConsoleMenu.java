package ui;

import service.ExpenseService;
import service.BudgetService;
import service.SavingsService;
import storage.DataStorage;
import java.util.Scanner;
import java.time.LocalDate;
import model.Transaction;
import model.Budget;

import java.util.ArrayList;
import java.util.Random;

public class ConsoleMenu {

    private ExpenseService expenseService;
    private BudgetService budgetService;
    private SavingsService savingsService;
    private DataStorage dataStorage;
    private Scanner scnr;

    /*
     * Initializes the ConsoleMenu by creating instances of ExpenseService, BudgetService, SavingsService, DataStorage, and Scanner.
     */
    public ConsoleMenu() {
        this.expenseService = new ExpenseService();
        this.budgetService = new BudgetService();
        this.savingsService = new SavingsService();
        this.dataStorage = new DataStorage();
        this.scnr = new Scanner(System.in);
    }

    /*
     * Displays the main menu options to the user.
     */
    public void displayMenu() {
        System.out.println("Welcome to the Finance Tracker!");
        System.out.println("Please select an option:");
        System.out.println("1. Add a transaction");
        System.out.println("2. View all transactions");
        System.out.println("3. View transactions by category");
        System.out.println("4. Flag a transaction");
        System.out.println("5. View total spent");
        System.out.println("6. Add a budget");
        System.out.println("7. View budget by category");
        System.out.println("8. View savings summary");
        System.out.println("9. Save & Exit");
    }

    public void start() {
        expenseService.setTransactions(dataStorage.loadTransactions());
        budgetService.setBudgets(dataStorage.loadBudgets());

        boolean exit = false;
        while(!exit) {
            displayMenu();
            int choice = Integer.parseInt(scnr.nextLine());

            switch(choice) {
                case 1: 
                    addTransaction();
                    break;
            
                case 2: 
                    viewAllTransactions();
                    break;
                case 3: 
                    viewTransactionsByCategory();
                    break;
                case 4: 
                    flagTransaction();
                    break;
                case 5: 
                    viewTotalSpent();
                    break;
                case 6: 
                    addBudget();
                    break;
                case 7: 
                    viewBudgetByCategory();
                    break;
                case 8: 
                    viewSavingsSummary();
                    break;
                case 9: 
                    dataStorage.saveTransactions(expenseService.getTransactions());
                    dataStorage.saveBudgets(budgetService.getBudgets());
                    exit = true;
                    System.out.println("Data saved. Exiting...");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }   
    }


    /*
        HELPER METHODS FOR EACH MENU OPTION 
     */


    /*
     * Prompts the user to enter the details of a transaction and adds the transaction to the ExpenseService. 
     * Also updates the amount spent in the corresponding budget and checks if the budget is exceeded.
     */
    public void addTransaction() {
        System.out.println("Enter the amount of the transaction:");
        double amount = Double.parseDouble(scnr.nextLine());   
        System.out.println("Enter the date of the transaction (YYYY-MM-DD):");
        LocalDate date = LocalDate.parse(scnr.nextLine());
        System.out.println("Enter the merchant of the transaction:");
        String merchant = scnr.nextLine();
        System.out.println("Enter the category of the transaction:");
        String category = scnr.nextLine();
        Random rand = new Random();
        int id = rand.nextInt(9000) + 1000; 
        Transaction t = new Transaction(id, amount, date, merchant, category, false);
        expenseService.addTransaction(t);
        budgetService.updateSpent(category, amount);
        if(budgetService.isOverBudget(category)) {
            System.out.println("Warning: You have exceeded your budget for the category " + category + "!");
        }
        
    }

    /*
     * Displays all transactions that are not flagged. 
     * If no transactions are found, displays a message indicating that no transactions were found.
     */
    public void viewAllTransactions() {
        ArrayList<Transaction> transactions = expenseService.getTransactions();
        if(transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for(Transaction t : transactions) {
                System.out.println("ID: " + t.getId());
                System.out.println("Amount: $" + t.getAmount());
                System.out.println("Date: " + t.getDate());
                System.out.println("Merchant: " + t.getMerchant());
                System.out.println("Category: " + t.getCategory());
                System.out.println("Flagged: " + t.isFlagged());
                System.out.println("------------------");
            }
        }
    }

    /*
     * Prompts the user to enter a category and displays all transactions that belong to the specified category and are not flagged. 
     * If no transactions are found for the specified category, displays a message indicating that no transactions were found for that category.
     */
    public void viewTransactionsByCategory() {
        System.out.println("Enter the category of transactions to view:");
        String category = scnr.nextLine();
        ArrayList<Transaction> transactions = expenseService.getTransactionsByCategory(category);
        if(transactions.isEmpty()) {
            System.out.println("No transactions found for category " + category + ".");
        } else {
            for(Transaction t : transactions) {
                System.out.println("ID: " + t.getId());
                System.out.println("Amount: $" + t.getAmount());
                System.out.println("Date: " + t.getDate()); 
                System.out.println("Merchant: " + t.getMerchant());
                System.out.println("Category: " + t.getCategory());
                System.out.println("Flagged: " + t.isFlagged());
                System.out.println("------------------");
            }
        }
    }

    /*
     * Prompts the user to enter the ID of a transaction and flags the transaction with the specified ID. 
     * If no transaction is found with the specified ID, displays a message indicating that no transaction was found with that ID.
     */
    public void flagTransaction() {
        System.out.println("Enter the ID of the transaction to flag:");
        int id = Integer.parseInt(scnr.nextLine());
        expenseService.flagTransaction(id);
        System.out.println("Transaction with ID " + id + " has been flagged.");
    }

    /*
     * Displays the total amount spent on transactions that are not flagged.
     */
    public void viewTotalSpent() {
        double totalSpent = expenseService.getTotalSpent();
        System.out.println("Total amount spent on transactions: $" + totalSpent);
    }

    /*
     * Prompts the user to enter the category and maximum amount of a budget and adds the budget to the BudgetService. 
     * If a budget for the specified category already exists, updates the maximum amount of the existing budget.
     */
    public void addBudget() {
        System.out.println("Enter the category of the budget:");
        String category = scnr.nextLine();
        System.out.println("Enter the maximum amount of the budget:");
        double maxAmount = Double.parseDouble(scnr.nextLine());
        Budget existingBudget = budgetService.getBudgetByCategory(category);
        if(existingBudget != null) {
            existingBudget.setMaxAmount(maxAmount);
            System.out.println("Budget for category " + category + " has been updated with maximum amount $" + maxAmount + ".");
            return;
        }
        budgetService.addBudget(category, maxAmount);
        System.out.println("Budget for category " + category + " with maximum amount $" + maxAmount + " has been added.");
    }

    /*
     * Prompts the user to enter a category and displays the details of the budget that belongs to the specified category. 
     * If no budget is found for the specified category, displays a message indicating that no budget was found for that category.
     */
    public void viewBudgetByCategory() {
        System.out.println("Enter the category of the budget to view:");
        String category = scnr.nextLine();
        Budget budget = budgetService.getBudgetByCategory(category);
        if(budget == null) {
            System.out.println("No budget found for category " + category + ".");
        } else {
            System.out.println("Category: " + budget.getCategory());
            System.out.println("Maximum Amount: $" + budget.getMaxAmount());
            System.out.println("Amount Spent: $" + budget.getSpent());
            if(budgetService.isOverBudget(category)) {
                System.out.println("Warning: You have exceeded your budget for the category " + category + "!");
            }
        }
    }

    /*
     * Prompts the user to enter their monthly income and displays a summary of their 
     * savings, including total income, total spent, and total savings. 
     * The total savings is calculated using the SavingsService by 
     * subtracting the total amount spent on transactions that are not flagged from the monthly income.
     */
    public void viewSavingsSummary() {
        System.out.println("Enter monthly income:");
        double income = Double.parseDouble(scnr.nextLine());
        double totalSpent = expenseService.getTotalSpent();
        double savings = savingsService.calcAmountLeft(income, totalSpent);
        System.out.println("Total Income: $" + income);
        System.out.println("Total Spent: $" + totalSpent);
        System.out.println("Total Savings: $" + savings);
        System.out.println("Savings Rate: " + savingsService.calcSavingsRate(income, totalSpent) + "%");
    }




    
}
