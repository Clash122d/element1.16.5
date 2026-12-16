// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import org.bukkit.entity.Player;
import net.Zrips.CMILib.Version.Version;

public class CMIExp
{
    public static int levelToExp(final int level) {
        if (Version.isCurrentLower(Version.v1_8_R1)) {
            if (level <= 15) {
                return 17 * level;
            }
            if (level <= 30) {
                return 3 * level * level / 2 - 59 * level / 2 + 360;
            }
            return 7 * level * level / 2 - 303 * level / 2 + 2220;
        }
        else {
            if (level <= 15) {
                return level * level + 6 * level;
            }
            if (level <= 30) {
                return (int)(2.5 * level * level - 40.5 * level + 360.0);
            }
            return (int)(4.5 * level * level - 162.5 * level + 2220.0);
        }
    }
    
    public static int deltaLevelToExp(final int level) {
        if (Version.isCurrentLower(Version.v1_8_R1)) {
            if (level <= 16) {
                return 17;
            }
            if (level <= 31) {
                return 3 * level - 31;
            }
            return 7 * level - 155;
        }
        else {
            if (level <= 15) {
                return 2 * level + 7;
            }
            if (level <= 30) {
                return 5 * level - 38;
            }
            return 9 * level - 158;
        }
    }
    
    public static int currentlevelxpdelta(final Player player) {
        return deltaLevelToExp(player.getLevel()) - (levelToExp(player.getLevel()) + Math.round(deltaLevelToExp(player.getLevel()) * player.getExp()) - levelToExp(player.getLevel()));
    }
    
    public static int getPlayerExperience(final Player player) {
        return (int)(levelToExp(player.getLevel()) + Math.floor(deltaLevelToExp(player.getLevel()) * player.getExp()));
    }
    
    public static void setTotalExperience(final Player player, final int xp) {
        player.setTotalExperience(0);
        player.setLevel(0);
        player.setExp(0.0f);
        player.setTotalExperience(0);
        if (xp < 1) {
            return;
        }
        player.giveExp(xp);
        final int xpForLevel = levelToExp(player.getLevel());
        final int delta = deltaLevelToExp(player.getLevel());
        player.setExp((xp - xpForLevel) / (float)delta);
    }
    
    public static int expToLevel(final double sourceleftexp, double d) {
        if (d > 21863.0) {
            d = 21863.0;
        }
        for (int i = 1; i <= d + 1.0; ++i) {
            final double levelexp = levelToExp(i);
            if (levelexp > sourceleftexp) {
                return i - 1;
            }
        }
        return 0;
    }
}
