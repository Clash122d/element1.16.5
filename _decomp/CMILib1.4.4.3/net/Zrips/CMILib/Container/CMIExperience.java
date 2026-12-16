// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import org.bukkit.entity.Player;
import net.Zrips.CMILib.Version.Version;

public class CMIExperience
{
    public static long getXpToLevelUpFrom(final int level) {
        if (Version.isCurrentLower(Version.v1_8_R1)) {
            return (level <= 16) ? 17L : ((level <= 31) ? (3 * level - 31) : (7L * level - 155L));
        }
        return (level <= 15) ? (2 * level + 7) : ((level <= 30) ? (5 * level - 38) : (9L * level - 158L));
    }
    
    public static long getTotalExpToLevel(final int level) {
        if (Version.isCurrentLower(Version.v1_8_R1)) {
            return (level <= 16) ? (17 * level) : ((level <= 31) ? (3 * level * level / 2 - 59 * level / 2 + 360) : ((long)(7 * level * level / 2 - 303 * level / 2 + 2220)));
        }
        return (long)((level <= 16) ? (level * level + 6 * level) : ((level <= 31) ? (2.5 * level * level - 40.5 * level + 360.0) : (4.5 * level * level - 162.5 * level + 2220.0)));
    }
    
    public static void setLevel(final Player player, final int level) {
        if (player == null) {
            return;
        }
        player.setLevel(0);
        player.setExp(0.0f);
        player.setTotalExperience(0);
        player.setLevel(level);
    }
    
    public static int levelFromExp(final long exp) {
        return (int)Math.floor((Math.sqrt(72.0 * exp - 54215.0) + 325.0) / 18.0);
    }
    
    public static void setExp(final Player player, long exp) {
        if (player == null) {
            return;
        }
        exp = (long)CMINumber.clamp((double)exp, 0.0, 3.4028234663852886E38);
        if (Version.isCurrentLower(Version.v1_8_R1) || exp < 2147483647L) {
            player.setLevel(0);
            player.setExp(0.0f);
            player.setTotalExperience(0);
            player.giveExp((int)exp);
            return;
        }
        final int level = levelFromExp(exp);
        final float leftOver = (float)(exp - getTotalExpToLevel(level));
        final float delta = (float)getXpToLevelUpFrom(level);
        player.setTotalExperience(0);
        player.setLevel(level);
        player.setExp((float)CMINumber.clamp(leftOver / delta, 0.0, 1));
    }
    
    public static void addExp(final Player player, final long exp) {
        if (player == null) {
            return;
        }
        setExp(player, getTotalExp(player) + exp);
    }
    
    public static void takeExp(final Player player, final long exp) {
        if (player == null) {
            return;
        }
        setExp(player, getTotalExp(player) - exp);
    }
    
    public static long getMissingExp(final Player player) {
        if (player == null) {
            return 0L;
        }
        return getXpToLevelUpFrom(player.getLevel()) - getExpForCurrentLevel(player);
    }
    
    public static int getLevel(final Player player) {
        if (player == null) {
            return 0;
        }
        return player.getLevel();
    }
    
    public static long getExpForCurrentLevel(final Player player) {
        if (player == null) {
            return 0L;
        }
        return getTotalExp(player) - getTotalExpToLevel(player.getLevel());
    }
    
    public static long getTotalExp(final Player player) {
        if (player == null) {
            return 0L;
        }
        return getTotalExpToLevel(player.getLevel()) + Math.round(getXpToLevelUpFrom(player.getLevel()) * player.getExp());
    }
}
