package com.sprintxxl.ascentresourcerecipeindex.recipes.types.crafting.shape;

import com.sprintxxl.ascentresourcerecipeindex.recipes.reciperesource.RecipeResource;

import java.util.List;

public class ShapelessRecipe implements CraftingRecipeShape {

    private final List<RecipeResource> ingredients;

    public ShapelessRecipe(
            List<RecipeResource> ingredients
    ) {
        this.ingredients = List.copyOf(ingredients);
    }

    public List<RecipeResource> getIngredients() {
        return ingredients;
    }
}
