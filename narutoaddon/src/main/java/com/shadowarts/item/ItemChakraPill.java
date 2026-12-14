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
 * Chakra Pill — a field ration that refills chakra instantly.
 *
 * <p>Nutrition is deliberately low; the chakra is the point. The large variant
 * trades a longer crafting effort for a bigger restore plus brief buffs.</p>
 */
public class ItemChakraPill extends ItemFood {

    private final int chakraRestore;
    private final boolean large;

    public ItemChakraPill(int chakraRestore, boolean large) {
        super(large ? 2 : 1, large ? 0.9F : 0.6F, false);
        this.chakraRestore = chakraRestore;
        this.large = large;
        this.setAlwaysEdible();
        this.setMaxStackSize(16);
        this.setCreativeTab(ShadowArts.TAB);
    }

    public int getChakraRestore() {
        return chakraRestore;
    }

    @Override
    protected void onFoodEaten(ItemStack stack, World world, EntityPlayer player) {
        super.onFoodEaten(stack, world, player);
        if (world.isRemote) {
            return;
        }
        double restored = ChakraHelper.restore(player, chakraRestore);
        if (restored <= 0.0D) {
            ChakraHelper.notify(player, "chat.shadowarts.pill.already_full");
            return;
        }
        world.playSound(null, player.posX, player.posY, player.posZ,
                SoundEvents.ENTITY_PLAYER_BURP, SoundCategory.PLAYERS, 0.5F, 1.6F);
        if (large) {
            player.addPotionEffect(new PotionEffect(MobEffects.SPEED, 200, 0, false, true));
            player.addPotionEffect(new PotionEffect(MobEffects.REGENERATION, 100, 0, false, true));
        }
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        tooltip.add(TextFormatting.BLUE + I18n.translateToLocalFormatted(
                "tooltip.shadowarts.chakra_pill.line", chakraRestore));
        tooltip.add(TextFormatting.DARK_GRAY + I18n.translateToLocal("tooltip.shadowarts.chakra_pill.note"));
    }
}
