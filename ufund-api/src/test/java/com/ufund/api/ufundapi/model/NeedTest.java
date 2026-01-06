package com.ufund.api.ufundapi.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("Model-tier")
public class NeedTest {
    public Need need;

    // Create Need
    @BeforeEach
    public void setupNeed(){
        need = new Need("Need", NeedType.FOOD, 0.0, 10.0);
    }

    // Test getName Method
    @Test
    public void testGetName(){
        String actual = need.getName();
        assertEquals(actual, "Need");
    }

    // Test getType Method
    @Test
    public void testGetType(){
        NeedType actual = need.getType();
        assertEquals(actual, NeedType.FOOD);
    }

    // Test toString Method
    @Test
    public void testToString(){
        String actual = need.toString();
        assertEquals(actual, "Need: 0.0 raised of 10.0.");
    }

    // Test hashCode Method
    @Test
    public void testHashCode(){
        int actual = need.hashCode();
        assertEquals(actual, need.getName().hashCode());
    }

    // Test equals Method
    @Test
    public void testEqualsValid1(){
        Need need2 = need;
        boolean actual = need.equals(need2);
        assertEquals(actual, true);
    }

    @Test
    public void testEqualsValid2(){
        Need need2 = new Need("Need", NeedType.FOOD, 0.0, 10.0);
        boolean actual = need.equals(need2);
        assertEquals(actual, true);
    }

    @Test
    public void testEqualsInvalid(){
        Need need2 = new Need("!", NeedType.FOOD, 0.0, 10.0);
        boolean actual = need.equals(need2);
        assertEquals(actual, false);
    }
}