// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.utils;

import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;

public final class ExpUtils
{
    private ExpUtils() {
        throw new AssertionError((Object)"Util classes should not be initialized");
    }
    
    public static void setExp(@NotNull final Player target, @NotNull final String stringAmount) throws NumberFormatException {
        final String lowerCase = stringAmount.toLowerCase(Locale.ENGLISH);
        long amount;
        if (stringAmount.contains("l")) {
            final int neededLevel = Integer.parseInt(lowerCase.replaceAll("l", "")) + target.getLevel();
            amount = getExpToLevel(neededLevel) + (getTotalExperience(target) - getExpToLevel(target.getLevel()));
            setTotalExperience(target, 0);
        }
        else {
            amount = Long.parseLong(lowerCase);
        }
        amount += getTotalExperience(target);
        if (amount > 2147483647L) {
            amount = 2147483647L;
        }
        if (amount < 0L) {
            amount = 0L;
        }
        setTotalExperience(target, (int)amount);
    }
    
    public static void setTotalExperience(@NotNull final Player player, final int exp) throws IllegalArgumentException {
        if (exp < 0) {
            throw new IllegalArgumentException("Experience is negative!");
        }
        player.setExp(0.0f);
        player.setLevel(0);
        player.setTotalExperience(0);
        int amount = exp;
        while (amount > 0) {
            final int expToLevel = getExpAtLevel(player);
            amount -= expToLevel;
            if (amount >= 0) {
                player.giveExp(expToLevel);
            }
            else {
                amount += expToLevel;
                player.giveExp(amount);
                amount = 0;
            }
        }
    }
    
    private static int getExpAtLevel(@NotNull final Player player) {
        return getExpAtLevel(player.getLevel());
    }
    
    public static int getExpAtLevel(final int level) {
        if (level <= 15) {
            return 2 * level + 7;
        }
        if (level <= 30) {
            return 5 * level - 38;
        }
        return 9 * level - 158;
    }
    
    public static int getExpToLevel(final int level) {
        int currentLevel = 0;
        int exp = 0;
        while (currentLevel < level) {
            exp += getExpAtLevel(currentLevel);
            ++currentLevel;
        }
        if (exp < 0) {
            exp = Integer.MAX_VALUE;
        }
        return exp;
    }
    
    public static int getTotalExperience(@NotNull final Player player) {
        int exp = Math.round(getExpAtLevel(player) * player.getExp());
        for (int currentLevel = player.getLevel(); currentLevel > 0; --currentLevel, exp += getExpAtLevel(currentLevel)) {}
        if (exp < 0) {
            exp = Integer.MAX_VALUE;
        }
        return exp;
    }
}
