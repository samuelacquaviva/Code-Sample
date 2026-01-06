package com.ufund.api.ufundapi.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.ufund.api.ufundapi.persistence.*;
import com.ufund.api.ufundapi.model.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@Tag("Controller-tier")
public class UserControllerTest {

    private UserDAO mockUserDAO;
    private UserController controller;

    // create
    @BeforeEach
    public void setupUserController() {
        mockUserDAO = mock(UserDAO.class);
        controller = new UserController(mockUserDAO);
    }

    // Get user tests
    @Test
    public void testGetUser() throws IOException {
        Map<String, Double> fundingBasket = new HashMap<>();
        fundingBasket.put("Need1", 0.0);
        fundingBasket.put("Need2", 0.0);
        fundingBasket.put("Need3", 0.0);
        User user = new User("Bobby", fundingBasket);
        when(mockUserDAO.getUser(user.getUsername())).thenReturn(Optional.of(user));
        ResponseEntity<User> response = controller.getUser(user.getUsername());
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(user, response.getBody());
    }

    @Test
    public void testGetUserNotFound() throws IOException {
        String username = "BobbyNotFound";
        when(mockUserDAO.getUser(username)).thenReturn(Optional.empty());
        ResponseEntity<User> response = controller.getUser(username);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testGetUserHandleException() throws Exception {
        String username = "evil username";
        doThrow(new IOException()).when(mockUserDAO).getUser(username);
        ResponseEntity<User> response = controller.getUser(username);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    // Create user tests
    @Test
    public void testCreateUser() throws IOException {
        Map<String, Double> fundingBasket = new HashMap<>();
        fundingBasket.put("dinero", 0.0);
        fundingBasket.put("mas dinero", 0.0);
        fundingBasket.put("mucho mas dinero", 0.0);
        User user = new User("CA Jose", fundingBasket);
        when(mockUserDAO.createUser(user)).thenReturn(Optional.of(user));
        ResponseEntity<User> response = controller.createUser(user);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(user, response.getBody());
    }

    @Test
    public void testCreateUserAlreadyExists() throws IOException {
        Map<String, Double> fundingBasket = new HashMap<>();
        User user = new User("CA Jose #2", fundingBasket);
        when(mockUserDAO.createUser(user)).thenReturn(Optional.empty());
        ResponseEntity<User> response = controller.createUser(user);
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
    }

    @Test
    public void testCreateUserHandleException() throws IOException {
        Map<String, Double> fundingBasket = new HashMap<>();
        User user = new User("Evil CA Jose", fundingBasket);
        doThrow(new IOException()).when(mockUserDAO).createUser(user);
        ResponseEntity<User> response = controller.createUser(user);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    // Remove from cart tests
    @Test
    public void testRemoveFromCart() throws IOException {
        final String USERNAME = "Bobby";
        final String NEED_NAME = "Need1";
        Map<String, Double> fundingBasket = new HashMap<>();
        fundingBasket.put(NEED_NAME, 1.0);
        User user = new User(USERNAME, fundingBasket);
        when(mockUserDAO.getUser(USERNAME)).thenReturn(Optional.of(user));
        when(mockUserDAO.removeFromCart(USERNAME, NEED_NAME)).thenReturn(true);

        ResponseEntity<User> response = controller.removeFromCart(USERNAME, NEED_NAME);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(user, response.getBody());
    }

    @Test
    public void testRemoveFromCartDoesNotExist() throws IOException {
        final String USERNAME = "Bobby";
        final String NEED_NAME = "Not Found";
        Map<String, Double> fundingBasket = new HashMap<>();
        fundingBasket.put(NEED_NAME, 1.0);
        User user = new User(USERNAME, fundingBasket);
        when(mockUserDAO.getUser(USERNAME)).thenReturn(Optional.of(user));
        when(mockUserDAO.removeFromCart(USERNAME, NEED_NAME)).thenReturn(false);

        ResponseEntity<User> response = controller.removeFromCart(USERNAME, NEED_NAME);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals(user, response.getBody());
    }

    @Test
    public void testRemoveFromCartUserDoesNotExist() throws IOException {
        final String USERNAME = "Not Found";
        final String NEED_NAME = "Not Found";
        when(mockUserDAO.getUser(USERNAME)).thenReturn(Optional.empty());
        when(mockUserDAO.removeFromCart(USERNAME, NEED_NAME)).thenReturn(false);

        ResponseEntity<User> response = controller.removeFromCart(USERNAME, NEED_NAME);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    public void testRemoveFromCartHandleException() throws IOException {
        final String USERNAME = "Error";
        final String NEED_NAME = "Error";

        doThrow(new IOException()).when(mockUserDAO).removeFromCart(USERNAME, NEED_NAME);

        ResponseEntity<User> response = controller.removeFromCart(USERNAME, NEED_NAME);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());
    }

    // Delete user tests
    @Test
    public void testDeleteUser() throws IOException {
        String username = "CA Jose";
        when(mockUserDAO.deleteUser(username)).thenReturn(true);

        ResponseEntity<User> response = controller.deleteUser(username);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testDeleteUserNotFound() throws IOException {
        String username = "CA Jose #2";
        when(mockUserDAO.deleteUser(username)).thenReturn(false);
        ResponseEntity<User> response = controller.deleteUser(username);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testDeleteUserHandleException() throws IOException {
        String username = "NeedCupboard.java";
        doThrow(new IOException()).when(mockUserDAO).deleteUser(username);
        ResponseEntity<User> response = controller.deleteUser(username);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testAddToCart() throws IOException {
        String username = "Prokofiev";
        String needName = "HELP";
        double amount = 0.01;
        User user = new User(username, new HashMap<String, Double>());
        when(mockUserDAO.addToCart(username, needName, amount)).thenReturn(user);
        ResponseEntity<User> response = controller.addToCart(username, needName, amount);
        assertEquals(response.getBody(), user);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testAddToCartConflict() throws IOException {
        String username = "Stravinsky";
        String needName = "HELP";
        double amount = 0.01;
        when(mockUserDAO.addToCart(username, needName, amount)).thenReturn(null);
        ResponseEntity<User> response = controller.addToCart(username, needName, amount);
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
    }

    @Test
    public void testAddToCartException() throws IOException {
        String username = "Shostakovich";
        String needName = "HELP";
        double amount = 0.01;
        doThrow(new IOException()).when(mockUserDAO).addToCart(username, needName, amount);
        ResponseEntity<User> response = controller.addToCart(username, needName, amount);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }
}