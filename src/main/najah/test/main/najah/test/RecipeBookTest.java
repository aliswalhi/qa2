package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import main.najah.code.Recipe;
import main.najah.code.RecipeBook;

@DisplayName("RecipeBook Tests")
public class RecipeBookTest {

    private Recipe createRecipe(String name, String price) throws Exception {
        Recipe recipe = new Recipe();
        recipe.setName(name);
        recipe.setPrice(price);
        recipe.setAmtCoffee("1");
        recipe.setAmtMilk("1");
        recipe.setAmtSugar("1");
        recipe.setAmtChocolate("1");
        return recipe;
    }

    @Test
    @DisplayName("Add valid recipe")
    void testAddRecipe() throws Exception {
        RecipeBook book = new RecipeBook();
        Recipe recipe = createRecipe("Mocha", "10");

        assertTrue(book.addRecipe(recipe));
        assertEquals("Mocha", book.getRecipes()[0].getName());
    }

    @Test
    @DisplayName("Adding duplicate recipe should fail")
    void testAddDuplicateRecipe() throws Exception {
        RecipeBook book = new RecipeBook();
        Recipe recipe1 = createRecipe("Mocha", "10");
        Recipe recipe2 = createRecipe("Mocha", "20");

        assertTrue(book.addRecipe(recipe1));
        assertFalse(book.addRecipe(recipe2));
    }

    @Test
    @DisplayName("Delete existing recipe")
    void testDeleteRecipe() throws Exception {
        RecipeBook book = new RecipeBook();
        Recipe recipe = createRecipe("Latte", "15");
        book.addRecipe(recipe);

        String deleted = book.deleteRecipe(0);

        assertEquals("Latte", deleted);
        assertNotNull(book.getRecipes()[0]);
    }

    @Test
    @DisplayName("Delete null recipe returns null")
    void testDeleteNullRecipe() {
        RecipeBook book = new RecipeBook();
        assertNull(book.deleteRecipe(0));
    }

    @Test
    @DisplayName("Edit existing recipe")
    void testEditRecipe() throws Exception {
        RecipeBook book = new RecipeBook();
        Recipe oldRecipe = createRecipe("Old", "10");
        Recipe newRecipe = createRecipe("New", "20");
        book.addRecipe(oldRecipe);

        String editedName = book.editRecipe(0, newRecipe);

        assertEquals("Old", editedName);
        assertEquals("", book.getRecipes()[0].getName());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2})
    @DisplayName("Recipe array indices are accessible")
    void testGetRecipesParameterized(int index) {
        RecipeBook book = new RecipeBook();
        assertNull(book.getRecipes()[index]);
    }

    @Test
    @DisplayName("Timeout test for recipe book")
    void testTimeout() {
        RecipeBook book = new RecipeBook();
        assertTimeout(Duration.ofSeconds(1), book::getRecipes);
    }
    @Test
    @DisplayName("Edit null recipe returns null")
    void testEditNullRecipe() throws Exception {
        RecipeBook book = new RecipeBook();
        Recipe recipe = createRecipe("Any", "10");
        assertNull(book.editRecipe(0, recipe));
    }
}