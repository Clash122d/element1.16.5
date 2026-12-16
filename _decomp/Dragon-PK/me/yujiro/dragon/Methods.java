// 
// Decompiled by Procyon v0.6.0
// 

package me.yujiro.dragon;

import lombok.Generated;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.TempBlock;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.block.Block;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.patch.MaterialSet;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.util.Consumer;
import java.util.Iterator;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.Location;

public final class Methods
{
    public static void playFireBall(final Location loc, final double radii, final double density, final int amount) {
        for (double i = 0.0; i <= 3.141592653589793; i += 3.141592653589793 / density) {
            final double radius = Math.sin(i) * radii;
            final double y = Math.cos(i) * radii;
            for (double a = 0.0; a < 6.283185307179586; a += 6.283185307179586 / density) {
                final double x = Math.cos(a) * radius;
                final double z = Math.sin(a) * radius;
                ParticleEffect.FLAME.display(loc.clone().add(x, y, z), 0.1f, 0.1f, 0.1f, 0.0f, amount);
            }
        }
    }
    
    public static LivingEntity getAffected(final Location loc, final double radius, final Player player) {
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(loc, radius, true)) {
            if (entity instanceof final LivingEntity livingEntity) {
                if (entity == player) {
                    continue;
                }
                return livingEntity;
            }
        }
        return null;
    }
    
    public static void affectedEntities(final Location loc, final double radius, final Player player, final Consumer<LivingEntity> consumer) {
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(loc, radius, true)) {
            if (entity instanceof final LivingEntity livingEntity) {
                if (entity == player) {
                    continue;
                }
                consumer.accept((Object)livingEntity);
            }
        }
    }
    
    public static void playExplosion(final Ability ability, final Location loc, final float radius, final long revert, final boolean explode) {
        playExplosion(ability, loc, radius, revert, explode, null);
    }
    
    public static void playExplosion(final Ability ability, final Location loc, final float radius, final long revert, final boolean explode, final MaterialSet blackList) {
        loc.getWorld().playSound(loc, Sound.ENTITY_GENERIC_EXPLODE, 1.0f, 1.0f);
        ParticleEffect.EXPLOSION_NORMAL.display(loc, radius, radius, radius, 0.0f, 20);
        if (explode) {
            for (final Block b : GeneralMethods.getBlocksAroundPoint(loc, (double)radius)) {
                if (blackList != null && blackList.contains(b)) {
                    continue;
                }
                if (ElementalAbility.isWater(b)) {
                    continue;
                }
                if (ElementalAbility.isLava(b)) {
                    continue;
                }
                if (!GeneralMethods.isBreakable(b.getType())) {
                    continue;
                }
                if (GeneralMethods.isRegionProtectedFromBuild(ability, b.getLocation())) {
                    continue;
                }
                final TempBlock tb = TempBlockManager.createTempBlock(b, Material.AIR);
                tb.setRevertTime(revert);
            }
        }
    }
    
    public static Vector rotateAroundY(final Vector vector, final double angle) {
        final double angleCos = Math.cos(angle);
        final double angleSin = Math.sin(angle);
        final double x = angleCos * vector.getX() + angleSin * vector.getZ();
        final double z = -angleSin * vector.getX() + angleCos * vector.getZ();
        return vector.setX(x).setZ(z);
    }
    
    public static Vector rotateAroundAxis(final Vector orig, final Vector axis, final double angle) throws IllegalArgumentException {
        return rotateAroundNonUnitAxis(orig, isNormalized(axis) ? axis : axis.clone().normalize(), angle);
    }
    
    public static Vector rotateAroundNonUnitAxis(final Vector orig, final Vector axis, final double angle) throws IllegalArgumentException {
        final double x = orig.getX();
        final double y = orig.getY();
        final double z = orig.getZ();
        final double x2 = axis.getX();
        final double y2 = axis.getY();
        final double z2 = axis.getZ();
        final double cosTheta = Math.cos(angle);
        final double sinTheta = Math.sin(angle);
        final double dotProduct = dot(orig, axis);
        final double xPrime = x2 * dotProduct * (1.0 - cosTheta) + x * cosTheta + (-z2 * y + y2 * z) * sinTheta;
        final double yPrime = y2 * dotProduct * (1.0 - cosTheta) + y * cosTheta + (z2 * x - x2 * z) * sinTheta;
        final double zPrime = z2 * dotProduct * (1.0 - cosTheta) + z * cosTheta + (-y2 * x + x2 * y) * sinTheta;
        orig.setX(xPrime);
        orig.setY(yPrime);
        orig.setZ(zPrime);
        return orig;
    }
    
    public static boolean isNormalized(final Vector vector) {
        return Math.abs(vector.lengthSquared() - 1.0) < Vector.getEpsilon();
    }
    
    public static double dot(final Vector orig, final Vector other) {
        return orig.getX() * other.getX() + orig.getY() * other.getY() + orig.getZ() * other.getZ();
    }
    
    @Generated
    private Methods() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
