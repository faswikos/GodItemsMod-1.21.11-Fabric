package com.faswikos.goditems.menu;

import com.faswikos.goditems.registry.ModBlocks;
import com.faswikos.goditems.registry.ModItems;
import com.faswikos.goditems.registry.ModMenuTypes;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerListener;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class ObsidianCraftingMenu extends AbstractContainerMenu implements ContainerListener {
    private static final int GRID_SIZE = 9;
    private static final int RESULT_SLOT = 9;
    private static final int PLAYER_START = 10;
    private static final int PLAYER_END = PLAYER_START + Inventory.INVENTORY_SIZE;

    private final SimpleContainer input;
    private final SimpleContainer result;
    private final ContainerLevelAccess access;

    // Client constructor: the server synchronizes the real slots after opening.
    public ObsidianCraftingMenu(int containerId, Inventory inventory) {
        this(containerId, inventory, new SimpleContainer(GRID_SIZE), ContainerLevelAccess.NULL);
    }

    // Server constructor.
    public ObsidianCraftingMenu(
            int containerId,
            Inventory inventory,
            ContainerLevelAccess access
    ) {
        this(containerId, inventory, new SimpleContainer(GRID_SIZE), access);
    }

    private ObsidianCraftingMenu(
            int containerId,
            Inventory inventory,
            SimpleContainer input,
            ContainerLevelAccess access
    ) {
        super(ModMenuTypes.OBSIDIAN_CRAFTING, containerId);
        this.input = input;
        this.result = new SimpleContainer(1);
        this.access = access;

        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                int slotIndex = column + row * 3;
                addSlot(new Slot(this.input, slotIndex, 30 + column * 18, 17 + row * 18));
            }
        }

        addSlot(new Slot(this.result, 0, 124, 35) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }

            @Override
            public void onTake(Player player, ItemStack stack) {
                consumeIngredients(stack);
                super.onTake(player, stack);
            }
        });

        addStandardInventorySlots(inventory, 8, 84);
        this.input.addListener(this);
        updateResult();
    }

    @Override
    public void containerChanged(Container container) {
        updateResult();
    }

    private void updateResult() {
        ItemStack output = ItemStack.EMPTY;
        if (matchesGodPickaxe()) {
            output = new ItemStack(ModItems.GOD_PICKAXE);
        } else if (matchesDiamondStick()) {
            output = new ItemStack(ModItems.DIAMOND_STICK);
        }
        result.setItem(0, output);
        broadcastChanges();
    }

    // Recipe: R R R / . DiamondStick . / . DiamondStick .
    private boolean matchesGodPickaxe() {
        return isItem(0, ModItems.RUBY)
                && isItem(1, ModItems.RUBY)
                && isItem(2, ModItems.RUBY)
                && isEmpty(3)
                && isItem(4, ModItems.DIAMOND_STICK)
                && isEmpty(5)
                && isEmpty(6)
                && isItem(7, ModItems.DIAMOND_STICK)
                && isEmpty(8);
    }

    // Recipe: 8 diamonds surrounding 1 stick.
    private boolean matchesDiamondStick() {
        for (int i = 0; i < GRID_SIZE; i++) {
            if (i == 4) {
                if (!isItem(i, Items.STICK)) return false;
            } else if (!isItem(i, Items.DIAMOND)) {
                return false;
            }
        }
        return true;
    }

    private boolean isItem(int slot, Item item) {
        return input.getItem(slot).is(item);
    }

    private boolean isEmpty(int slot) {
        return input.getItem(slot).isEmpty();
    }

    private void consumeIngredients(ItemStack crafted) {
        if (crafted.is(ModItems.GOD_PICKAXE)) {
            input.removeItem(0, 1);
            input.removeItem(1, 1);
            input.removeItem(2, 1);
            input.removeItem(4, 1);
            input.removeItem(7, 1);
        } else if (crafted.is(ModItems.DIAMOND_STICK)) {
            for (int i = 0; i < GRID_SIZE; i++) {
                input.removeItem(i, 1);
            }
        }
        updateResult();
    }

    @Override
    public ItemStack quickMoveStack(Player player, int slotIndex) {
        if (slotIndex < 0 || slotIndex >= slots.size()) {
            return ItemStack.EMPTY;
        }

        Slot slot = slots.get(slotIndex);
        if (!slot.hasItem()) {
            return ItemStack.EMPTY;
        }

        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();

        if (slotIndex == RESULT_SLOT) {
            if (!moveItemStackTo(stack, PLAYER_START, PLAYER_END, true)) {
                return ItemStack.EMPTY;
            }
            if (stack.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
            slot.onTake(player, original);
            return original;
        }

        if (slotIndex < GRID_SIZE) {
            if (!moveItemStackTo(stack, PLAYER_START, PLAYER_END, true)) {
                return ItemStack.EMPTY;
            }
        } else if (!moveItemStackTo(stack, 0, GRID_SIZE, false)) {
            return ItemStack.EMPTY;
        }

        if (stack.isEmpty()) {
            slot.setByPlayer(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }

        return original;
    }

    @Override
    public boolean stillValid(Player player) {
        return AbstractContainerMenu.stillValid(
                access,
                player,
                ModBlocks.OBSIDIAN_CRAFTING_TABLE
        );
    }

    @Override
    public void removed(Player player) {
        super.removed(player);

        if (player instanceof ServerPlayer) {
            for (int i = 0; i < GRID_SIZE; i++) {
                ItemStack stack = input.removeItemNoUpdate(i);
                if (!stack.isEmpty() && !player.getInventory().add(stack)) {
                    player.drop(stack, false);
                }
            }
        }
    }
}
