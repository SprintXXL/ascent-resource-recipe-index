package com.sprintxxl.ascentresourcerecipeindex.recipes.runtime.removal;

import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.registries.IForgeRegistry;

import static com.SprintXXL.ascentresourcerecipeindex.Reference.MODID;
import static com.sprintxxl.ascenthub.global.Logging.printInfo;
import static com.sprintxxl.ascenthub.global.Logging.printWarn;

public final class RecipeRemovalHandler {

    private RecipeRemovalHandler() {}

    public static void removeRecipe(RegistryEvent.Register<IRecipe> event, ResourceLocation id) {

        IForgeRegistry<IRecipe> registry = event.getRegistry();

        IRecipe recipe = registry.getValue(id);

        if (recipe == null) {
            printWarn(MODID, "[Primitive Recipes] Could not find recipe to remove: {}" + id);
            return;
        }

        registry.register(new DisabledRecipe().setRegistryName(id));

        printInfo(MODID, "Removed recipe: {}" + id);
    }
}
