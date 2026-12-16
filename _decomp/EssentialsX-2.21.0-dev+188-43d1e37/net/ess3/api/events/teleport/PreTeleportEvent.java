// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.api.events.teleport;

import com.earth2me.essentials.ITarget;
import org.bukkit.event.player.PlayerTeleportEvent;
import net.ess3.api.IUser;
import org.bukkit.event.HandlerList;

public class PreTeleportEvent extends TeleportEvent
{
    private static final HandlerList handlers;
    
    public PreTeleportEvent(final IUser teleportee, final PlayerTeleportEvent.TeleportCause cause, final ITarget target) {
        super(teleportee, cause, target);
    }
    
    public static HandlerList getHandlerList() {
        return PreTeleportEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return PreTeleportEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
