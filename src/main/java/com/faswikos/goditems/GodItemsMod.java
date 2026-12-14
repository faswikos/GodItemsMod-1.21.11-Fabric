package com.faswikos.goditems;

import com.faswikos.goditems.registry.ModBlocks;
import com.faswikos.goditems.registry.ModItems;
import com.faswikos.goditems.registry.ModMenuTypes;
import com.faswikos.goditems.world.RubyOreGeneration;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class GodItemsMod implements ModInitializer {
    public static final String MOD_ID = "goditemsmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.initialize();
        ModBlocks.initialize();
        ModMenuTypes.initialize();
        RubyOreGeneration.register();
        LOGGER.info("God Items initialized.");
    }
}
