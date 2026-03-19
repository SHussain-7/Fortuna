package service;

import model.Budget;
import model.Transaction;

import java.util.ArrayList;

public class BudgetService {
    
    private ArrayList<Budget> budgets;

    public BudgetService() {
        this.budgets = new ArrayList<>();
    }

    /**
     * Adds a budget to the list of budgets.
     * @param category the category of the budget
     * @param maxAmount the maximum amount of the budget
     */
    public void addBudget(String category, double maxAmount) {
        Budget b = new Budget(category, maxAmount);
        budgets.add(b);
    }

    /**
     * Returns a budget that belongs to the specified category.
     * @param category the category of the budget to be returned
     * @return a budget that belongs to the specified category
     */
    public Budget getBudgetByCategory(String category) {
        for(Budget b : budgets) {
            if(b.getCategory().equals(category)) {
                return b;
            }
        }
        return null;
    }

    /**
     * Updates the amount spent in the budget with the specified category by adding the specified amount.
     * @param category the category of the budget to be updated
     * @param amount the amount to be added to the amount spent in the budget
     */
    public void updateSpent(String category, double amount) {
        Budget b = getBudgetByCategory(category);
       
        if(b != null) {
            double newSpent = b.getSpent() + amount;
            b.setSpent(newSpent);
        }
    }

    /**
     * Returns true if the amount spent in the budget exceeds the maximum amount, false otherwise.
     * @param category the category of the budget to be checked
     * @return true if the amount spent in the budget exceeds the maximum amount, false otherwise
     */
    public boolean isOverBudget(String category) {
        Budget b = getBudgetByCategory(category);
        if(b == null) {
            return false;
        }
        return b.getSpent() > b.getMaxAmount();
    }

    /**
    *Sets the budgets list with the specified list of budgets.
    * @param budgets the list of budgets to be set
    */
    public void setBudgets(ArrayList<Budget> budgets) {
        this.budgets = budgets;
    }

    /*
     * Returns the list of budgets.
     * @return the list of budgets
     */
    public ArrayList<Budget> getBudgets() {
        return budgets;
    }
}
