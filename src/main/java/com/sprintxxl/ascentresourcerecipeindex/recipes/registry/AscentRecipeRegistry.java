package com.sprintxxl.ascentresourcerecipeindex.recipes.registry;

import com.sprintxxl.ascentresourcerecipeindex.recipes.AscentRecipe;
import net.minecraft.util.ResourceLocation;

import java.util.*;

public final class AscentRecipeRegistry {

    private AscentRecipeRegistry() {}

    private static final Map<ResourceLocation, AscentRecipe> RECIPES = new LinkedHashMap<>();

    public static void register(AscentRecipe recipe) {

        Objects.requireNonNull(recipe, "recipe cannot be null");

        ResourceLocation recipeID = recipe.getID();

        if (recipeID == null || recipeID.toString().isEmpty()) {
            throw new IllegalArgumentException(
                    "RecipeID cannot be null"
            );
        }

        if (RECIPES.containsKey(recipeID)) {
            throw new IllegalArgumentException(
                    "Recipe already registered: " + recipeID
            );
        }

        RECIPES.put(recipeID, recipe);
    }

    public static List<AscentRecipe> getAllRecipes() {
        return new ArrayList<>(RECIPES.values());
    }

    public static AscentRecipe getRecipe(ResourceLocation id) {
        return RECIPES.get(id);
    }

    public static <T extends AscentRecipe> List<T> getRecipes(Class<T> recipeType) {

        List<T> recipes = new ArrayList<>();

        for (AscentRecipe recipe : RECIPES.values()) {

            if (recipeType.isInstance(recipe)) {
                recipes.add(recipeType.cast(recipe));
            }
        }

        return recipes;
    }
}
