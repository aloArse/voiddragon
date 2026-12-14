package com.shadowarts.item;

import com.shadowarts.ShadowArts;
import com.shadowarts.compat.ChakraHelper;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/**
 * Ichiraku Ramen — a proper bowl of noodles.
 *
 * <p>Food first, chakra second: it restores a chunk of chakra and applies
 * NarutoMod's own chakra-regeneration effect for a few seconds.</p>
 */
public class ItemChakraRamen extends ItemFood {

    private static final int CHAKRA_RESTORE = 60;

    public ItemChakraRamen() {
        super(8, 0.8F, false);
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
        ChakraHelper.applyRegeneration(player, 240, 0);
        player.addPotionEffect(new PotionEffect(MobEffects.SATURATION, 20, 0, false, true));
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        tooltip.add(TextFormatting.GOLD + I18n.translateToLocal("tooltip.shadowarts.ramen.line1"));
        tooltip.add(TextFormatting.DARK_GRAY + I18n.translateToLocal("tooltip.shadowarts.ramen.line2"));
    }
}
