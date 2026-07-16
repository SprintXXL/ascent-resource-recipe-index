package com.sprintxxl.tools.resourcegenerator;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class VanillaResourceAllowList {

    private VanillaResourceAllowList() {}

    private static final Set<String> ALLOWED_PATHS =
            Collections.unmodifiableSet(new HashSet<>(Arrays.asList(
                    "goober"
            )));

    public static boolean contains(String path) {
        return ALLOWED_PATHS.contains(path);
    }

    public static Set<String> getAll() {
        return ALLOWED_PATHS;
    }
}
