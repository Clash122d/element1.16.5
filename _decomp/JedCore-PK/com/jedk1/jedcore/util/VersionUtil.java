// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.util;

import com.projectkorra.projectkorra.earthbending.passive.DensityShift;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.MovementHandler;
import com.projectkorra.projectkorra.ability.EarthAbility;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import java.lang.reflect.Method;

public class VersionUtil
{
    private static Method isImmobilizedMethod;
    private static Method isPassiveSandMethod;
    private static Method revertSandMethod;
    private static boolean hasMovementHandler;
    
    public static Location getTargetedLocation(final Player player, final double range, final Material... materials) {
        return GeneralMethods.getTargetedLocation(player, range, materials);
    }
    
    public static Location getTargetedLocationTransparent(final Player player, final double range) {
        final Material[] transparent = GeneralMethods.NON_OPAQUE;
        return GeneralMethods.getTargetedLocation(player, range, transparent);
    }
    
    public static void playSandbendingSound(final Location loc) {
        EarthAbility.playSandbendingSound(loc);
    }
    
    public static boolean isImmobilized(final Player player) {
        if (VersionUtil.isImmobilizedMethod != null) {
            try {
                return (boolean)VersionUtil.isImmobilizedMethod.invoke(null, player);
            }
            catch (final Exception ex) {}
        }
        return false;
    }
    
    public static boolean isStopped(final Player player) {
        if (VersionUtil.hasMovementHandler) {
            return MovementHandler.isStopped((Entity)player);
        }
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        return (bPlayer != null && bPlayer.isParalyzed()) || isImmobilized(player);
    }
    
    public static boolean isPassiveSand(final Block block) {
        if (VersionUtil.isPassiveSandMethod != null) {
            try {
                return (boolean)VersionUtil.isPassiveSandMethod.invoke(null, block);
            }
            catch (final Exception ex) {}
        }
        return DensityShift.isPassiveSand(block);
    }
    
    public static void revertSand(final Block block) {
        if (VersionUtil.revertSandMethod != null) {
            try {
                VersionUtil.revertSandMethod.invoke(null, block);
                return;
            }
            catch (final Exception ex) {}
        }
        DensityShift.revertSand(block);
    }
    
    private static void setupEarthPassive() {
        try {
            final Class<?> earthPassive = Class.forName("com.projectkorra.projectkorra.earthbending.passive.EarthPassive");
            VersionUtil.isPassiveSandMethod = earthPassive.getDeclaredMethod("isPassiveSand", Block.class);
            VersionUtil.revertSandMethod = earthPassive.getDeclaredMethod("revertSand", Block.class);
        }
        catch (final ClassNotFoundException | NoSuchMethodException ex) {}
    }
    
    private static void setupImmobilize() {
        try {
            final Class<?> comboClass = Class.forName("com.projectkorra.projectkorra.chiblocking.combo.ChiCombo");
            VersionUtil.isImmobilizedMethod = comboClass.getDeclaredMethod("isParalyzed", Player.class);
        }
        catch (final ClassNotFoundException | NoSuchMethodException ex) {
            try {
                final Class<?> immobilize = Class.forName("com.projectkorra.projectkorra.chiblocking.Immobilize");
                VersionUtil.isImmobilizedMethod = immobilize.getDeclaredMethod("isParalyzed", Player.class);
            }
            catch (final ClassNotFoundException | NoSuchMethodException ex2) {}
        }
    }
    
    static {
        VersionUtil.isImmobilizedMethod = null;
        VersionUtil.isPassiveSandMethod = null;
        VersionUtil.revertSandMethod = null;
        VersionUtil.hasMovementHandler = false;
        setupImmobilize();
        setupEarthPassive();
    }
}
