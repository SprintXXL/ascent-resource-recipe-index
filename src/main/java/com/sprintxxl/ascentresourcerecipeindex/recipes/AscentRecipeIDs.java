package com.sprintxxl.ascentresourcerecipeindex.recipes;

import net.minecraft.util.ResourceLocation;

import static com.sprintxxl.ascenthub.global.ModIDs.*;

public final class AscentRecipeIDs {

    private AscentRecipeIDs() {}

    public static final class Industry {

        private Industry() {}

        // CRAFTING \\

        // CUSTOM \\

        // FACTORY \\
        public static final ResourceLocation PROCESS_LOG_TO_CHARCOAL = newID(INDUSTRY, "process_log_to_charcoal");
    }

    public static final class Matter {

        private Matter() {}

        // CRAFTING \\
        public static final ResourceLocation ASSEMBLE_IRON_GEAR = newID(MATTER, "assemble_iron_gear");
        public static final ResourceLocation ASSEMBLE_BRONZE_GEAR = newID(MATTER, "assemble_bronze_gear");
        public static final ResourceLocation HAMMER_IRON_PLATE = newID(MATTER, "hammer_iron_plate");
        public static final ResourceLocation HAMMER_BRONZE_PLATE = newID(MATTER, "hammer_bronze_plate");
        public static final ResourceLocation FILE_IRON_ROD = newID(MATTER, "file_iron_rod");
        public static final ResourceLocation FILE_BRONZE_ROD = newID(MATTER, "file_bronze_rod");
        public static final ResourceLocation SAW_IRON_BOLT = newID(MATTER, "saw_iron_bolt");
        public static final ResourceLocation SAW_BRONZE_BOLT = newID(MATTER, "saw_bronze_bolt");
        public static final ResourceLocation FILE_IRON_SCREW = newID(MATTER, "file_iron_screw");
        public static final ResourceLocation FILE_BRONZE_SCREW = newID(MATTER, "file_bronze_screw");
        public static final ResourceLocation MORTAR_IRON_DUST = newID(MATTER, "mortar_iron_dust");
        public static final ResourceLocation MORTAR_BRONZE_DUST = newID(MATTER, "mortar_bronze_dust");
        public static final ResourceLocation MIX_BRONZE_DUST = newID(MATTER, "mix_bronze_dust");

        // CUSTOM \\
    }

    public static final class Tweaks {

        private Tweaks() {}

        // CRAFTING \\
        public static final ResourceLocation ASSEMBLE_CRAFTING_TABLE = newID(TWEAKS, "assemble_crafting_table");
        public static final ResourceLocation ASSEMBLE_CHEST = newID(TWEAKS, "assemble_chest");
        public static final ResourceLocation ASSEMBLE_FURNACE = newID(TWEAKS, "assemble_furnace");
        public static final ResourceLocation ASSEMBLE_HOPPER = newID(TWEAKS, "assemble_hopper");
        public static final ResourceLocation ASSEMBLE_BUCKET = newID(TWEAKS, "assemble_bucket");
        public static final ResourceLocation PROCESS_FLINT = newID(TWEAKS, "process_flint");
        public static final ResourceLocation PROCESS_STICK = newID(TWEAKS, "process_stick");

        // CUSTOM \\
        public static final ResourceLocation PROCESS_LOG_TO_PLANKS = newID(TWEAKS, "process_log_to_planks");
    }

    public static final class Toolworks {

        private Toolworks() {}

        // CRAFTING \\
        public static final ResourceLocation ASSEMBLE_BLANK_PATTERN = newID(TOOLWORKS, "assemble_blank_pattern");
        public static final ResourceLocation ASSEMBLE_TOOL_STATION = newID(TOOLWORKS, "assemble_tool_station");
        public static final ResourceLocation ASSEMBLE_PART_BUILDER = newID(TOOLWORKS, "assemble_part_builder");
        public static final ResourceLocation ASSEMBLE_STENCIL_TABLE = newID(TOOLWORKS, "assemble_stencil_table");

        // CUSTOM \\
        public static final ResourceLocation ASSEMBLE_MODULAR_TOOL = newID(TOOLWORKS, "assemble_modular_tool");
        public static final ResourceLocation ASSEMBLE_MODULAR_PART = newID(TOOLWORKS, "assemble_modular_part");
        public static final ResourceLocation REPAIR_MODULAR_TOOL = newID(TOOLWORKS, "repair_modular_tool");
        public static final ResourceLocation APPLY_MODULAR_TOOL_MODIFIER = newID(TOOLWORKS, "apply_modular_tool_modifier");
        public static final ResourceLocation REPLACE_MODULAR_TOOL_PART = newID(TOOLWORKS, "replace_modular_tool_part");
        public static final ResourceLocation CARVE_PATTERN = newID(TOOLWORKS, "carve_pattern");
    }

    public static final class UtilityTools {

        private UtilityTools() {}

        // CRAFTING \\
        public static final ResourceLocation ASSEMBLE_CROWBAR = newID(UTILITYTOOLS, "assemble_crowbar");
        public static final ResourceLocation ASSEMBLE_FILE = newID(UTILITYTOOLS, "assemble_file");
        public static final ResourceLocation ASSEMBLE_HAMMER = newID(UTILITYTOOLS, "assemble_hammer");
        public static final ResourceLocation ASSEMBLE_KNIFE = newID(UTILITYTOOLS, "assemble_knife");
        public static final ResourceLocation ASSEMBLE_MORTAR = newID(UTILITYTOOLS, "assemble_mortar");
        public static final ResourceLocation ASSEMBLE_SAW = newID(UTILITYTOOLS, "assemble_saw");
        public static final ResourceLocation ASSEMBLE_SCREWDRIVER = newID(UTILITYTOOLS, "assemble_screwdriver");
        public static final ResourceLocation ASSEMBLE_WRENCH = newID(UTILITYTOOLS, "assemble_wrench");

        // CUSTOM \\
    }

    // ------- \\
    // HELPERS \\
    // ------- \\
    private static ResourceLocation newID(String modid, String name) {
        return new ResourceLocation(modid, name);
    }
}