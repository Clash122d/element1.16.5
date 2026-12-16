// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api;

import org.bukkit.entity.Player;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.data.UserData;
import java.util.UUID;

@Deprecated
public class DuelsAPI
{
    @Deprecated
    public static UserData getUser(final UUID uuid, final boolean force) {
        return DuelsPlugin.getInstance().getUserManager().get(uuid);
    }
    
    @Deprecated
    public static UserData getUser(final Player player, final boolean force) {
        return DuelsPlugin.getInstance().getUserManager().get(player);
    }
    
    @Deprecated
    public static boolean isInMatch(final Player player) {
        return DuelsPlugin.getInstance().getArenaManager().isInMatch(player);
    }
    
    @Deprecated
    public static String getVersion() {
        return DuelsPlugin.getInstance().getVersion();
    }
}
