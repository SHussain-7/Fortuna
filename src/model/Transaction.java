package model;

import java.time.LocalDate;

public class Transaction {
    
    private int id;
    private double amount;
    private LocalDate date;
    private String merchant;
    private String category;
    private boolean flagged = false;


    /* 
     * Creates a new transaction with the specified details.
     * @param id the ID of the transaction
     * @param amount the amount of the transaction
     * @param date the date of the transaction
     * @param merchant the merchant of the transaction
     * @param category the category of the transaction
     * @param flagged whether the transaction is flagged
     */
    public Transaction(int id, double amount, LocalDate date, String merchant, String category, boolean flagged) {
        this.id = id;
        this.amount = amount;
        this.date = date;
        this.merchant = merchant;
        this.category = category;
        this.flagged = flagged;
    }
    
    /*
     * Returns the ID of the transaction.
     * @return the ID of the transaction
     */
    public int getId() {
        return id;
    }

    /*
     * Returns the amount of the transaction.
     * @return the amount of the transaction
     */
    public double getAmount() {
        return amount;
    }

    /*
     * Returns the date of the transaction.
     * @return the date of the transaction
     */
    public LocalDate getDate() {
        return date;
    }

    /*
     * Returns the merchant of the transaction.
     * @return the merchant of the transaction
     */
    public String getMerchant() {
        return merchant;
    }

    /*
     * Returns the category of the transaction.
     * @return the category of the transaction
     */
    public String getCategory() {
        return category;
    }

    /*
     * Returns whether the transaction is flagged.
     * @return true if the transaction is flagged, false otherwise
     */    
    public boolean isFlagged() {
        return flagged;
    }

    /*
    * Sets whether the transaction is flagged.
    * @param flagged true to flag the transaction, false to unflag it
    */
    public void setFlagged(boolean flagged) {
        this.flagged = flagged;
    }



}
