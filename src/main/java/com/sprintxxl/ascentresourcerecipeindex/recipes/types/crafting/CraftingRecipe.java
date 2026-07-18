package com.sprintxxl.ascentresourcerecipeindex.recipes.types.crafting;

import com.sprintxxl.ascentresourcerecipeindex.recipes.shared.Category;
import com.sprintxxl.ascentresourcerecipeindex.recipes.types.crafting.data.BasicRecipeData;
import net.minecraft.util.ResourceLocation;

public final class CraftingRecipe implements com.sprintxxl.ascentresourcerecipeindex.recipes.AscentRecipe {

    private final ResourceLocation recipeID;
    private final Category category;
    private final BasicRecipeData data;

    public CraftingRecipe(
            ResourceLocation recipeID,
            Category category,
            BasicRecipeData data
    ) {
        this.recipeID = recipeID;
        this.category = category;
        this.data = data;
    }

    @Override
    public ResourceLocation getID() {
        return recipeID;
    }

    public Category getCategory() {
        return category;
    }

    public BasicRecipeData getData() {
        return data;
    }
}
