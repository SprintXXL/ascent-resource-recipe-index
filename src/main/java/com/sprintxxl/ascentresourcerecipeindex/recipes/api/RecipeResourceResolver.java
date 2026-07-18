package com.sprintxxl.ascentresourcerecipeindex.recipes.api;

import com.sprintxxl.ascentresourcerecipeindex.recipes.reciperesource.RecipeResource;
import com.sprintxxl.ascentresourcerecipeindex.recipes.reciperesource.RecipeResourceType;
import net.minecraft.item.ItemStack;

public final class RecipeResourceResolver {

    private RecipeResourceResolver() {}

    public static ItemStack createStack(RecipeResource recipeResource, int count) {

        if (recipeResource == null || recipeResource.getResource() == null) {
            return ItemStack.EMPTY;
        }

        if (recipeResource.getType() != RecipeResourceType.RESOURCE) {
            return ItemStack.EMPTY;
        }

        ItemStack stack = recipeResource.getResource().createStack(count);

        if (recipeResource.shouldMatchMeta()) {
            stack.setItemDamage(recipeResource.getMeta());
        }

        return stack;
    }

    public static ItemStack createStack(RecipeResource recipeResource) {

        if (recipeResource == null) {
            return ItemStack.EMPTY;
        }

        return createStack(recipeResource, recipeResource.getCount());
    }
}
