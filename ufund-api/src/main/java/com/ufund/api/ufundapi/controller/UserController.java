package com.ufund.api.ufundapi.controller;

import java.io.IOException;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ufund.api.ufundapi.model.User;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.persistence.UserDAO;

@RestController
@RequestMapping("user")
public class UserController {
    
    private static final Logger LOG = Logger.getLogger(CupboardController.class.getName());

    /**
     * The user DAO for this controller
     */
    private UserDAO userDao;

    /**
     * Creates a REST API controller to reponds to requests
     * 
     * @param userDao The {@link UserDAO User Data Access Object} to perform
     *                    CRUD operations
     *                    <br>
     *                    This dependency is injected by the Spring Framework
     */
    public UserController(UserDAO userDao) {
        this.userDao = userDao;
    }

    /**
     * Responds to the GET request for a {@linkplain User user} with the given username
     * 
     * @param username The {@link User user}'s username
     * 
     * @return ResponseEntity with {@link User user} object and HTTP status OK if found<br>
     *         ResponseEntity with HTTP status of NOT_FOUND if not found<br>
     *         ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @GetMapping("/{username}")
    public ResponseEntity<User> getUser(@PathVariable String username) {
        LOG.info("GET /user/" + username);

        try {
            Optional<User> user = userDao.getUser(username);
            if (user.isPresent())
                return new ResponseEntity<>(user.get(), HttpStatus.OK);
            else
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Creates a {@linkplain User user} with the provided user object
     * 
     * @param need - The {@link User user} to create
     * 
     * @return ResponseEntity with created {@link User user} object and HTTP status
     *         of CREATED<br>
     *         ResponseEntity with HTTP status of CONFLICT if {@link User user}
     *         object already exists<br>
     *         ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @PostMapping("")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        LOG.info("POST /user " + user);

        try {
            Optional<User> newUser = userDao.createUser(user);
            if (newUser.isPresent())
                return new ResponseEntity<>(newUser.get(), HttpStatus.CREATED);
            else
                return new ResponseEntity<>(HttpStatus.CONFLICT);
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Adds the given {@linkplain Need need} to the specified {@linkplain User user}'s funding basket
     * @param username the name of the {@link User user} to give need
     * @param needName the name of the {@link Need need}
     * @param amount the ammount the user wishes to contribute
     * @return
     */
    @PutMapping("/{username}")
    public ResponseEntity<User> addToCart(@PathVariable String username, @RequestParam String needName, @RequestParam double amount) {
        LOG.info("POST /user " + username + " needName=" + needName + " amount=" + amount);

        try {
            User user = userDao.addToCart(username, needName, amount);
            if (user != null) {
                return new ResponseEntity<>(user, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Removes a {@linkplain Need need} from a {@linkplain User user}'s funding basket.
     * 
     * @param username the username of the {@link User user}
     * 
     * @param needName the name of the {@link Need need} to remove
     * 
     * @return ResponseEntity wuth HTTP status of OK and {@link User user} body if deleted<br>
     *         ResponseEntity with HTTP status of NOT_FOUND and {@link User user} body if the
     *         {@link User user} is found but the {@link Need need} is not found<br>
     *         ResponseEntity with Http status of NOT_FOUND and no body if the {@link User user}
     *         was not found<br>
     *         ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @DeleteMapping("/{username}/{needName}")
    public ResponseEntity<User> removeFromCart(@PathVariable String username, @PathVariable String needName) {
        LOG.info("DELETE /user/" + username + "/" + needName);

        try {
            // removeFromCart must be called before getUser
            boolean successful = userDao.removeFromCart(username, needName);
            Optional<User> user = userDao.getUser(username);
            if (user.isPresent()) {
                if (successful)
                    return new ResponseEntity<>(user.get(), HttpStatus.OK);
                else
                    return new ResponseEntity<>(user.get(), HttpStatus.NOT_FOUND);
            } else
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Deletes the {@linkplain User user} with the given username
     * 
     * @param name The username of the {@link User user} to deleted
     * 
     * @return ResponseEntity with HTTP status of OK if deleted<br>
     *         ResponseEntity with HTTP status of NOT_FOUND if not found<br>
     *         ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @DeleteMapping("/{username}")
    public ResponseEntity<User> deleteUser(@PathVariable String username) {
        LOG.info("DELETE /user/" + username);

        try {
            boolean successful = userDao.deleteUser(username);
            if (successful)
                return new ResponseEntity<>(HttpStatus.OK);
            else
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
