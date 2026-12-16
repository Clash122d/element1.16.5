// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.api.events.teleport;

import com.earth2me.essentials.ITarget;
import org.bukkit.event.player.PlayerTeleportEvent;
import net.ess3.api.IUser;
import org.bukkit.event.HandlerList;

public class TeleportWarmupEvent extends TeleportEvent
{
    private static final HandlerList handlers;
    private double delay;
    
    public TeleportWarmupEvent(final IUser teleporter, final IUser teleportee, final PlayerTeleportEvent.TeleportCause cause, final ITarget target, final double delay) {
        super(teleporter, teleportee, cause, target);
        this.delay = delay;
    }
    
    public TeleportWarmupEvent(final IUser teleportee, final PlayerTeleportEvent.TeleportCause cause, final ITarget target, final double delay) {
        super(teleportee, cause, target);
        this.delay = delay;
    }
    
    public static HandlerList getHandlerList() {
        return TeleportWarmupEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return TeleportWarmupEvent.handlers;
    }
    
    public double getDelay() {
        return this.delay;
    }
    
    public void setDelay(final double delay) {
        this.delay = delay;
    }
    
    static {
        handlers = new HandlerList();
    }
}
