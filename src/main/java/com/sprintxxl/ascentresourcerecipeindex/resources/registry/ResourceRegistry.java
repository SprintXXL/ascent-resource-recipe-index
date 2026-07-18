package com.sprintxxl.ascentresourcerecipeindex.resources.registry;

import com.sprintxxl.ascentresourcerecipeindex.resources.AscentResource;

import java.util.*;

import static com.sprintxxl.ascentresourcerecipeindex.resources.definitions.ResourceCatalog.initResourceCatalog;

public final class ResourceRegistry {

    private ResourceRegistry() {}

    private static final Map<ResourceKey, AscentResource> RESOURCES = new LinkedHashMap<>();

    public static void register(AscentResource resource) {

        Objects.requireNonNull(resource, "resource cannot be null");

        ResourceKey key = resource.getKey();

        if (RESOURCES.containsKey(key)) {
            throw new IllegalArgumentException("AscentResource is already registered: " + resource.getID());
        }

        RESOURCES.put(key, resource);
    }

    public static List<AscentResource> getAllResources() {
        return new ArrayList<>(RESOURCES.values());
    }

    public static AscentResource getResource(ResourceKey key) {
        return RESOURCES.get(key);
    }

    public static void initResourceRegistry() {

        initResourceCatalog();
    }
}
