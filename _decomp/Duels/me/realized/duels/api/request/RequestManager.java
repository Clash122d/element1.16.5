// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.request;

import org.bukkit.entity.Player;
import java.util.UUID;
import java.util.Set;

public interface RequestManager
{
    Set<UUID> getAutoRequests();
    
    boolean isOnAutoRequest(final UUID p0);
    
    void addAutoRequest(final UUID p0);
    
    void removeAutoRequest(final UUID p0);
    
    void autoRemoveAutoRequest(final Player p0);
    
    void resetAutoRequests();
    
    Request get(final Player p0, final Player p1);
    
    boolean has(final Player p0, final Player p1);
    
    Request remove(final Player p0, final Player p1);
    
    void remove(final Player p0);
}
