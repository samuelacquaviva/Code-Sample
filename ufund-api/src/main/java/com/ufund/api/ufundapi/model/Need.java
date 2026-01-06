package com.ufund.api.ufundapi.model;

import java.util.logging.Logger;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Need {
    private static final Logger LOG = Logger.getLogger(Need.class.getName());

    /**
     * The goal of the need
     */
    @JsonProperty("goal")
    private double goal;

    /**
     * The amount raised so far
     */
    @JsonProperty("accumulated")
    private double accumulated;

    /**
     * The name of the need
     */
    @JsonProperty("name")
    private String name;

    /**
     * The type of the need
     */
    @JsonProperty("type")
    private NeedType type;

    /**
     * Creates a new Need with a given name
     * 
     * @param name        the name of the need
     * @param type        the need type
     * @param accumulated the amount raised
     * @param goal        the amount needed
     */
    public Need(@JsonProperty("name") String name, @JsonProperty("type") NeedType type,
            @JsonProperty("accumulated") double accumulated, @JsonProperty("goal") double goal) {
        this.name = name;
        this.type = type;
        this.accumulated = accumulated;
        this.goal = goal;
    }

    /**
     * Copy constructor for the need class
     * Creates a new need with the same attributes as the other need
     * 
     * @param need the need to copy
     */
    public Need(Need need) {
        this.name = need.name;
        this.type = need.type;
        this.accumulated = need.accumulated;
        this.goal = need.goal;
    }

    /**
     * Gets the name of the need
     * 
     * @return the name of the need
     */
    public String getName() {
        return this.name;
    }

    /**
     * Gets the type of the need
     * 
     * @return the need type
     */
    public NeedType getType() {
        return this.type;
    }

    /**
     * Gets the accumulated amount of money for the need
     * 
     * @return the accumulated amount of money for the need
     */
    public Double getAccumulated() {
        return this.accumulated;
    }

    /**
     * Gets the goal for the need
     * 
     * @return the goal for the need
     */
    public Double getGoal() {
        return this.goal;
    }

    @Override
    public String toString() {
        return name + ": " + accumulated + " raised of " + goal + ".";
    }

    @Override
    public int hashCode() {
        return this.name.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Need need) {
            return this.name == need.name;
        } else {
            return false;
        }
    }
}
