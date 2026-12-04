package shweta.kumari.MySpringbootApp.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import shweta.kumari.MySpringbootApp.model.Recipe;
import shweta.kumari.MySpringbootApp.service.RecipeService;

import java.util.List;

@RestController
@RequestMapping("/recipes")
public class RecipeController {

    @Autowired
    RecipeService recipeService;

    // Get all recipes
    @GetMapping("/")
    public List<Recipe> listRecipes() {
        return recipeService.getAllRecipes();
    }

    // Add a recipe
    @PostMapping("/add")
    public Recipe addRecipe(@RequestBody Recipe recipe) {
        return recipeService.saveRecipe(recipe);
    }

    // Update a recipe
    @PutMapping("/update/{recipeId}")
    public Recipe updateRecipe(
            @PathVariable Long recipeId,
            @RequestBody Recipe recipe) {

        return recipeService.updateRecipe(recipeId, recipe);
    }

    // Delete a recipe
    @DeleteMapping("/delete/{recipeId}")
    public String deleteRecipe(@PathVariable Long recipeId) {
        recipeService.deleteRecipe(recipeId);
        return "Recipe deleted successfully";
    }

    // Get recipe by ID
    @GetMapping("/{recipeId}")
    public Recipe getRecipeById(@PathVariable Long recipeId) {
        return recipeService.getRecipeById(recipeId);
    }
}