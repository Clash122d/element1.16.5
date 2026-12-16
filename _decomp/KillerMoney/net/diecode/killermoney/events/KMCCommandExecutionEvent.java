// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.events;

import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import net.diecode.killermoney.objects.CCommand;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class KMCCommandExecutionEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final CCommand cCommand;
    private final Player killer;
    private final LivingEntity victim;
    private boolean cancelled;
    
    public KMCCommandExecutionEvent(final CCommand cCommand, final Player killer, final LivingEntity victim) {
        this.cCommand = cCommand;
        this.killer = killer;
        this.victim = victim;
    }
    
    public HandlerList getHandlers() {
        return KMCCommandExecutionEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return KMCCommandExecutionEvent.handlers;
    }
    
    public CCommand getCCommand() {
        return this.cCommand;
    }
    
    public Player getKiller() {
        return this.killer;
    }
    
    public LivingEntity getVictim() {
        return this.victim;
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
}
