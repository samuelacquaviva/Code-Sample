package com.ufund.api.ufundapi.persistence;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.User;

@Component
public class UserFileDAO implements UserDAO {

    private static final Logger LOG = Logger.getLogger(UserFileDAO.class.getName());

    /**
     * A map containing all the users.
     */
    private Map<String, User> users;

    /**
     * A mapper between the User object and JSON formats
     */
    private ObjectMapper objectMapper;

    /**
     * The file being read and written to
     */
    private String filename;

    /**
     * Creates a User File Data Access Object
     * 
     * @param filename     Filename to read from and write to
     * @param objectMapper Provides JSON Object to/from Java Object serialization
     *                     and deserialization
     * 
     * @throws IOException
     */
    public UserFileDAO(@Value("${users.file}") String filename, ObjectMapper objectMapper) throws IOException {
        this.filename = filename;
        this.objectMapper = objectMapper;
        load();
    }

    /**
     * Loads {@linkplain User users} from the JSON file into the map
     * <br>
     * 
     * @return true if the file was read successfully
     * 
     * @throws IOException when file cannot be accessed or read from
     */
    private boolean load() throws IOException {
        User[] userArr = objectMapper.readValue(new File(filename), User[].class);
        users = new HashMap<>();
        for (User user : userArr) {
            users.put(user.getUsername(), user);
        }
        return true;
    }

    /** Saves the {@linkplain User users} from the map into the file as an array of
     * JSON objects
     * 
     * @return true if the {@link User users} were written successfully
     * 
     * @throws IOException when file cannot be accessed or written to
     */
    private boolean save() throws IOException {
        objectMapper.writeValue(new File(filename), users.values());
        return true;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<User> getUser(String username) throws IOException {
        synchronized (users) {
            return Optional.ofNullable(users.get(username));
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<User> createUser(User user) throws IOException {
        synchronized (users) {
            if (users.containsKey(user.getUsername())) {
                return Optional.empty();
            } else {
                User newUser = new User(user.getUsername(), new HashMap<>());
                users.put(newUser.getUsername(), newUser);
                save();
                return Optional.of(newUser);
            }
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean deleteUser(String username) throws IOException {
        synchronized (users) {
            User user = users.remove(username);
            if (user == null) return false;
            save();
            return true;
        }
    }

    /**
     * {@inheritdoc}
     */
    @Override
    public User addToCart(String username, String need, double amount) throws IOException {
        synchronized (users) {
            User user = users.get(username);
            if (user == null) {
                return null;
            }
            boolean worked = user.addNeed(need, amount);
            if (!worked) {
                return null;
            } else {
                save();
                return user;
            }
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean removeFromCart(String username, String needName) throws IOException {
        synchronized (users) {
            User user = users.get(username);
            if (user == null) 
                return false;
            boolean wasRemoved = user.removeNeed(needName);
            if (wasRemoved) {
                save();
                return true;
            }
            return false;
        }
    }
}
