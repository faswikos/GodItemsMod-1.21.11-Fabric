package com.faswikos.goditems.registry;

import com.faswikos.goditems.GodItemsMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ModBlocks {
    private ModBlocks() {}

    public static final Block RUBY_BLOCK = registerBlock(
            "ruby_block", new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.EMERALD_BLOCK))
    );
    /*
     * Placeholder only: the custom server-side crafting menu is not implemented
     * yet, so God-item recipes are deliberately not registered in vanilla crafting.
     */
    public static final Block OBSIDIAN_CRAFTING_TABLE = registerBlock(
            "obsidian_crafting_table",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.CRAFTING_TABLE))
    );

    private static Block registerBlock(String name, Block block) {
        ResourceKey<Block> blockKey = ResourceKey.create(
                Registries.BLOCK, Identifier.fromNamespaceAndPath(GodItemsMod.MOD_ID, name)
        );
        block = Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
        ResourceKey<Item> itemKey = ResourceKey.create(
                Registries.ITEM, Identifier.fromNamespaceAndPath(GodItemsMod.MOD_ID, name)
        );
        Registry.register(BuiltInRegistries.ITEM, itemKey,
                new BlockItem(block, new Item.Properties().setId(itemKey)));
        return block;
    }

    public static void initialize() {}
}
