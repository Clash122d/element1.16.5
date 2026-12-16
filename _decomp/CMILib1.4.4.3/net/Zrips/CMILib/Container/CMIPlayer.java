// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import org.bukkit.attribute.Attribute;
import net.Zrips.CMILib.Version.Version;
import java.util.Iterator;
import net.Zrips.CMILib.Colors.CMIChatColor;
import org.bukkit.Bukkit;
import java.util.UUID;
import org.bukkit.entity.Player;

public class CMIPlayer
{
    public static Player getByName(String name) {
        if (name.length() == 36) {
            try {
                final UUID uuid = UUID.fromString(name);
                return Bukkit.getPlayer(uuid);
            }
            catch (final Throwable t) {}
        }
        name = CMIChatColor.stripColor(name);
        Player player = Bukkit.getPlayerExact(name);
        if (player != null) {
            return player;
        }
        player = Bukkit.getPlayer(name);
        if (player != null) {
            return player;
        }
        for (final Player one : Bukkit.getOnlinePlayers()) {
            if (one.getDisplayName() != null) {
                if (one.getDisplayName().isEmpty()) {
                    continue;
                }
                if (CMIChatColor.stripColor(one.getDisplayName()).equalsIgnoreCase(name)) {
                    return one;
                }
                continue;
            }
        }
        return player;
    }
    
    public static double getMaxHealth(final Player player) {
        if (Version.isCurrentEqualOrHigher(Version.v1_9_R1)) {
            return player.getAttribute(Attribute.GENERIC_MAX_HEALTH).getBaseValue();
        }
        return player.getMaxHealth();
    }
}
