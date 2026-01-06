package com.ufund.api.ufundapi.model;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("Model-tier")
public class CupboardTest {
    public Cupboard cupboard;
    public Need[] needs;

    // Create
    @BeforeEach
    public void setupTestCupboard(){
        needs = new Need[3];
        Need need0 = new Need("Need 0", NeedType.EDUCATION, 0.0, 100.0);
        Need need1 = new Need("Need 1", NeedType.FOOD, 10.0, 50.0);
        Need need2 = new Need("Need 2", NeedType.MEDICAL, 5.0, 15.0);
        
        needs[0] = need0;
        needs[1] = need1;
        needs[2] = need2;

        cupboard = new Cupboard(needs);
    }

    // Test containsKey Method
    @Test
    public void testContainsKeyTrue(){
        String key = "Need 1";
        boolean actual = cupboard.containsKey(key);
        assertEquals(actual, true);
    }

    @Test
    public void testContainsKeyFalse(){
        String key = "Need 3";
        boolean actual = cupboard.containsKey(key);
        assertEquals(actual, false);
    }

    // Test getNeeds Method
    @Test
    public void testGetNeeds(){
        Collection<Need> needsCollection = cupboard.getNeeds();
        assertEquals(needsCollection.contains(needs[0]), true);
        assertEquals(needsCollection.contains(needs[1]), true);
        assertEquals(needsCollection.contains(needs[2]), true);
        assertEquals(needsCollection.size(), 3);
    }

    // Test getNeed Method
    @Test
    public void testGetNeedTrue(){
        String name = "Need 0";
        Need actual = cupboard.getNeed(name);
        assertEquals(actual, new Need("Need 0", NeedType.EDUCATION, 0.0, 100.0));
    }

    @Test
    public void testGetNeedFalse(){
        String name = "Invalid Name";
        Need actual = cupboard.getNeed(name);
        assertEquals(actual, null);
    }

    // Test replaceNeed Method
    @Test
    public void testReplaceNeedValid(){
        Need need0 = new Need("Need 0", NeedType.EDUCATION, 7.0, 100.0);
        cupboard.replaceNeed(need0);
        Need updatedNeed0 = cupboard.getNeed(need0.getName());
        assertEquals(need0, updatedNeed0);
    }

    @Test
    public void testReplaceNeedInvalid(){
        Need invalidNeed = new Need("Invalid Need", NeedType.EDUCATION, 7.0, 100.0);
        cupboard.replaceNeed(invalidNeed);
        Need updatedInvalidNeed = cupboard.getNeed(invalidNeed.getName());
        assertEquals(updatedInvalidNeed, null);
    }

    // Test addNeed Method
    @Test
    public void testAddNeed(){
        Need need3 = new Need("Need 3", NeedType.EDUCATION, 7.0, 100.0);
        cupboard.addNeed(need3);
        assertEquals(cupboard.containsKey(need3.getName()), true);
    }

    // Test removeNeed Method
    @Test
    public void testRemoveNeed(){
        String name = "Need 0";
        cupboard.removeNeed(name);
        assertEquals(cupboard.containsKey(name), false);
    }

    // Test searchNeeds Method
    @Test
    public void testSearchNeedsValid(){
        String partialName = "N";
        Collection<Need> results = cupboard.searchNeeds(partialName);
        assertEquals(results.contains(needs[0]), true);
        assertEquals(results.contains(needs[1]), true);
        assertEquals(results.contains(needs[2]), true);
    }

    @Test
    public void testSearchNeedsValid2(){
        String partialName = "Need 0";
        Collection<Need> results = cupboard.searchNeeds(partialName);
        assertEquals(results.contains(needs[0]), true);
    }

    @Test
    public void testSearchNeedsInvalid(){
        String partialName = "!";
        Collection<Need> results = cupboard.searchNeeds(partialName);
        assertEquals(results.size(), 0);
    }
}