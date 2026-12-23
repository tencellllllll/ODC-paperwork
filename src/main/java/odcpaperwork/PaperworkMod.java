package odcpaperwork;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.registry.GameRegistry;
import odcpaperwork.block.ModBlocks;
import odcpaperwork.gui.PaperworkGuiHandler;
import odcpaperwork.item.ModItems;

@Mod(
        modid = PaperworkMod.MOD_ID,
        name = PaperworkMod.NAME,
        version = PaperworkMod.VERSION,
        acceptedMinecraftVersions = "[1.12.2]"
)
public class PaperworkMod {
    public static final String MOD_ID = "odcpaperwork";
    public static final String NAME = "ODC Paperwork";
    public static final String VERSION = "0.1.0";

    public static final CreativeTabs CREATIVE_TAB = new CreativeTabs(MOD_ID) {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.GRAPH_REPORT);
        }
    };

    @Mod.Instance(MOD_ID)
    public static PaperworkMod INSTANCE;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        GameRegistry.registerTileEntity(
                odcpaperwork.tile.TileEntityFolder.class,
                new ResourceLocation(MOD_ID, "folder")
        );
        NetworkRegistry.INSTANCE.registerGuiHandler(this, new PaperworkGuiHandler());
    }
}
