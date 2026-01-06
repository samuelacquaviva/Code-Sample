package com.ufund.api.ufundapi.persistence;

import com.ufund.api.ufundapi.model.User;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.IOException;

import java.util.Optional;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

public class UserFileDAOTest {
  private UserFileDAO userFileDAO;
  private User[] testUsers;
  private ObjectMapper mockObjectMapper;

  @BeforeEach
  public void setup() throws IOException {
    mockObjectMapper = mock(ObjectMapper.class);
    testUsers = new User[2];
    testUsers[1] = new User("Vuljin", new HashMap<>());
    testUsers[0] = new User("Snake", new HashMap<>());

    when(mockObjectMapper
        .readValue(new File("doesnt_matter.txt"), User[].class))
        .thenReturn(testUsers);
    userFileDAO = new UserFileDAO("doesnt_matter.txt", mockObjectMapper);
  }

  // Create User tests
  @Test
  public void testCreateUser() {
    User user = new User("Wario", new HashMap<>());

    Optional<User> result = assertDoesNotThrow(() -> userFileDAO.createUser(user),
        "Unexpected exception thrown");

    assertTrue(result.isPresent());
    assertEquals(user.getUsername(), result.get().getUsername());
  }

  @Test
  public void testCreateNull() {
    User user = new User("Vuljin", new HashMap<>());

    Optional<User> result = assertDoesNotThrow(() -> userFileDAO.createUser(user),
        "Unexpected exception thrown");

    assertTrue(result.isEmpty());
  }

  // Get User tests
  @Test
  public void testGetUser() throws IOException {
    Optional<User> user = userFileDAO.getUser("Snake");
    assertEquals(testUsers[0], user.get());
  }

  @Test
  public void testGetUserNull() throws IOException {
    Optional<User> user = userFileDAO.getUser("Leon");
    assertTrue(user.isEmpty());
  }

  // Delete User tests 
  @Test
  public void testDeleteUser() throws IOException {
    boolean result = userFileDAO.deleteUser("Vuljin");
    assertTrue(result);
  }

  @Test
  public void testDeleteUserFalse() throws IOException {
    boolean result = userFileDAO.deleteUser("Nikita");
    assertFalse(result);
  }

  @Test
  public void testAddToCart() throws IOException {
    User user = testUsers[0];
    User result = userFileDAO.addToCart("Snake", "HELP", 4000);
    assertEquals(4000, user.getFundingBasket().get("HELP"));
    assertEquals(user, result);
  }

  @Test
  public void testAddToCartFail() throws IOException {
    User user = testUsers[0];
    user.addNeed("Help", 1);
    User result = userFileDAO.addToCart("Snake", "Help", 42);
    assertNull(result);
  }
  // Remove from cart tests
  @Test
  public void testRemoveFromCart() throws IOException {
    String username = testUsers[0].getUsername();
    Map<String, Double> fundingBasket = testUsers[0].getFundingBasket();
    final String NEED_NAME = "Test Need";
    final Double AMOUNT = 10.0;
    fundingBasket.put(NEED_NAME, AMOUNT);

    boolean result = userFileDAO.removeFromCart(username, NEED_NAME);
    assertEquals(true, result);

    Double actual = fundingBasket.get(NEED_NAME);
    assertEquals(null, actual);
  }

  @Test
  public void testRemoveFromCartDoesNotExist() throws IOException {
    String username = testUsers[0].getUsername();
    Map<String, Double> fundingBasket = testUsers[0].getFundingBasket();
    final String NEED_NAME = "Test Need";

    boolean result = userFileDAO.removeFromCart(username, NEED_NAME);
    assertEquals(false, result);

    Double actual = fundingBasket.get(NEED_NAME);
    assertEquals(null, actual);
  }

  @Test
  public void testRemoveFromCartUserDoesNotExist() throws IOException {
    String username = "NOT A USER";
    final String NEED_NAME = "Test Need";

    boolean result = userFileDAO.removeFromCart(username, NEED_NAME);
    assertEquals(false, result);
  }
}
