package net.narutomod.item;

import com.google.common.collect.ImmutableList;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;

/**
 * Compile-time stub of {@code net.narutomod.item.ItemJutsu} (NarutoMod 1.12.2-0.3.1-beta).
 *
 * <p>Every member declared here exists in the real class with the same signature
 * and at least the same visibility. Shadow Arts compiles against this file; the
 * released jar contains only the addon's own classes, and the real NarutoMod
 * supplies these types at runtime. If a stub drifts from the mod, the CI build
 * would succeed but the game would fail — so keep this file in lockstep with
 * NarutoMod.</p>
 */
public class ItemJutsu {

    public static DamageSource causeJutsuDamage(Entity source, Entity indirectSource) {
        throw new UnsupportedOperationException("NarutoMod API stub");
    }

    public static boolean canTarget(Entity entity) {
        throw new UnsupportedOperationException("NarutoMod API stub");
    }

    public static void setCurrentJutsuCooldown(ItemStack stack, EntityLivingBase entity, long ticks) {
        throw new UnsupportedOperationException("NarutoMod API stub");
    }

    public static void setCurrentJutsuCooldown(ItemStack stack, long ticks) {
        throw new UnsupportedOperationException("NarutoMod API stub");
    }

    public static JutsuEnum getCurrentJutsu(ItemStack stack) {
        throw new UnsupportedOperationException("NarutoMod API stub");
    }

    public static double getMaxPower(EntityLivingBase entity, double chakraUsage) {
        throw new UnsupportedOperationException("NarutoMod API stub");
    }

    /** Implemented by jutsu callbacks (the mod's own jutsus implement it too). */
    public interface IJutsuCallback {

        boolean createJutsu(ItemStack stack, EntityLivingBase entity, float power);

        default float getBasePower() {
            return 0.0F;
        }

        default float getPowerupDelay() {
            return 0.0F;
        }

        default float getMaxPower() {
            return 1000.0F;
        }
    }

    public static class JutsuEnum {

        public enum Type {
            NINJUTSU, DOTON, FUTON, KATON, RAITON, SUITON, INTON, YOTON, JINTON, MOKUTON,
            JITON, IRYO, HYOTON, BAKUTON, SHAKUTON, BYAKUGAN, SHARINGAN, RINNEGAN, RANTON,
            SHIKOTSUMYAKU, KUCHIYOSE, TENSEIGAN, SENJUTSU, SIXPATHSENJUTSU, KEKKEIMORA, OTHER
        }

        public final int index;
        public final String unlocalizedName;
        public final char rank;
        public final int requiredXP;
        public final double chakraUsage;
        public final IJutsuCallback jutsu;

        public JutsuEnum(int index, String name, char rank, IJutsuCallback jutsu) {
            this(index, name, rank, rankXp(rank), 20.0D, jutsu);
        }

        public JutsuEnum(int index, String name, char rank, double chakraUsage, IJutsuCallback jutsu) {
            this(index, name, rank, rankXp(rank), chakraUsage, jutsu);
        }

        public JutsuEnum(int index, String name, char rank, int requiredXp, double chakraUsage,
                        IJutsuCallback jutsu) {
            this.index = index;
            this.unlocalizedName = name;
            this.rank = rank;
            this.requiredXP = requiredXp;
            this.chakraUsage = chakraUsage;
            this.jutsu = jutsu;
        }

        private static int rankXp(char rank) {
            switch (rank) {
                case 'S':
                    return 400;
                case 'A':
                    return 250;
                case 'B':
                    return 200;
                case 'C':
                    return 150;
                case 'D':
                    return 100;
                default:
                    return 0;
            }
        }

        /** {@code setType} is package-private in the real mod; do not call it. */
        public Type getType() {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        public String getName() {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }
    }

    /** Base class for jutsu scrolls. */
    public abstract static class Base extends Item {

        private final ImmutableList<JutsuEnum> jutsuList;
        protected final long[] defaultCooldownMap;
        private final int[] jutsuXpMap;

        protected Base(JutsuEnum.Type type, JutsuEnum... jutsus) {
            this.jutsuList = ImmutableList.copyOf(jutsus);
            this.defaultCooldownMap = new long[jutsus.length];
            this.jutsuXpMap = new int[jutsus.length];
            for (int i = 0; i < jutsus.length; i++) {
                this.defaultCooldownMap[i] = -1L;
                this.jutsuXpMap[i] = 0;
            }
        }

        public void setOwner(ItemStack stack, EntityLivingBase entity) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        protected UUID getOwnerUuid(ItemStack stack) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        public boolean isOwner(ItemStack stack, EntityLivingBase entity) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        public void enableJutsu(ItemStack stack, JutsuEnum jutsu, boolean enable) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        public boolean isJutsuEnabled(ItemStack stack, JutsuEnum jutsu) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        public void enableAllJutsus(ItemStack stack, boolean enable) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        public void setIsAffinity(ItemStack stack, boolean affinity) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        public int getRequiredXp(ItemStack stack, JutsuEnum jutsu) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        public int getJutsuXp(ItemStack stack, JutsuEnum jutsu) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        public void addCurrentJutsuXp(ItemStack stack, int xp) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        public void setCurrentJutsuCooldown(ItemStack stack, long ticks) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        public JutsuEnum getCurrentJutsu(ItemStack stack) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        @Override
        public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        @Override
        public void onUpdate(ItemStack stack, World world, Entity entity, int itemSlot, boolean isSelected) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        @Override
        public EnumAction getItemUseAction(ItemStack stack) {
            return EnumAction.BOW;
        }

        @Override
        public int getMaxItemUseDuration(ItemStack stack) {
            return 72000;
        }

        @Override
        public void onPlayerStoppedUsing(ItemStack stack, World world, EntityLivingBase entityLiving, int timeLeft) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        protected boolean executeJutsu(ItemStack stack, EntityLivingBase entity, float power) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        /** Compile-time reminder that this overload exists on the real class. */
        public EnumActionResult canActivateJutsu(ItemStack stack, JutsuEnum jutsu, EntityPlayer player) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }
    }
}
