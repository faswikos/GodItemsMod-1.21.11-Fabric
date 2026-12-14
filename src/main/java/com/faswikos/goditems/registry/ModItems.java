package com.faswikos.goditems.registry;

import com.faswikos.goditems.GodItemsMod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ToolMaterial;

public final class ModItems {
    private ModItems() {}

    public static final ToolMaterial GOD_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 100000, 24.0F, 4.0F, 30,
            ItemTags.REPAIRS_NETHERITE_ARMOR
    );

    public static final Item RUBY = register("ruby", new Item.Properties());
    public static final Item DIAMOND_STICK = register("diamond_stick", new Item.Properties());
    public static final Item GOD_PICKAXE = register(
            "god_pickaxe",
            settings -> new PickaxeItem(GOD_TOOL_MATERIAL, 4.0F, -2.8F, settings),
            new Item.Properties().durability(100000)
    );

    public static final ResourceKey<CreativeModeTab> GOD_ITEMS_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(),
            Identifier.fromNamespaceAndPath(GodItemsMod.MOD_ID, "god_items")
    );
    public static final CreativeModeTab GOD_ITEMS_TAB = FabricItemGroup.builder()
            .icon(() -> new net.minecraft.world.item.ItemStack(GOD_PICKAXE))
            .title(Component.translatable("itemGroup.goditemsmod"))
            .displayItems((parameters, output) -> {
                output.accept(RUBY);
                output.accept(DIAMOND_STICK);
                output.accept(GOD_PICKAXE);
                output.accept(ModBlocks.RUBY_BLOCK);
                output.accept(ModBlocks.OBSIDIAN_CRAFTING_TABLE);
            }).build();

    private static Item register(String name, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(
                Registries.ITEM, Identifier.fromNamespaceAndPath(GodItemsMod.MOD_ID, name)
        );
        return Registry.register(BuiltInRegistries.ITEM, key, new Item(properties.setId(key)));
    }

    private static Item register(String name,
            java.util.function.Function<Item.Properties, Item> factory,
            Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(
                Registries.ITEM, Identifier.fromNamespaceAndPath(GodItemsMod.MOD_ID, name)
        );
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties.setId(key)));
    }

    public static void initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, GOD_ITEMS_TAB_KEY, GOD_ITEMS_TAB);
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
            entries.accept(RUBY);
            entries.accept(DIAMOND_STICK);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .register(entries -> entries.accept(GOD_PICKAXE));
    }
}
