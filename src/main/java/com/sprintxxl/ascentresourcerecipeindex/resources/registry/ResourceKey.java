package com.sprintxxl.ascentresourcerecipeindex.resources.registry;

import net.minecraft.util.ResourceLocation;

public record ResourceKey(
        ResourceLocation id,
        int meta
) {}
