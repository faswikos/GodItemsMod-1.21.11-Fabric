package com.faswikos.goditems.world;

import com.faswikos.goditems.GodItemsMod;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public final class RubyOreGeneration {
    private RubyOreGeneration() {}

    public static final ResourceKey<PlacedFeature> RUBY_ORE_PLACED = ResourceKey.create(
            Registries.PLACED_FEATURE,
            Identifier.fromNamespaceAndPath(GodItemsMod.MOD_ID, "ruby_ore_placed")
    );

    public static void register() {
        // Ruby ore is intentionally rare and only generates in the Nether.
        BiomeModifications.addFeature(
                BiomeSelectors.foundInTheNether(),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                RUBY_ORE_PLACED
        );
    }
}
