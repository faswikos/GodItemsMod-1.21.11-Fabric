package com.faswikos.goditems.registry;

import com.faswikos.goditems.GodItemsMod;
import com.faswikos.goditems.block.ObsidianCraftingTableBlock;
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

import java.util.function.Function;

public final class ModBlocks {
    private ModBlocks() {}

    public static final Block RUBY_ORE = registerBlock(
            "ruby_ore",
            BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE),
            Block::new
    );

    public static final Block RUBY_BLOCK = registerBlock(
            "ruby_block",
            BlockBehaviour.Properties.ofFullCopy(Blocks.EMERALD_BLOCK),
            Block::new
    );

    public static final Block OBSIDIAN_CRAFTING_TABLE = registerBlock(
            "obsidian_crafting_table",
            BlockBehaviour.Properties.ofFullCopy(Blocks.CRAFTING_TABLE),
            ObsidianCraftingTableBlock::new
    );

    private static Block registerBlock(
            String name,
            BlockBehaviour.Properties properties,
            Function<BlockBehaviour.Properties, Block> factory
    ) {
        ResourceKey<Block> blockKey = ResourceKey.create(
                Registries.BLOCK,
                Identifier.fromNamespaceAndPath(GodItemsMod.MOD_ID, name)
        );

        // 1.21.11 requires the registry key before the Block constructor runs.
        Block block = factory.apply(properties.setId(blockKey));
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
