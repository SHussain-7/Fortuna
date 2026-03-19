package model;

import java.util.Random;

public class User {
    
    private int id;
    private String name;
    private String username;
    private String password;
    private String email;

    public User(String name, String username, String password, String email) {
        Random rand = new Random();
        this.id = rand.nextInt(9000) + 1000; // Generate a random ID between 1000 and 9999
        this.name = name;
        this.username = username;
        this.password = password;
        this.email = email;
    }

    /* 
     * Returns the ID of the user.
     * @return the ID of the user
     */
    public int getId() {
        return id;
    }
    /* 
     * Returns the name of the user.
     * @return the name of the user
     */
    public String getName() {
        return name;
    }
    /* 
     * Returns the user name of the user.
     * @return the user name of the user
     */
    public String getUserName() {
        return username;
    }
    /* 
     * Sets the username of the user.
     * @param username the username of the user
     */
    public void setUserName(String username) {
        this.username = username;
    }

    /* 
     * Returns the email of the user.
     * @return the email of the user
     */
    public String getEmail() {
        return email;
    }

    /* 
     * Sets the email of the user.
     * @param email the email of the user
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /* 
     * Returns the password of the user.
     * @return the password of the user
     */
    public String getPassword() {
        return password;
    }
    /* 
     * Sets the password of the user.
     * @param password the password of the user
     */
    public void setPassword(String password) {
        if(password.length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters long.");
        }
        this.password = password;
    }
}
