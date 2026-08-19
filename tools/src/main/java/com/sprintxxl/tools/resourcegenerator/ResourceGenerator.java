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

    private static final String DUMPS_FOLDER = "D:\\Work\\My Modpack\\Projects\\Ascent Resource & Recipe Index\\Ascent Resource & Recipe Index\\tools\\src\\main\\java\\com\\sprintxxl\\tools\\resourcegenerator\\dumps";
    private static final String OUTPUT_FOLDER = "D:\\Work\\My Modpack\\Projects\\Ascent Resource & Recipe Index\\Ascent Resource & Recipe Index\\src\\main\\java\\com\\sprintxxl\\ascentresourcerecipeindex\\resources";

    static void main() throws IOException {

        clean(Path.of(OUTPUT_FOLDER));
        printInfo("Cleaning output folder...");

        generateResourceCatalog();
        printInfo("Generating definitions...");
    }

    private static void generateResourceCatalog() throws IOException {

        StringBuilder definitions = new StringBuilder();

        Path dumpsFolder = Paths.get(DUMPS_FOLDER);

        Map<String, DumpedResource> chosenResources = new TreeMap<>();

        for (Path dumpFile : Files.list(dumpsFolder).toList()) {

            if (!dumpFile.toString().endsWith(".txt")) {
                continue;
            }

            collectResources(dumpFile, chosenResources);
        }

        for (DumpedResource resource : chosenResources.values()) {

            String path = getPath(resource.registryName());

            List<Mapping> mappings = getMetadataMappings(path);

            if (mappings.isEmpty()) {
                definitions.append(buildDefinitionLine(resource)).append("\n");
                continue;
            }

            for (Mapping mapping : mappings) {
                definitions.append(buildMetadataDefinitionLine(resource, mapping)).append("\n");
            }
        }

        String resourceCatalogFile = buildResourceCatalogFile(definitions.toString());

        Files.createDirectories(Paths.get(OUTPUT_FOLDER));

        Files.write(
                Paths.get(OUTPUT_FOLDER, "ResourceCatalog.java"),
                resourceCatalogFile.getBytes()
        );
    }

    private static String buildResourceCatalogFile(String definitions) {
        return "package com.sprintxxl.ascentresourcerecipeindex.resources;\n\n" +
                "import com.sprintxxl.ascentframeworks.resource.AscentResource;\n" +
                "import com.sprintxxl.ascentframeworks.resource.ResourceKind;\n\n" +
                "public final class ResourceCatalog {\n\n" +
                "    private ResourceCatalog() {}\n\n" +
                definitions +
                "\n" +
                "}";
    }

    private static String buildDefinitionLine(DumpedResource resource) {

        String registryName = resource.registryName();
        String kind = resource.kind();

        String projectID = getModid(registryName);
        String resourceID = getPath(registryName);

        List<String> lines = new ArrayList<>();

        lines.add("    public static final AscentResource " + getConstantName(registryName) + " =");
        lines.add("            new AscentResource(");
        lines.add("                    \"" + projectID + "\",");
        lines.add("                    \"" + resourceID + "\",");
        lines.add("                    ResourceKind." + kind);
        lines.add("            );");

        return String.join("\n", lines);
    }

    private static String buildMetadataDefinitionLine(DumpedResource resource, Mapping mapping) {

        String registryName = resource.registryName();
        String kind = resource.kind();

        String projectID = getModid(registryName);
        String resourceID = getPath(registryName);

        List<String> lines = new ArrayList<>();

        lines.add("    public static final AscentResource " + mapping.constantName() + " =");
        lines.add("            new AscentResource(");
        lines.add("                    \"" + projectID + "\",");
        lines.add("                    \"" + resourceID + "\",");
        lines.add("                    ResourceKind." + kind + ",");
        lines.add("                    " + mapping.meta());
        lines.add("            );");

        return String.join("\n", lines);
    }

    private static String getConstantName(String registryName) {

        String[] path = registryName.split(":");

        if (path.length != 2) {
            return null;
        }

        return path[1].toUpperCase();
    }

    private static void collectResources(Path dumpFile, Map<String, DumpedResource> chosenResources) throws IOException {

        List<String> dumpLines = Files.readAllLines(dumpFile);

        for (String dumpLine : dumpLines) {

            if (dumpLine.trim().isEmpty()) {
                continue;
            }

            String[] parts = dumpLine.split("\\|", 2);

            if (parts.length != 2) {
                throw new IllegalArgumentException("Invalid resource dump line: " + dumpLine);
            }

            String kind = parts[0];
            String registryName = parts[1];

            String path = getPath(registryName);
            DumpedResource existing = chosenResources.get(path);
            String modid = getModid(registryName);

            if (modid.equals("minecraft")
                    && !VanillaResourceAllowList.contains(path)) {
                continue;
            }

            DumpedResource candidate = new DumpedResource(registryName, kind);

            if (existing == null || hasHigherPriority(candidate.registryName(), existing.registryName())) {
                chosenResources.put(path, candidate);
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

    private static List<Mapping> getMetadataMappings(String registryPath) {

        return VanillaMetadataMappings.MAPPINGS.stream()
                .filter(mapping -> mapping.registryPath().equals(registryPath))
                .toList();
    }
}