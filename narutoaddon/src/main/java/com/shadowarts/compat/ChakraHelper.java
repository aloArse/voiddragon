package com.shadowarts.compat;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.text.TextComponentTranslation;
import net.narutomod.Chakra;
import net.narutomod.PlayerTracker;
import net.narutomod.item.ItemJutsu;
import net.narutomod.potion.PotionChakraRegeneration;

/**
 * The single place where Shadow Arts talks to AHZNB's NarutoMod.
 *
 * <p>If a future NarutoMod beta renames an API member, this class is the only
 * one that needs updating — the rest of the addon speaks this small vocabulary.</p>
 */
public final class ChakraHelper {

    private ChakraHelper() {
    }

    public static boolean isNinja(EntityPlayer player) {
        return PlayerTracker.isNinja(player);
    }

    public static double getChakra(EntityLivingBase entity) {
        return Chakra.pathway(entity).getAmount();
    }

    public static double getMaxChakra(EntityLivingBase entity) {
        return Chakra.pathway(entity).getMax();
    }

    public static double getNinjaLevel(EntityPlayer player) {
        return PlayerTracker.getNinjaLevel(player);
    }

    public static boolean hasChakra(EntityLivingBase entity, double amount) {
        return getChakra(entity) >= amount;
    }

    /**
     * Spends chakra server-side. Returns false when the pathway could not pay
     * the full amount; NarutoMod clamps the balance at zero either way.
     */
    public static boolean consume(EntityLivingBase entity, double amount) {
        return Chakra.pathway(entity).consume(amount, false);
    }

    /**
     * Refills chakra. NarutoMod models a negative consumption as a restore, the
     * same path its own regeneration potion uses.
     *
     * @return how much chakra was actually added
     */
    public static double restore(EntityPlayer player, double amount) {
        if (player.world.isRemote) {
            return 0.0D;
        }
        Chakra.Pathway pathway = Chakra.pathway(player);
        double before = pathway.getAmount();
        pathway.consume(-amount, false);
        return pathway.getAmount() - before;
    }

    /** Applies NarutoMod's chakra-regeneration potion, if the mod registered it. */
    public static void applyRegeneration(EntityPlayer player, int durationTicks, int amplifier) {
        Potion potion = PotionChakraRegeneration.potion;
        if (potion != null) {
            player.addPotionEffect(new PotionEffect(potion, durationTicks, amplifier, false, true));
        }
    }

    /** Starts the usual jutsu cooldown on the held scroll, when one is held. */
    public static void applyScrollCooldown(EntityLivingBase entity, long ticks) {
        ItemStack held = entity.getHeldItemMainhand();
        if (held.getItem() instanceof ItemJutsu.Base) {
            ItemJutsu.setCurrentJutsuCooldown(held, ticks);
        }
    }

    /** Sends an action-bar message. */
    public static void notify(EntityPlayer player, String langKey, Object... args) {
        if (!player.world.isRemote) {
            player.sendStatusMessage(new TextComponentTranslation(langKey, args), true);
        }
    }
}
