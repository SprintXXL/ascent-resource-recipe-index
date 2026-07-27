package com.sprintxxl.ascentresourcerecipeindex.resources.registry;

import com.sprintxxl.ascenthub.global.ResourceReference;

public record ResourceKey(
        ResourceReference id,
        int meta
) {}
