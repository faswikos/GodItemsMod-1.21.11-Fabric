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
            "ruby_block",
            BlockBehaviour.Properties.ofFullCopy(Blocks.EMERALD_BLOCK)
    );

    /*
     * Temporary placeholder: the custom server-side crafting menu is not
     * implemented yet. This block does not yet provide a separate recipe UI.
     */
    public static final Block OBSIDIAN_CRAFTING_TABLE = registerBlock(
            "obsidian_crafting_table",
            BlockBehaviour.Properties.ofFullCopy(Blocks.CRAFTING_TABLE)
    );

    private static Block registerBlock(String name, BlockBehaviour.Properties properties) {
        ResourceKey<Block> blockKey = ResourceKey.create(
                Registries.BLOCK,
                Identifier.fromNamespaceAndPath(GodItemsMod.MOD_ID, name)
        );

        // In 1.21.11 the registry key must be assigned BEFORE constructing the Block.
        Block block = new Block(properties.setId(blockKey));
        Registry.register(BuiltInRegistries.BLOCK, blockKey, block);

        ResourceKey<Item> itemKey = ResourceKey.create(
                Registries.ITEM,
                Identifier.fromNamespaceAndPath(GodItemsMod.MOD_ID, name)
        );
        BlockItem blockItem = new BlockItem(block, new Item.Properties().setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);

        return block;
    }

    public static void initialize() {}
}
