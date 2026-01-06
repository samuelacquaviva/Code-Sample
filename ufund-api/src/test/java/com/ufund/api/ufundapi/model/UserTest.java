package com.ufund.api.ufundapi.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("Model-tier")
public class UserTest {
    public final String USERNAME = "Test User";

    final String TEST_NEED_NAME = "Test Need";
    final Double TEST_AMOUNT = 6.0;

    public Map<String, Double> fundingBasket;
    public User user;

    // Create
    @BeforeEach
    public void setupTestUser() {
        fundingBasket = new HashMap<>();
        user = new User(USERNAME, fundingBasket);
    }

    // Test getUsername Method
    @Test
    public void testGetUsername() {
        String actual = user.getUsername();
        assertEquals(USERNAME, actual);
    }

    // Test getFundingBasket Method
    @Test
    public void testGetFundingBasket() {
        fundingBasket.put("Test Need Name", 10.5);
        Map<String, Double> actual = user.getFundingBasket();
        assertEquals(fundingBasket, actual);
    }

    // Test addNeed Method
    @Test
    public void testAddNeed() {
        boolean result = user.addNeed(TEST_NEED_NAME, TEST_AMOUNT);
        Double actual = user.getFundingBasket().get(TEST_NEED_NAME);

        assertEquals(true, result);
        assertEquals(TEST_AMOUNT, actual);
    }

    @Test
    public void testAddNeedAlreadyExists() {
        user.getFundingBasket().put(TEST_NEED_NAME, TEST_AMOUNT);

        boolean result = user.addNeed(TEST_NEED_NAME, TEST_AMOUNT);
        Double actual = user.getFundingBasket().get(TEST_NEED_NAME);

        assertEquals(false, result);
        assertEquals(6.0, actual);
    }

    // Test removeNeed Method
    @Test
    public void testRemoveNeed() {
        fundingBasket.put(TEST_NEED_NAME, TEST_AMOUNT);

        boolean result = user.removeNeed(TEST_NEED_NAME);
        Double actual = user.getFundingBasket().get(TEST_NEED_NAME);

        assertEquals(true, result);
        assertEquals(null, actual);
    }

    @Test
    public void testRemoveNeedDoesNotExist() {
        boolean result = user.removeNeed(TEST_NEED_NAME);
        Double actual = user.getFundingBasket().get(TEST_NEED_NAME);

        assertEquals(false, result);
        assertEquals(null, actual);
    }

    // Test toString Method
    @Test
    public void testToString() {
        String actual = user.toString();
        assertEquals("{username: " + USERNAME + ", fundingBasket: " + fundingBasket, actual);
    }

    @Test
    public void testToStringNonEmptyBasket() {
        user.getFundingBasket().put(TEST_NEED_NAME, TEST_AMOUNT);

        String actual = user.toString();
        assertEquals("{username: " + USERNAME + ", fundingBasket: " + fundingBasket, actual);
    }

    // Test hashCode Method
    @Test
    public void testHashCode() {
        String username = user.getUsername();
        int actual = user.hashCode();

        assertEquals(username.hashCode(), actual);
    }

    // Test testEquals Method
    @Test
    public void testEqualsValid1() {
        User user2 = user;
        boolean actual = user.equals(user2);
        assertEquals(true, actual);
    }

    @Test
    public void testEqualsValid2() {
        User user2 = new User(USERNAME, null);
        boolean actual = user.equals(user2);
        assertEquals(true, actual);
    }

    @Test
    public void testEqualsInvalid() {
        User user2 = new User("Different username", null);
        boolean actual = user.equals(user2);
        assertEquals(false, actual);
    }
}