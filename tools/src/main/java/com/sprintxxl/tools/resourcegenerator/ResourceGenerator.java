package com.sprintxxl.tools.resourcegenerator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Stream;

import static com.sprintxxl.tools.util.Logger.printInfo;

public class ResourceGenerator {

    private ResourceGenerator() {}

    private static final String DUMPS_FOLDER = "D:\\Work\\My Modpack\\Mods\\Ascent Resource & Recipe Index\\tools\\src\\main\\java\\com\\sprintxxl\\tools\\resourcegenerator\\dumps";
    private static final String OUTPUT_FOLDER = "D:\\Work\\My Modpack\\Mods\\Ascent Resource & Recipe Index\\src\\main\\java\\com\\sprintxxl\\ascentresourcerecipeindex\\resources\\definitions";

    static void main() throws IOException {

        clean(Path.of(OUTPUT_FOLDER));
        printInfo("Cleaning output folder...");

        generateAllDumpFiles();
        printInfo("Generating definitions...");
    }

    private static void generateAllDumpFiles() throws IOException {

        StringBuilder ids = new StringBuilder();
        StringBuilder definitions = new StringBuilder();
        StringBuilder registers = new StringBuilder();

        Path dumpsFolder = Paths.get(DUMPS_FOLDER);

        Map<String, String> chosenResources = new HashMap<>();

        for (Path dumpFile : Files.list(dumpsFolder).toList()) {

            if (!dumpFile.toString().endsWith(".txt")) {
                continue;
            }

            collectResources(dumpFile, chosenResources);
        }

        for (String registryName : chosenResources.values()) {

            ids.append(buildIDLine(registryName)).append("\n");
            definitions.append(buildDefinitionLine(registryName)).append("\n");
            registers.append(buildRegisterLine(registryName)).append("\n");
        }

        String resourceIDsFile = buildResourceIDsFile(ids.toString());
        String modResourcesFile = buildModResourcesFile(definitions.toString(), registers.toString());

        Files.createDirectories(Paths.get(OUTPUT_FOLDER));

        Files.write(
                Paths.get(OUTPUT_FOLDER, "ResourceIDs.java"),
                resourceIDsFile.getBytes()
        );

        Files.write(
                Paths.get(OUTPUT_FOLDER, "ModResources.java"),
                modResourcesFile.getBytes()
        );
    }

    private static String buildResourceIDsFile(String body) {
        return "package com.sprintxxl.ascentresourcerecipeindex.resources.definitions;\n\n" +
                "import net.minecraft.util.ResourceLocation;\n\n" +
                "public final class ResourceIDs {\n\n" +
                "    private ResourceIDs() {}\n\n" +
                body +
                "\n}";
    }

    private static String buildModResourcesFile(String definitions, String registers) {
        return "package com.sprintxxl.ascentresourcerecipeindex.resources.definitions;\n\n" +
                "import com.sprintxxl.ascentresourcerecipeindex.resources.Resource;\n\n" +
                "import static com.sprintxxl.ascentresourcerecipeindex.resources.registry.ResourceRegistry.register;\n\n" +
                "public final class ModResources {\n\n" +
                "    private ModResources() {}\n\n" +
                "    public static void initResourceDefinitions() {\n\n" +
                registers +
                "    }\n\n" +
                definitions +
                "\n" +
                "}";
    }

    private static String buildIDLine(String registryName) {

        String modid = getModid(registryName);
        String path = getPath(registryName);

        return "    public static final ResourceLocation " + getConstantName(registryName) + " = " +
                "new ResourceLocation(\"" + modid + "\", \"" + path + "\");";
    }

    private static String buildDefinitionLine(String registryName) {

        List<String> lines = new ArrayList<>();

        lines.add("    public static final Resource " + getConstantName(registryName) + " =");
        lines.add("            new Resource(");
        lines.add("                    ResourceIDs." + getConstantName(registryName));
        lines.add("            );");

        return String.join("\n", lines);
    }

    private static String buildRegisterLine(String registryName) {

        String line = "        register(" + getConstantName(registryName) + ");";

        return line;
    }

    private static String getConstantName(String registryName) {

        String[] path = registryName.split(":");

        if (path.length != 2) {
            return null;
        }

        return path[1].toUpperCase();
    }

    private static void collectResources(Path dumpFile, Map<String, String> chosenResources) throws IOException {

        List<String> registryNames = Files.readAllLines(dumpFile);

        for (String registryName : registryNames) {

            if (registryName.trim().isEmpty()) {
                continue;
            }

            String path = getPath(registryName);
            String existing = chosenResources.get(path);
            String modid = getModid(registryName);

            if (modid.equals("minecraft")
                    && !VanillaResourceAllowList.contains(path)) {
                continue;
            }

            if (existing == null || hasHigherPriority(registryName, existing)) {
                chosenResources.put(path, registryName);
            }
        }
    }

    private static boolean hasHigherPriority(String candidate, String existing) {
        return getPriority(getModid(candidate)) > getPriority(getModid(existing));
    }

    private static int getPriority(String modid) {

        if (modid.equals("minecraft")) {
            return 0;
        }

        if (modid.equals("primitivematerials")) {
            return 1;
        }

        if (modid.equals("primitiveores")) {
            return 2;
        }

        if (modid.equals("primitivetools")) {
            return 3;
        }

        if (modid.equals("primitiveutilitytools")) {
            return 4;
        }

        if (modid.equals("primitivetoolworks")) {
            return 5;
        }

        return 0;
    }

    private static String getModid(String registryName) {
        return registryName.split(":")[0];
    }

    private static String getPath(String registryName) {
        return registryName.split(":")[1];
    }

    private static void clean(Path directory) {

        if (!Files.exists(directory)) {
            return;
        }

        try (Stream<Path> paths = Files.walk(directory)) {
            paths
                    .filter(path -> !path.equals(directory))
                    .sorted(Comparator.reverseOrder())
                    .forEach(ResourceGenerator::delete);
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete directory: " + directory, e);
        }
    }

    private static void delete(Path path) {
        try {
            Files.delete(path);
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete path: " + path, e);
        }
    }
}