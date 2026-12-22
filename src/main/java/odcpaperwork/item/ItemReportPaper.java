package odcpaperwork.item;

import net.minecraft.item.Item;
import odcpaperwork.PaperworkMod;

public class ItemReportPaper extends Item {
    public ItemReportPaper(String name) {
        setRegistryName(PaperworkMod.MOD_ID, name);
        setTranslationKey(PaperworkMod.MOD_ID + "." + name);
        setMaxStackSize(16);
        setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    }
}
