package odcpaperwork.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import odcpaperwork.PaperworkMod;

public final class ModItems {
    public static final CreativeTabs CREATIVE_TAB = PaperworkMod.CREATIVE_TAB;
    public static final Item GRAPH_REPORT = new ItemReportPaper("graph_report");
    public static final Item LOG_REPORT = new ItemReportPaper("log_report");

    private ModItems() {
    }

    @Mod.EventBusSubscriber(modid = PaperworkMod.MOD_ID)
    public static final class Registration {
        private Registration() {
        }

        @SubscribeEvent
        public static void registerItems(RegistryEvent.Register<Item> event) {
            event.getRegistry().registerAll(GRAPH_REPORT, LOG_REPORT);
        }
    }
}
