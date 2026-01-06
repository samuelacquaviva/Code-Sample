package com.ufund.api.ufundapi.model;

import java.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

public class Cupboard {
    
    /**
     * A mapping of the need's name to the need
     */
    private Map<String, Need> needs;

    /**
     * Cupboard constructor
     * Creates a new cupboard with the needs give
     * @param needs the initial needs to place in the cupboard
     */
    public Cupboard(Need[] needs) {
        this.needs = new HashMap<String, Need>();
        for (Need need : needs) {
            this.needs.put(need.getName(), need);
        }
    }

    /**
     * Checks if the need exists in the cupboard
     * @param name the name of the need
     * @return true if the need is in the cupboard
     */
    public boolean containsKey(String name) {
        return needs.containsKey(name);
    }

    /**
     * Creates a new collection of the current needs
     * 
     * @return A collection of all the needs
     */
    public Collection<Need> getNeeds() {
        return needs.values();
    }

    /**
     * Gets a need from the cupboard
     * @param name the name of the need to get
     * @return a need from the cupboard
     */
    public Need getNeed(String name) {
        return needs.get(name);
    }

    /**
     * Updates a need in the cupboard
     * If the need is not in the cupboard, nothing happens
     * @param need the need to update
     */
    public void replaceNeed(Need need) {
        needs.replace(need.getName(), need);
    }

    /**
     * Adds a need to the cupboard
     * @param need the need to add to the cupboard
     */
    public void addNeed(Need need) {
        needs.put(need.getName(), need);
    }

    /**
     * Removes a need from the cupboard
     * @param name the name of the need to remove
     */
    public void removeNeed(String name) {
        needs.remove(name);
    }

    /**
     * Returns a collection of all the needs that have the partial name in their name
     * @param partialName the substring that a need must include in its name to be included
     * @return a collection of needs the contain the partial name
     */
    public Collection<Need> searchNeeds(String partialName) {
        Collection<Need> needs = this.needs.values();
        if (partialName.length() == 0) return needs;

        Collection<Need> results = new ArrayList<>();
        String searchString = partialName.toLowerCase();

        for (Need need : needs) {
            String name = need.getName().toLowerCase();
            if (name.contains(searchString)) {
                results.add(need);
            }
        }
        return results;
    }
}
