package com.sprintxxl.ascentresourcerecipeindex.recipes.types.custom;

import com.sprintxxl.ascentresourcerecipeindex.recipes.AscentRecipe;
import com.sprintxxl.ascentresourcerecipeindex.recipes.shared.Category;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;

import java.util.function.Supplier;

public final class CustomRecipe implements AscentRecipe {

    private final ResourceLocation recipeID;
    private final Category category;
    private final Class<?> recipeClass;
    private final Supplier<? extends IRecipe> forgeRecipeFactory;

    public CustomRecipe(
            ResourceLocation recipeID,
            Category category,
            Class<?> recipeClass
    ) {
        this.recipeID = recipeID;
        this.category = category;
        this.recipeClass = recipeClass;
        this.forgeRecipeFactory = null;
    }

    public CustomRecipe(
            ResourceLocation recipeID,
            Category category,
            Class<?> recipeClass,
            Supplier<? extends IRecipe> forgeRecipeFactory
    ) {
        this.recipeID = recipeID;
        this.category = category;
        this.recipeClass = recipeClass;
        this.forgeRecipeFactory = forgeRecipeFactory;
    }

    @Override
    public ResourceLocation getID() {
        return recipeID;
    }

    public Category getCategory() {
        return category;
    }

    public Class<?> getRecipeClass() {
        return recipeClass;
    }

    public boolean isIRecipe() {
        return forgeRecipeFactory != null;
    }

    public IRecipe createForgeRecipe() {

        if (forgeRecipeFactory == null) {
            throw new IllegalStateException(
                    "Recipe " + recipeID + " has no Forge recipe factory"
            );
        }

        return forgeRecipeFactory.get();
    }
}
