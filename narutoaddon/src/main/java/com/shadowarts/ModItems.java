package com.shadowarts;

import com.shadowarts.item.ItemChakraPill;
import com.shadowarts.item.ItemChakraRamen;
import com.shadowarts.item.ItemKageScroll;
import com.shadowarts.item.ItemSoldierPill;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;

/**
 * Registers every Shadow Arts item.
 *
 * <p>Items are created inside the registry event so timing is always correct,
 * and kept in a list for the client-side model pass and for debugging.</p>
 */
@Mod.EventBusSubscriber(modid = ShadowArts.MODID)
public final class ModItems {

    private static final List<Item> ALL = new ArrayList<>();

    public static Item CHAKRA_PILL;
    public static Item LARGE_CHAKRA_PILL;
    public static Item SOLDIER_PILL;
    public static Item ICHIRAKU_RAMEN;
    public static Item KAGE_SCROLL;

    private ModItems() {
    }

    /** Called from preInit; registration itself happens on the registry event. */
    public static void init() {
        // Nothing to do: instances are created when Forge fires the registry event.
    }

    @SubscribeEvent
    public static void onRegisterItems(RegistryEvent.Register<Item> event) {
        IForgeRegistry<Item> registry = event.getRegistry();

        CHAKRA_PILL = register(registry, new ItemChakraPill(300, false), "chakra_pill");
        LARGE_CHAKRA_PILL = register(registry, new ItemChakraPill(450, true), "large_chakra_pill");
        SOLDIER_PILL = register(registry, new ItemSoldierPill(), "soldier_pill");
        ICHIRAKU_RAMEN = register(registry, new ItemChakraRamen(), "ichiraku_ramen");
        KAGE_SCROLL = register(registry, new ItemKageScroll(), "kage_scroll");
    }

    private static Item register(IForgeRegistry<Item> registry, Item item, String name) {
        item.setRegistryName(ShadowArts.MODID, name);
        item.setUnlocalizedName(ShadowArts.MODID + "." + name);
        registry.register(item);
        ALL.add(item);
        return item;
    }

    public static List<Item> all() {
        return Collections.unmodifiableList(ALL);
    }
}
