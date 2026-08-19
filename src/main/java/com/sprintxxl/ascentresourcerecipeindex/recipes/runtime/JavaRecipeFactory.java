package com.sprintxxl.ascentresourcerecipeindex.recipes.runtime;

import com.sprintxxl.ascentframeworks.recipe.types.crafting.CraftingRecipe;
import com.sprintxxl.ascentframeworks.recipe.types.custom.CustomRecipe;
import com.sprintxxl.ascentresourcerecipeindex.recipes.runtime.recipes.BasicJavaRecipe;
import net.minecraft.item.crafting.IRecipe;

public final class JavaRecipeFactory {

    private JavaRecipeFactory() {}

    public static IRecipe create(CraftingRecipe definition) {

        if (definition == null) {
            return null;
        }

        return new BasicJavaRecipe(definition);
    }

    public static IRecipe create(CustomRecipe definition) {

        if (definition == null || !definition.isIRecipe()) {
            return null;
        }

        IRecipe recipe = definition.createForgeRecipe();
        recipe.setRegistryName(definition.getID());

        return recipe;
    }
}
