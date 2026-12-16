// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.leashing;

import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public interface LeashFlag
{
    boolean check(final Player p0, final LivingEntity p1, final double p2, final Settings p3);
    
    default String getMissingMessage(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
        return null;
    }
    
    default boolean ignoredByHelper() {
        return false;
    }
    
    default String getMessagePrefix(final boolean right) {
        if (right) {
            return "" + ChatColor.GREEN + ChatColor.BOLD + "\u2714 " + ChatColor.RESET;
        }
        return "" + ChatColor.RED + ChatColor.BOLD + "\u2718 " + ChatColor.RESET;
    }
}
