package com.faswikos.goditems.block;

import com.faswikos.goditems.menu.ObsidianCraftingMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;

public final class ObsidianCraftingTableBlock extends Block {
    public ObsidianCraftingTableBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hit
    ) {
        if (!level.isClientSide()) {
            player.openMenu(new SimpleMenuProvider(
                    (containerId, inventory, user) -> new ObsidianCraftingMenu(
                            containerId,
                            inventory,
                            ContainerLevelAccess.create(level, pos)
                    ),
                    Component.translatable("block.goditemsmod.obsidian_crafting_table")
            ));
        }
        return InteractionResult.SUCCESS;
    }
}
