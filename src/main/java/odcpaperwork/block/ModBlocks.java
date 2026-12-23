package odcpaperwork.block;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import odcpaperwork.PaperworkMod;

public final class ModBlocks {
    public static final BlockFileFolder FILE_FOLDER = new BlockFileFolder();

    private ModBlocks() {
    }

    @Mod.EventBusSubscriber(modid = PaperworkMod.MOD_ID)
    public static final class Registration {
        private Registration() {
        }

        @SubscribeEvent
        public static void registerBlocks(RegistryEvent.Register<Block> event) {
            event.getRegistry().register(FILE_FOLDER);
        }

        @SubscribeEvent
        public static void registerItems(RegistryEvent.Register<Item> event) {
            ItemBlock folderItem = new ItemBlock(FILE_FOLDER);
            folderItem.setRegistryName(FILE_FOLDER.getRegistryName());
            folderItem.setTranslationKey(PaperworkMod.MOD_ID + ".file_folder");
            folderItem.setCreativeTab(PaperworkMod.CREATIVE_TAB);
            event.getRegistry().register(folderItem);
        }
    }
}
