package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import main.najah.code.Recipe;

public class RecipeTest {

    @Test
    void testValidRecipe() throws Exception {
        Recipe r = new Recipe();
        r.setName("Mocha");
        r.setPrice("10");
        r.setAmtCoffee("1");
        r.setAmtMilk("1");
        r.setAmtSugar("1");
        r.setAmtChocolate("1");

        assertEquals("Mocha", r.getName());
        assertEquals(10, r.getPrice());
    }

    @Test
    void testInvalidCoffee() {
        Recipe r = new Recipe();
        assertThrows(Exception.class, () -> r.setAmtCoffee("-1"));
    }

    @Test
    void testInvalidMilk() {
        Recipe r = new Recipe();
        assertThrows(Exception.class, () -> r.setAmtMilk("abc"));
    }

    @Test
    void testInvalidPrice() {
        Recipe r = new Recipe();
        assertThrows(Exception.class, () -> r.setPrice("-5"));
    }
}