package com.shadowarts.jutsu;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.narutomod.item.ItemJutsu;

/**
 * "Kagebayashi — Shadow Field": the addon's signature ninjutsu.
 *
 * <p>Shadow chakra erupts in a cone in front of the caster, damaging and
 * knocking back everything inside. Damage scales with the charge the player
 * holds, using the same power curve as NarutoMod's own jutsu scrolls.</p>
 */
public final class JutsuShadowField implements ItemJutsu.IJutsuCallback {

    /** Damage at the minimum charge. */
    private static final float BASE_DAMAGE = 4.0F;
    /** Extra damage per point of charge (power runs from 1.0 to 3.0). */
    private static final float DAMAGE_PER_POWER = 6.0F;
    /** Reach of the cone in blocks. */
    private static final double RANGE = 7.0D;
    /** Cosine of half the cone's opening angle (75 degrees total). */
    private static final double COS_HALF_ANGLE = Math.cos(Math.toRadians(37.5D));

    @Override
    public boolean createJutsu(ItemStack stack, EntityLivingBase entity, float power) {
        if (entity.world.isRemote) {
            return true;
        }

        World world = entity.world;
        Vec3d eye = entity.getPositionEyes(1.0F);
        Vec3d look = entity.getLookVec();
        Vec3d end = eye.add(look.scale(RANGE));

        AxisAlignedBB search = new AxisAlignedBB(
                Math.min(eye.x, end.x), Math.min(eye.y, end.y), Math.min(eye.z, end.z),
                Math.max(eye.x, end.x), Math.max(eye.y, end.y), Math.max(eye.z, end.z)
        ).grow(RANGE * 0.7D);

        float damage = BASE_DAMAGE + DAMAGE_PER_POWER * Math.max(power, 1.0F);
        int hits = 0;

        for (EntityLivingBase target : world.getEntitiesWithinAABB(EntityLivingBase.class, search)) {
            if (target == entity || target.isDead || !ItemJutsu.canTarget(target)) {
                continue;
            }
            Vec3d toTarget = target.getPositionVector()
                    .addVector(0.0D, target.height * 0.5D, 0.0D)
                    .subtract(eye);
            double distance = toTarget.lengthVector();
            if (distance > RANGE + 1.0D || distance < 0.1D) {
                continue;
            }
            Vec3d direction = toTarget.scale(1.0D / distance);
            if (direction.dotProduct(look) < COS_HALF_ANGLE) {
                continue;
            }

            target.attackEntityFrom(ItemJutsu.causeJutsuDamage(entity, null), damage);
            target.motionX += direction.x * 0.9D;
            target.motionY += 0.35D;
            target.motionZ += direction.z * 0.9D;
            target.velocityChanged = true;
            hits++;
        }

        if (world instanceof WorldServer) {
            WorldServer server = (WorldServer) world;
            for (int step = 1; step <= 6; step++) {
                Vec3d point = eye.add(look.scale(step));
                server.spawnParticle(EnumParticleTypes.SPELL_WITCH,
                        point.x, point.y, point.z, 3, 0.3D, 0.3D, 0.3D, 0.0D);
                server.spawnParticle(EnumParticleTypes.SMOKE_NORMAL,
                        point.x, point.y, point.z, 1, 0.15D, 0.15D, 0.15D, 0.005D);
            }
            if (hits > 0) {
                server.spawnParticle(EnumParticleTypes.CRIT,
                        end.x, end.y, end.z, 12, 0.6D, 0.6D, 0.6D, 0.15D);
            }
        }
        world.playSound(null, eye.x, eye.y, eye.z,
                SoundEvents.ENTITY_EVOKER_CAST_SPELL, SoundCategory.PLAYERS, 1.0F, 0.65F);
        return true;
    }

    @Override
    public float getBasePower() {
        return 1.0F;
    }

    @Override
    public float getPowerupDelay() {
        return 30.0F;
    }

    @Override
    public float getMaxPower() {
        return 3.0F;
    }

    /** Explains, in chat, why a non-ninja cannot use the scroll yet. */
    public static void explainLocked(EntityPlayer player) {
        if (player.world.isRemote) {
            return;
        }
        player.sendStatusMessage(new TextComponentTranslation("chat.shadowarts.scroll.not_ninja"), false);
    }
}
