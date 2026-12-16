// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.items.rechargable;

import org.bukkit.entity.Player;
import java.util.UUID;

public interface RechargeablePlayer
{
    long getRecharge(final String p0);
    
    String getRechargeKey(final String p0);
    
    PlayerRecharge getPlayerRecharge(final UUID p0);
    
    default PlayerRecharge getPlayerRecharge(final Player player) {
        return this.getPlayerRecharge(player.getUniqueId());
    }
}
