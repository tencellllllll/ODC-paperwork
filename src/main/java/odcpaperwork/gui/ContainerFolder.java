package odcpaperwork.gui;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import odcpaperwork.tile.TileEntityFolder;

public class ContainerFolder extends Container {
    private final TileEntityFolder folder;

    public ContainerFolder(InventoryPlayer playerInventory, TileEntityFolder folder) {
        this.folder = folder;
        for (int row = 0; row < 2; row++) {
            for (int column = 0; column < 9; column++) {
                addSlotToContainer(new Slot(folder, column + row * 9, 8 + column * 18, 18 + row * 18) {
                    @Override
                    public boolean isItemValid(net.minecraft.item.ItemStack stack) {
                        return folder.isItemValidForSlot(getSlotIndex(), stack);
                    }
                });
            }
        }

        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                addSlotToContainer(new Slot(
                        playerInventory,
                        column + row * 9 + 9,
                        8 + column * 18,
                        76 + row * 18
                ));
            }
        }

        for (int column = 0; column < 9; column++) {
            addSlotToContainer(new Slot(playerInventory, column, 8 + column * 18, 134));
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return folder.isUsableByPlayer(player);
    }

    @Override
    public net.minecraft.item.ItemStack transferStackInSlot(EntityPlayer player, int index) {
        net.minecraft.item.ItemStack original = net.minecraft.item.ItemStack.EMPTY;
        Slot slot = inventorySlots.get(index);
        if (slot != null && slot.getHasStack()) {
            net.minecraft.item.ItemStack stack = slot.getStack();
            original = stack.copy();
            if (index < folder.getSizeInventory()) {
                if (!mergeItemStack(stack, folder.getSizeInventory(), inventorySlots.size(), true)) {
                    return net.minecraft.item.ItemStack.EMPTY;
                }
            } else if (!mergeItemStack(stack, 0, folder.getSizeInventory(), false)) {
                return net.minecraft.item.ItemStack.EMPTY;
            }
            if (stack.isEmpty()) {
                slot.putStack(net.minecraft.item.ItemStack.EMPTY);
            } else {
                slot.onSlotChanged();
            }
        }
        return original;
    }
}
