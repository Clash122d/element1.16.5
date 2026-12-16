// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class eB extends Event implements Cancellable
{
    public final Player tJ;
    public final Entity tK;
    boolean isCancelled;
    
    public eB(final Player tj, final Entity tk) {
        this.tJ = tj;
        this.tK = tk;
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean isCancelled) {
        this.isCancelled = isCancelled;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        throw new RuntimeException("DUMMY EVENT TRIGGERED!");
    }
}
