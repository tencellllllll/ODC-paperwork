package odcpaperwork.gui;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.Gui;
import net.minecraft.entity.player.InventoryPlayer;
import odcpaperwork.tile.TileEntityFolder;

public class GuiFolder extends GuiContainer {
    public GuiFolder(InventoryPlayer playerInventory, TileEntityFolder folder) {
        super(new ContainerFolder(playerInventory, folder));
        xSize = 176;
        ySize = 166;
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        fontRenderer.drawString("File Folder", 8, 6, 4210752);
        fontRenderer.drawString("Inventory", 8, ySize - 94, 4210752);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        drawDefaultBackground();
        Gui.drawRect(guiLeft, guiTop, guiLeft + xSize, guiTop + ySize, 0xFFC6A66B);
        Gui.drawRect(guiLeft + 1, guiTop + 1, guiLeft + xSize - 1, guiTop + ySize - 1, 0xFFE8D8B5);
        for (int row = 0; row < 2; row++) {
            for (int column = 0; column < 9; column++) {
                drawSlotBackground(8 + column * 18, 18 + row * 18);
            }
        }
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                drawSlotBackground(8 + column * 18, 76 + row * 18);
            }
        }
        for (int column = 0; column < 9; column++) {
            drawSlotBackground(8 + column * 18, 134);
        }
    }

    private void drawSlotBackground(int x, int y) {
        Gui.drawRect(guiLeft + x, guiTop + y, guiLeft + x + 16, guiTop + y + 16, 0xFF6D5A3E);
        Gui.drawRect(guiLeft + x + 1, guiTop + y + 1, guiLeft + x + 15, guiTop + y + 15, 0xFFB7A27E);
    }
}
