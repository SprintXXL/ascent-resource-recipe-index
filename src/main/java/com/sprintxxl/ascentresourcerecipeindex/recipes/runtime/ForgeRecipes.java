package com.sprintxxl.ascentresourcerecipeindex.recipes.runtime;

import com.sprintxxl.ascentresourcerecipeindex.recipes.registry.AscentRecipeRegistry;
import com.sprintxxl.ascentresourcerecipeindex.recipes.runtime.removal.RecipeRemovalHandler;
import com.sprintxxl.ascentresourcerecipeindex.recipes.runtime.removal.RecipeRemovalRegistry;
import com.sprintxxl.ascentresourcerecipeindex.recipes.types.crafting.CraftingRecipe;
import com.sprintxxl.ascentresourcerecipeindex.recipes.types.custom.CustomRecipe;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber
public class ForgeRecipes {

    private ForgeRecipes() {}

    @SubscribeEvent
    public static void registerRecipes(RegistryEvent.Register<IRecipe> event) {

        RecipeRemovalRegistry.registerRecipeRemovals();

        for (ResourceLocation id : RecipeRemovalRegistry.getRemovedRecipes()) {
            RecipeRemovalHandler.removeRecipe(event, id);
        }

        for (CraftingRecipe definition : AscentRecipeRegistry.getRecipes(CraftingRecipe.class)) {

            IRecipe recipe = JavaRecipeFactory.create(definition);

            if (recipe != null) {
                event.getRegistry().register(recipe);
            }
        }

        for (CustomRecipe definition : AscentRecipeRegistry.getRecipes(CustomRecipe.class)) {

            IRecipe recipe = JavaRecipeFactory.create(definition);

            if (recipe != null) {
                event.getRegistry().register(recipe);
            }
        }
    }
}
