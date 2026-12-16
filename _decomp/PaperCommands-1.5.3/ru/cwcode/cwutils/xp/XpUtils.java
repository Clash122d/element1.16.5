// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.xp;

import org.bukkit.entity.Player;
import org.bukkit.entity.EntityType;
import java.util.Objects;
import org.bukkit.World;
import org.bukkit.entity.ExperienceOrb;
import org.bukkit.Location;

public class XpUtils
{
    public static void dropExp(final Location location, final int xp) {
        final ExperienceOrb orb = (ExperienceOrb)Objects.requireNonNull(location.getWorld()).spawnEntity(location, EntityType.EXPERIENCE_ORB);
        orb.setExperience(xp);
    }
    
    public static int getExp(final Player player) {
        return getExpFromLevel(player.getLevel()) + Math.round(getExpToNext(player.getLevel()) * player.getExp());
    }
    
    public static int getExpFromLevel(final int level) {
        if (level > 30) {
            return (int)(4.5 * level * level - 162.5 * level + 2220.0);
        }
        if (level > 15) {
            return (int)(2.5 * level * level - 40.5 * level + 360.0);
        }
        return level * level + 6 * level;
    }
    
    public static double getLevelFromExp(final long exp) {
        if (exp > 1395L) {
            return (Math.sqrt((double)(72L * exp - 54215L)) + 325.0) / 18.0;
        }
        if (exp > 315L) {
            return Math.sqrt((double)(40L * exp - 7839L)) / 10.0 + 8.1;
        }
        if (exp > 0L) {
            return Math.sqrt((double)(exp + 9L)) - 3.0;
        }
        return 0.0;
    }
    
    public static void changeExp(final Player player, int exp) {
        exp += getExp(player);
        if (exp < 0) {
            exp = 0;
        }
        final double levelAndExp = getLevelFromExp(exp);
        final int level = (int)levelAndExp;
        player.setLevel(level);
        player.setExp((float)(levelAndExp - level));
    }
    
    private static int getExpToNext(final int level) {
        if (level > 30) {
            return 9 * level - 158;
        }
        if (level > 15) {
            return 5 * level - 38;
        }
        return 2 * level + 7;
    }
}
