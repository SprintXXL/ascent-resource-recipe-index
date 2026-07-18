package com.sprintxxl.ascentresourcerecipeindex.recipes.types.crafting.shape;

import com.sprintxxl.ascentresourcerecipeindex.recipes.reciperesource.RecipeResource;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class ShapedRecipe implements CraftingRecipeShape {

    private final String[] pattern;
    private final Map<Character, RecipeResource> keys;

    public ShapedRecipe(
            String[] pattern,
            Map<Character, RecipeResource> keys
    ) {
        this.pattern = pattern.clone();
        this.keys = new LinkedHashMap<>(keys);
    }

    public String[] getPattern() {
        return pattern.clone();
    }

    public Map<Character, RecipeResource> getKeys() {
        return Collections.unmodifiableMap(keys);
    }

    public static String[] Pattern(String... rows) {
        return rows;
    }
}
