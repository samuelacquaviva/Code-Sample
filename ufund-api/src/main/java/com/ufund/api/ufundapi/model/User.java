package com.ufund.api.ufundapi.model;

import java.util.Map;
import java.util.logging.Logger;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A class representing a Helper in the U-Fund Domain Analysis.
 * 
 * @author Andrea Egan
 */
public class User {

    private static final Logger LOG = Logger.getLogger(Need.class.getName());

    /**
     * The user's username
     */
    @JsonProperty("username")
    private String username;

    /**
     * The names of all the needs inside the Helper's funding basket
     */
    @JsonProperty("fundingBasket")
    private Map<String, Double> fundingBasket;

    /**
     * Creates a new user with the given username and funding basket
     * 
     * @param username
     */
    public User(@JsonProperty("username") String username,
            @JsonProperty("fundingBasket") Map<String, Double> fundingBasket) {
        this.username = username;
        this.fundingBasket = fundingBasket;
    }

    /**
     * Gets the user's username
     * 
     * @return the user's username
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * Gets the user's funding basket
     * 
     * @return the funding basket
     */
    public Map<String, Double> getFundingBasket() {
        return this.fundingBasket;
    }

    /**
     * Adds a need to the user's funding basket if it is not in the basket
     * @param needName the name of the need
     * @param amount the amount the user wishes to contribute to the need
     * @return true if the need was successfully added to the basket
     */
    public boolean addNeed(String needName, double amount) {
        if (!this.fundingBasket.containsKey(needName)) {
            this.fundingBasket.put(needName, amount);
            return true;
        }
        return false;
    }

    /**
     * Removes a need from the user's funding basket
     * 
     * @param needName the name of the need to remove
     * 
     * @return if the need was found in the funding basket and removed
     */
    public boolean removeNeed(String needName) {
        return this.fundingBasket.remove(needName) != null;
    }

    @Override
    public String toString() {
        return "{username: " + username + ", fundingBasket: " + fundingBasket;
    }

    @Override
    public int hashCode() {
        return this.username.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof User otherUser && this.username == otherUser.username;
    }
}
