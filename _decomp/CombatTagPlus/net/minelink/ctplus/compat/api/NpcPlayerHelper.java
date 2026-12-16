// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.compat.api;

import org.bukkit.entity.Player;

public interface NpcPlayerHelper
{
    Player spawn(final Player player);
    
    void despawn(final Player player);
    
    boolean isNpc(final Player player);
    
    NpcIdentity getIdentity(final Player player);
    
    void updateEquipment(final Player player);
    
    void syncOffline(final Player player);
    
    void createPlayerList(final Player player);
    
    void removePlayerList(final Player player);
}
