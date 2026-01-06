package com.ufund.api.ufundapi.persistence;

import java.io.IOException;
import java.util.Collection;

import com.ufund.api.ufundapi.model.Need;

public interface CupboardDAO {

    /**
     * Returns the cupboard which is a {@linkplain Collection collection} of {@linkplain Need needs}.
     * 
     * @return the cupboard, which may be empty
     * 
     * @throws IOException if there is an issue with underlying storage
     * 
     * @author Andrea Egan
     */
    Collection<Need> getCupboard() throws IOException;

    /**
     * Retrieves a {@linkplain Need need} with the given name
     * 
     * @param name The name of the {@link Need need} to get
     * 
     * @return a {@link Need need} object with the matching name
     *         <br>
     *         null if no {@link Need need} with a matching name is found
     * 
     * @throws IOException if an issue with underlying storage
     */
    Need getNeed(String name) throws IOException;

    /**
     * Retrieves a {@linkplain Collection collection} of {@linkplain Need needs} with the given names<br>
     * 
     * If a need is not found, then it is not included in the result
     * 
     * @param needNames The names of the {@link Need needs} to get
     * 
     * @return a {@link Collection collection} of all the {@link Need needs} found
     * 
     * @throws IOException if an issue with underlying storage
     */
    Collection<Need> validateNeedNames(Collection<String> names) throws IOException;

    /**
     * Creates and saves a {@linkplain Need need}
     * 
     * @param need {@linkplain Need need} object to be created and saved
     *             <br>
     *             A new need is created if there is no need currently with the same
     *             name
     *             Fails if the need has the same name as one already created
     *
     * @return new {@link Need need} if successful, false otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
    Need createNeed(Need need) throws IOException;

    /**
     * Updates and saves a {@linkplain Need need}
     * 
     * @param {@link Need need} object to be updated and saved
     * 
     * @return updated {@link Need need} if successful, null if
     * {@link Need need} could not be found
     * 
     * @throws IOException if underlying storage cannot be accessed
     */
    Need updateNeed(Need need) throws IOException;

    /**
     * Deletes a {@linkplain Need need} with the given name
     *
     * @param name The name of the {@link Need need}
     * 
     * @return true if the {@link Need need} was deleted
     *         <br>
     *         false if need with the given name does not exist
     * 
     * @throws IOException if underlying storage cannot be accessed
     */
    boolean deleteNeed(String name) throws IOException;

    /**
     * Returns a {@linkplain Collection collection} of all {@linkplain Need needs} which include the partialName in their name
     * 
     * @param partialName the subtring that a returned {@link Need need} must contain in its name
     * @return the {@link Collection collection} of all {@link Need needs} which meet the criteria
     * @throws IOException if there is an issue with underlying storage
     */
    Collection<Need> searchNeeds(String partialName) throws IOException;
}
