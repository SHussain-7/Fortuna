package service;

public class SavingsService {
    
    

    /*
     * Calculates the amount left after subtracting the spent amount from the income.
     * @param income the total income
     * @param spent the total amount spent
     * @return the amount left after subtracting the spent amount from the income
     */
    public double calcAmountLeft(double income, double spent) {
        return income - spent;
    }

    /*
     * Calculates the savings rate as a percentage of the income.
     * @param income the total income
     * @param spent the total amount spent
     * @return the savings rate as a percentage of the income
     */
    public double calcSavingsRate(double income, double spent) {
        if(income == 0) {
            return 0.0;
        }
        return ((income - spent) / income) * 100;
    }


}
