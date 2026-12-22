package odcpaperwork.gui;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;
import odcpaperwork.tile.TileEntityFolder;

public class PaperworkGuiHandler implements IGuiHandler {
    @Override
    public Object getServerGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        if (id != 0) {
            return null;
        }
        TileEntityFolder folder = getFolder(world, x, y, z);
        return folder == null ? null : new ContainerFolder(player.inventory, folder);
    }

    @Override
    public Object getClientGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        if (id != 0) {
            return null;
        }
        TileEntityFolder folder = getFolder(world, x, y, z);
        return folder == null ? null : new GuiFolder(player.inventory, folder);
    }

    private TileEntityFolder getFolder(World world, int x, int y, int z) {
        net.minecraft.tileentity.TileEntity tile = world.getTileEntity(new BlockPos(x, y, z));
        if (!(tile instanceof TileEntityFolder)) {
            return null;
        }
        return (TileEntityFolder) tile;
    }
}
