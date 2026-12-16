// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.event;

import org.bukkit.Bukkit;
import java.util.UUID;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public abstract class PlayerPointsEvent extends Event implements Cancellable
{
    private final UUID playerId;
    private int change;
    private boolean cancelled;
    
    public PlayerPointsEvent(final UUID id, final int change) {
        super(!Bukkit.isPrimaryThread());
        this.playerId = id;
        this.change = change;
    }
    
    public int getChange() {
        return this.change;
    }
    
    public void setChange(final int change) {
        this.change = change;
    }
    
    public UUID getPlayerId() {
        return this.playerId;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
}
