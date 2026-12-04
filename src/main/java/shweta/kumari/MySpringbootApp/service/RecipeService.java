package shweta.kumari.MySpringbootApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import shweta.kumari.MySpringbootApp.model.Recipe;
import shweta.kumari.MySpringbootApp.repository.RecipeRepository;

import java.util.List;

@Service
public class RecipeService {

    @Autowired
    RecipeRepository recipeRepository;

   public List<Recipe> getAllRecipes(){
       return recipeRepository.findAll();
   }

    public Recipe getRecipeById(Long id){
       return recipeRepository.findById(id).orElseThrow(()->new RuntimeException("Recipe not found"));
    }

    public Recipe saveRecipe(Recipe recipe) {
        return recipeRepository.save(recipe);
    }

    public void deleteRecipe(Long id) {
        recipeRepository.deleteById(id);
    }

    public Recipe updateRecipe(Long id, Recipe recipe) {

        Recipe existingRecipe = getRecipeById(id);

        existingRecipe.setName(recipe.getName());
        existingRecipe.setCuisine(recipe.getCuisine());
        existingRecipe.setIngredients(recipe.getIngredients());
        existingRecipe.setCookingTime(recipe.getCookingTime());
        existingRecipe.setServings(recipe.getServings());
        return recipeRepository.save(existingRecipe);
    }
}
