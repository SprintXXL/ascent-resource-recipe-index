package com.sprintxxl.ascentresourcerecipeindex.recipes.types.crafting.data;

import com.sprintxxl.ascentresourcerecipeindex.recipes.types.crafting.shape.CraftingRecipeShape;
import com.sprintxxl.ascentresourcerecipeindex.recipes.reciperesource.RecipeResource;

public class BasicRecipeData {

    private final CraftingRecipeShape shape;
    private final RecipeResource output;

    public BasicRecipeData(
            CraftingRecipeShape shape,
            RecipeResource output
    ) {
        this.shape = shape;
        this.output = output;
    }

    public CraftingRecipeShape getShape() {
        return shape;
    }

    public RecipeResource getOutput() {
        return output;
    }
}
