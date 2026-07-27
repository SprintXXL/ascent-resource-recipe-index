package com.sprintxxl.ascentresourcerecipeindex.resources;

import com.sprintxxl.ascenthub.global.ResourceReference;
import com.sprintxxl.ascentresourcerecipeindex.resources.registry.ResourceKey;
import com.sprintxxl.ascentresourcerecipeindex.resources.shared.ResourceKind;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class AscentResource {

    public static final int ANY_META = -1;

    private final ResourceReference id;
    private final ResourceKind kind;
    private final int meta;

    public AscentResource(
            ResourceReference id,
            ResourceKind kind
    ) {
        this(id, kind, ANY_META);
    }

    public AscentResource(
            ResourceReference id,
            ResourceKind kind,
            int meta
    ) {
        this.id = id;
        this.kind = kind;
        this.meta = meta;
    }

    public ResourceKey getKey() {
        return new ResourceKey(id, meta);
    }

    public ResourceReference getID() {
        return id;
    }

    public ResourceKind getKind() {
        return kind;
    }

    public int getMeta() {
        return meta;
    }

    public boolean hasMeta() {
        return meta >= 0;
    }

    public Item getItem() {

        if (kind != ResourceKind.ITEM) {
            throw new IllegalStateException(
                    id + " is not an ITEM (" + kind + ")"
            );
        }

        Item item = ForgeRegistries.ITEMS.getValue(new ResourceLocation(id.modid(), id.path()));

        if (item == null) {
            throw new IllegalStateException(
                    "Could not resolve item resource: " + id
            );
        }

        return item;
    }

    public Block getBlock() {

        if (kind != ResourceKind.BLOCK) {
            throw new IllegalStateException(
                    id + " is not a BLOCK (" + kind + ")"
            );
        }

        Block block = ForgeRegistries.BLOCKS.getValue(new ResourceLocation(id.modid(), id.path()));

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

        int stackMeta = hasMeta() ? meta : 0;

        switch (kind) {
            case ITEM:
                return new ItemStack(getItem(), amount, stackMeta);
            case BLOCK:
                return new ItemStack(getBlock(), amount, stackMeta);
            default:
                throw new IllegalStateException(
                        "Cannot create ItemStack from: " + kind
                );
        }
    }

    public boolean matches(ItemStack stack) {

        if (stack.isEmpty()) {
            return false;
        }

        ItemStack expected = createStack();

        if (stack.getItem() != expected.getItem()) {
            return false;
        }

        return !hasMeta() || stack.getMetadata() == meta;
    }
}
