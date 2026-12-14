package net.narutomod;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

/**
 * Compile-time stub of AHZNB's NarutoMod {@code net.narutomod.Chakra}.
 *
 * <p>Shadow Arts is compiled against these declarations only. They are never
 * packaged in the released jar: at runtime the real NarutoMod provides these
 * classes. Keeping the stubs means the addon can be built in public CI without
 * redistributing NarutoMod's jar.</p>
 *
 * <p>Signatures mirror NarutoMod 1.12.2-0.3.1-beta.</p>
 */
public class Chakra {

    public static Pathway pathway(EntityLivingBase entity) {
        throw new UnsupportedOperationException("NarutoMod API stub");
    }

    public static PathwayPlayer pathway(EntityPlayer player) {
        throw new UnsupportedOperationException("NarutoMod API stub");
    }

    public static class Pathway {

        protected Pathway(EntityLivingBase entity) {
        }

        public double getAmount() {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        public double getMax() {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        /** Negative amounts restore chakra. */
        public boolean consume(double amount) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }

        public boolean consume(double amount, boolean guard) {
            throw new UnsupportedOperationException("NarutoMod API stub");
        }
    }

    public static class PathwayPlayer extends Pathway {

        protected PathwayPlayer(EntityPlayer player) {
            super(player);
        }
    }
}
