package com.ufund.api.ufundapi.persistence;

import java.util.ArrayList;
import java.util.Collection;
import java.io.File;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.Cupboard;

import java.util.logging.Logger;

@Component
public class CupboardFileDAO implements CupboardDAO {

    private static final Logger LOG = Logger.getLogger(CupboardFileDAO.class.getName());

    /**
     * A cupboard object that conatians all the needs
     */
    private Cupboard cupboard;

    /**
     * A mapper between the Need object and JSON formats
     */
    private ObjectMapper objectMapper;

    /**
     * The file being read and written to
     */
    private String filename;

    /**
     * Creates a Need File Data Access Object
     * 
     * @param filename     Filename to read from and write to
     * @param objectMapper Provides JSON Object to/from Java Object serialization
     *                     and deserialization
     * 
     * @throws IOException
     */
    public CupboardFileDAO(@Value("${needs.file}") String filename, ObjectMapper objectMapper) throws IOException {
        this.filename = filename;
        this.objectMapper = objectMapper;
        load();
    }

    /**
     * Loads {@linkplain Need needs} from the JSON file into the map
     * <br>
     * 
     * @return true if the file was read successfully
     * 
     * @throws IOException when file cannot be accessed or read from
     */
    private boolean load() throws IOException {
        Need[] needArr = objectMapper.readValue(new File(filename), Need[].class);
        cupboard = new Cupboard(needArr);
        return true;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Need updateNeed(Need need) throws IOException {
        synchronized(cupboard) {
            if (!cupboard.containsKey(need.getName())) {
                return null;  // Need does not exist
            }
            cupboard.replaceNeed(need);
            save();
            return need;
        }
    }
    
    /**
     * Saves the {@linkplain Need needs} from the map into the file as an array of
     * JSON objects
     * 
     * @return true if the {@link Need needs} were written successfully
     * 
     * @throws IOException when file cannot be accessed or written to
     */
    private boolean save() throws IOException {
        Collection<Need> needArr = cupboard.getNeeds();
        objectMapper.writeValue(new File(filename), needArr);
        return true;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Need getNeed(String name) throws IOException {
        synchronized (cupboard) {
            if (cupboard.containsKey(name)) {
                return cupboard.getNeed(name);
            } else
                return null;
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Collection<Need> validateNeedNames(Collection<String> names) throws IOException {
        Collection<Need> result = new ArrayList<>();
        synchronized (cupboard) {
            for (String name : names) {
                if (cupboard.containsKey(name)) {
                    result.add(cupboard.getNeed(name));
                }
            }
            return result;
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Need createNeed(Need need) throws IOException {
        synchronized (cupboard) {
            if (cupboard.containsKey(need.getName())) {
                return null;
            } else {
                Need newNeed = new Need(need);
                cupboard.addNeed(newNeed);
                save();
                return newNeed;
            }
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Collection<Need> getCupboard() throws IOException {
        synchronized (cupboard) {
            return cupboard.getNeeds();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean deleteNeed(String name) throws IOException {
        synchronized (cupboard) {
            if (cupboard.containsKey(name)) {
                cupboard.removeNeed(name);
                return save();
            } else
                return false;
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Collection<Need> searchNeeds(String partialName) throws IOException {
        synchronized (cupboard) {
            return cupboard.searchNeeds(partialName);
        }
    }
}

