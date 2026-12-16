// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.util;

import lombok.Generated;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import java.util.function.Predicate;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.Location;

public final class AbilityUtils
{
    public static void playExplosion(final Location loc, final Ability ability, final float explosion, final long revert) {
        loc.getWorld().playSound(loc, Sound.ENTITY_GENERIC_EXPLODE, 1.0f, 1.0f);
        ParticleEffect.EXPLOSION_NORMAL.display(loc, explosion, explosion, explosion, 0.0f, 20);
        for (final Block b : GeneralMethods.getBlocksAroundPoint(loc, (double)explosion)) {
            if (!ElementalAbility.isWater(b)) {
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
    
    public static boolean getEntityCollision(final Location location, final Player player, final double hitBox, final Predicate<LivingEntity> consumer) {
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(location, hitBox, true)) {
            if (entity instanceof final LivingEntity livingEntity) {
                if (player == livingEntity) {
                    continue;
                }
                if (consumer.test(livingEntity)) {
                    return true;
                }
                continue;
            }
        }
        return false;
    }
    
    @Generated
    private AbilityUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
