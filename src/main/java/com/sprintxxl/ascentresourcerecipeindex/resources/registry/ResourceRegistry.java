package com.sprintxxl.ascentresourcerecipeindex.resources.registry;

import com.sprintxxl.ascentresourcerecipeindex.resources.Resource;
import net.minecraft.util.ResourceLocation;

import java.util.*;

import static com.sprintxxl.ascentresourcerecipeindex.resources.definitions.ModResources.initResourceDefinitions;

public final class ResourceRegistry {

    private ResourceRegistry() {}

    private static final Map<ResourceLocation, Resource> RESOURCES = new LinkedHashMap<>();

    public static void register(Resource resource) {

        Objects.requireNonNull(resource, "resource cannot be null");

        if (RESOURCES.containsKey(resource.getID())) {
            throw new IllegalArgumentException("Resource is already registered: " + resource.getID());
        }

        RESOURCES.put(resource.getID(), resource);
    }

    public static List<Resource> getAllResources() {
        return new ArrayList<>(RESOURCES.values());
    }

    public static Resource getResource(ResourceLocation id) {
        return RESOURCES.get(id);
    }

    public static void initResourceRegistry() {

        initResourceDefinitions();
    }
}
