package com.shadowarts.item;

import com.shadowarts.ShadowArts;
import com.shadowarts.jutsu.JutsuShadowField;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.narutomod.PlayerTracker;
import net.narutomod.item.ItemJutsu;
import net.narutomod.item.ItemJutsu.JutsuEnum;
import net.narutomod.item.ItemJutsu.JutsuEnum.Type;

/**
 * Kage Scroll — the addon's own jutsu scroll, running on NarutoMod's chakra,
 * jutsu-XP and cooldown systems.
 *
 * <p>The scroll carries a single jutsu, {@link #SHADOW_FIELD}, and behaves like
 * a native scroll: hold right-click to charge, release to cast. It binds itself
 * to its first holder so the technique cannot be passed around.</p>
 */
public class ItemKageScroll extends ItemJutsu.Base {

    /** The scroll's only jutsu. Index 0 keeps the NBT tables minimal. */
    public static final JutsuEnum SHADOW_FIELD = new JutsuEnum(
            0,              // index within this scroll
            "shadow_field", // localisation: entity.shadow_field.name
            'B',            // rank — only used for the chat display
            0,              // no XP gate: NarutoMod only awards jutsu XP on a successful cast
            80.0D,          // chakra per cast at power 1.0
            new JutsuShadowField()
    );

    public ItemKageScroll() {
        super(Type.INTON, SHADOW_FIELD);
        this.setMaxStackSize(1);
        this.setMaxDamage(0);
        this.setUnlocalizedName("shadowarts.kage_scroll");
        this.setCreativeTab(ShadowArts.TAB);
        // 12 s between casts. The base constructor fills disabled (-1) otherwise.
        this.defaultCooldownMap[0] = 240L;
    }

    /**
     * Native scrolls are handed out by NarutoMod's own GUI helper, which binds
     * the owner before the player sees them. Crafted or spawned scrolls are
     * unbound, and an unbound scroll is dead weight — so bind it here.
     */
    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack = player.getHeldItem(hand);
        if (!world.isRemote) {
            bindIfNeeded(stack, player);
            if (!PlayerTracker.isNinja(player)) {
                JutsuShadowField.explainLocked(player);
                return new ActionResult<>(EnumActionResult.FAIL, stack);
            }
            if (!isJutsuEnabled(stack, SHADOW_FIELD)) {
                // The player switched the technique off from the scroll menu.
                enableJutsu(stack, SHADOW_FIELD, true);
            }
        }
        return super.onItemRightClick(world, player, hand);
    }

    @Override
    public void onUpdate(ItemStack stack, World world, Entity entity, int slot, boolean isSelected) {
        super.onUpdate(stack, world, entity, slot, isSelected);
        if (world.isRemote || !(entity instanceof EntityPlayer)) {
            return;
        }
        // Scrolls obtained via /give or loot tables get bound on first tick.
        bindIfNeeded(stack, (EntityPlayer) entity);
    }

    private void bindIfNeeded(ItemStack stack, EntityPlayer player) {
        UUID owner = getOwnerUuid(stack);
        if (owner == null) {
            setOwner(stack, player);
            enableAllJutsus(stack, true);
            player.sendStatusMessage(new TextComponentTranslation("chat.shadowarts.scroll.bound"), true);
        }
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        tooltip.add(TextFormatting.DARK_PURPLE + I18n.translateToLocal("tooltip.shadowarts.kage_scroll.line1"));
        tooltip.add(TextFormatting.GRAY + I18n.translateToLocal("tooltip.shadowarts.kage_scroll.line2"));
        tooltip.add(TextFormatting.DARK_GRAY + I18n.translateToLocalFormatted(
                "tooltip.shadowarts.kage_scroll.cost", (int) SHADOW_FIELD.chakraUsage));
    }
}
