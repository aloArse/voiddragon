package com.shadowarts;

import com.shadowarts.proxy.CommonProxy;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;

/**
 * Shadow Arts — a companion addon for AHZNB's NarutoMod (Minecraft 1.12.2).
 *
 * <p>Content: one custom jutsu scroll ("Shadow Field") that runs on NarutoMod's
 * chakra, jutsu-XP and cooldown systems, plus chakra consumables (pills and
 * ramen). Everything else in the mod is deliberately small and self-contained.</p>
 */
@Mod(
        modid = ShadowArts.MODID,
        name = ShadowArts.NAME,
        version = ShadowArts.VERSION,
        dependencies = "required-after:narutomod",
        acceptedMinecraftVersions = "[1.12.2]"
)
public class ShadowArts {

    public static final String MODID = "shadowarts";
    public static final String NAME = "Shadow Arts";
    public static final String VERSION = "1.0.0";

    @Mod.Instance(MODID)
    public static ShadowArts instance;

    @SidedProxy(
            clientSide = "com.shadowarts.proxy.ClientProxy",
            serverSide = "com.shadowarts.proxy.CommonProxy"
    )
    public static CommonProxy proxy;

    private static Logger logger;

    /** Shadow Arts' own creative tab; the scroll is the icon once items exist. */
    public static final CreativeTabs TAB = new CreativeTabs(MODID) {
        @Override
        public ItemStack getTabIconItem() {
            Item icon = ModItems.KAGE_SCROLL;
            return icon == null ? ItemStack.EMPTY : new ItemStack(icon);
        }
    };

    public static Logger logger() {
        return logger;
    }

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        logger = event.getModLog();
        logger.info("Shadow Arts {} loading as a NarutoMod addon", VERSION);
        ModItems.init();
        proxy.preInit(event);
    }

    @EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
    }

    @EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        proxy.postInit(event);
        logger.info("Shadow Arts ready: {} items registered", ModItems.all().size());
    }
}
