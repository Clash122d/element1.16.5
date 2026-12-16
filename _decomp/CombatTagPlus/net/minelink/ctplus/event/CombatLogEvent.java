// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.event;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.player.PlayerEvent;

public final class CombatLogEvent extends PlayerEvent implements Cancellable
{
    private static final HandlerList handlers;
    private final Reason reason;
    private boolean cancelled;
    
    public CombatLogEvent(final Player player, final Reason reason) {
        super((Player)Preconditions.checkNotNull((Object)player, (Object)"Null player"));
        this.reason = (Reason)Preconditions.checkNotNull((Object)reason, (Object)"Null reason");
    }
    
    public static HandlerList getHandlerList() {
        return CombatLogEvent.handlers;
    }
    
    public Reason getReason() {
        return this.reason;
    }
    
    public HandlerList getHandlers() {
        return CombatLogEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    static {
        handlers = new HandlerList();
    }
    
    public enum Reason
    {
        TAGGED, 
        UNSAFE_LOGOUT;
    }
}
