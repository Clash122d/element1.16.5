// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.hook.econ;

import org.bukkit.OfflinePlayer;
import java.util.UUID;

public interface EconomyHook
{
    double getBalance(final UUID uuid);
    
    void withdrawPlayer(final UUID uuid, final double count);
    
    void depositPlayer(final UUID uuid, final double count);
    
    default double getBalance(final OfflinePlayer offlinePlayer) {
        return this.getBalance(offlinePlayer.getUniqueId());
    }
    
    default void withdrawPlayer(final OfflinePlayer offlinePlayer, final double count) {
        this.withdrawPlayer(offlinePlayer.getUniqueId(), count);
    }
    
    default void depositPlayer(final OfflinePlayer offlinePlayer, final double count) {
        this.depositPlayer(offlinePlayer.getUniqueId(), count);
    }
}
