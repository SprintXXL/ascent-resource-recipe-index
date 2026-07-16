package com.sprintxxl.ascentresourcerecipeindex.resources;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class Resource {

    private final ResourceLocation id;

    public Resource(
            ResourceLocation id
    ) {
        this.id = id;
    }

    public ResourceLocation getID() {
        return id;
    }

    public Item getItem() {

        Item item = ForgeRegistries.ITEMS.getValue(id);

        if (item == null) {
            throw new IllegalStateException(
                    "Could not resolve item resource: " + id
            );
        }

        return item;
    }

    public Block getBlock() {

        Block block = ForgeRegistries.BLOCKS.getValue(id);

        if (block == null) {
            throw new IllegalStateException(
                    "Could not resolve block resource: " + id
            );
        }

        return block;
    }

    public ItemStack createStack() {
        return createStack(1);
    }

    public ItemStack createStack(int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Stack amount must be greater than zero"
            );
        }

        return new ItemStack(getItem(), amount);
    }

    public boolean matches(ItemStack stack) {
        return !stack.isEmpty() && stack.getItem() == getItem();
    }
}
