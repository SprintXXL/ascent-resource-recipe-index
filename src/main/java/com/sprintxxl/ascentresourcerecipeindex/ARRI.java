package com.sprintxxl.ascentresourcerecipeindex;

import com.sprintxxl.ascentresourcerecipeindex.util.DumpResources;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;

import static com.SprintXXL.ascentresourcerecipeindex.Reference.*;
import static com.sprintxxl.ascentresourcerecipeindex.resources.registry.ResourceRegistry.initResourceRegistry;

@Mod(modid = MODID, name = NAME, version = VERSION)
public class ARRI {

    @Mod.EventHandler
    public void serverStarting(FMLServerStartingEvent event) {

        event.registerServerCommand(
                new DumpResources()
        );
    }

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {

        initResourceRegistry();
    }
}
