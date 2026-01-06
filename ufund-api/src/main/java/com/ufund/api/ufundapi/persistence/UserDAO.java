package com.ufund.api.ufundapi.persistence;

import java.io.IOException;
import java.util.Optional;

import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.User;

public interface UserDAO {

    /**
     * Returns a {@linkplain User user} saved in the system by a given username
     * 
     * @param username the {@link User user}'s username
     * 
     * @return the {@link User user} if it was found in the system, otherwise an empty {@linkplain Optional optional}
     * 
     * @throws IOException if there is an issue with the underlying storage
     * 
     * @author Andrea Egan
     */
    Optional<User> getUser(String username) throws IOException;

    /**
     * Creates and saves a {@linkplain User user} in the system
     * 
     * @param user {@linkplain Need user} object to be created and saved
     *             <br>
     *             A new user is created if no user previously exists with the same
     *             username. Fails otherwise.
     * 
     * @return the new {@link User user} if sucessful, an empty {@linkplain Optional optional} otherwise
     * 
     * @throws IOException if there is an issue with the underlying storage
     * 
     * @author Andrea Egan
     */
    Optional<User> createUser(User user) throws IOException;

    /**
     * Deletes the {@linkplain User user) with the given username
     * 
     * @param username the {@link User user}'s username
     * 
     * @return true if the {@link User user} was successfully deleted, false otherwise
     * 
     * @throws IOException if there is an issue with the underlying storage
     * 
     * @author Andrea Egan
     */
    boolean deleteUser(String username) throws IOException;

    /**
     * Adds the need to the user's cart with the amount contributed
     * 
     * @param username the name of the user
     * 
     * @param name the name of the need
     * 
     * @param amount the amount the user wishes to contribute
     * 
     * @return the user if the need was successfully added
     * 
     * @throws IOException if there is an issue with the underlying storage
     * 
     * @author Nathaniel Jarrett
     */
    User addToCart(String username, String name, double amount) throws IOException;

    /**
     * Removes the {@linkplain Need} from the {@linkplain User user}'s funding basket.
     * 
     * @param username the {@link User user}'s username
     * 
     * @param needName the {@link Need need}'s name
     * 
     * @return true if the {@link Need need} was removed
     *         <br>
     *         false if {@link Need need} with the given name does not exist
     *         <br>
     *         or the {@link User user} with the given username does not exist
     * 
     * @throws IOException if there is an issue with the underlying storage
     * 
     * @author Andrea Egan
     */
    boolean removeFromCart(String username, String needName) throws IOException;
}
