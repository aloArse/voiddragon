package com.shadowarts.item;

import com.shadowarts.ShadowArts;
import com.shadowarts.compat.ChakraHelper;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/**
 * Soldier Pill — the classic field stimulant.
 *
 * <p>Restores less chakra than a Chakra Pill but grants short haste and
 * resistance, followed by a nausea comedown.</p>
 */
public class ItemSoldierPill extends ItemFood {

    private static final int CHAKRA_RESTORE = 120;

    public ItemSoldierPill() {
        super(1, 0.5F, false);
        this.setAlwaysEdible();
        this.setMaxStackSize(16);
        this.setCreativeTab(ShadowArts.TAB);
    }

    @Override
    protected void onFoodEaten(ItemStack stack, World world, EntityPlayer player) {
        super.onFoodEaten(stack, world, player);
        if (world.isRemote) {
            return;
        }
        ChakraHelper.restore(player, CHAKRA_RESTORE);
        player.addPotionEffect(new PotionEffect(MobEffects.HASTE, 600, 1, false, true));
        player.addPotionEffect(new PotionEffect(MobEffects.RESISTANCE, 300, 0, false, true));
        // The comedown, straight out of the source material.
        player.addPotionEffect(new PotionEffect(MobEffects.NAUSEA, 100, 0, false, true));
        world.playSound(null, player.posX, player.posY, player.posZ,
                SoundEvents.ENTITY_PLAYER_BURP, SoundCategory.PLAYERS, 0.4F, 1.2F);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        tooltip.add(TextFormatting.BLUE + I18n.translateToLocalFormatted(
                "tooltip.shadowarts.chakra_pill.line", CHAKRA_RESTORE));
        tooltip.add(TextFormatting.RED + I18n.translateToLocal("tooltip.shadowarts.soldier_pill.line"));
    }
}
