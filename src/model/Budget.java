package model;

public class Budget {
    
    private String category;
    private double maxAmount;
    private double spent = 0.0;

    /**
     * Creates a new budget for the specified category and maximum amount.
     * @param category
     * @param maxAmount
     */
    public Budget(String category, double maxAmount) {
        this.category = category;
        this.maxAmount = maxAmount;
    }

    /**
     * Returns the category of the budget.
     * @return the category of the budget
     */
    public String getCategory() {
        return category;
    }

    /**
     * Returns the maximum amount of the budget.
     * @return the maximum amount of the budget
     */
    public double getMaxAmount() {
        return maxAmount;
    }

    /**
     * Sets the maximum amount of the budget.
     * @param maxAmount
     */
    public void setMaxAmount(double maxAmount) {
        this.maxAmount = maxAmount;
    }

    /**
     * Returns the amount spent in the budget.
     * @return the amount spent in the budget
     */
    public double getSpent() {
        return spent;
    }

    /**
     * Sets the amount spent in the budget.
     * @param spent
     */
    public void setSpent(double spent) {
        if(spent < 0) {
            throw new IllegalArgumentException("Spent amount cannot be negative.");
        }
        this.spent = spent;
    }


}
