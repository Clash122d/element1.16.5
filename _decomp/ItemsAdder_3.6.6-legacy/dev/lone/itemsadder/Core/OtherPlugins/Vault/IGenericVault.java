// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.Vault;

import org.bukkit.entity.Player;

public interface IGenericVault
{
    void setPlayerPrefix(final Player p0, final String p1);
    
    void setPlayerSuffix(final Player p0, final String p1);
    
    String getPlayerPrefix(final Player p0);
    
    String getPlayerSuffix(final Player p0);
}
