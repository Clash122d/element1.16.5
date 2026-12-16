// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;

public abstract class NPCClickEvent extends NPCEvent implements Cancellable
{
    private boolean cancelled;
    private final Player clicker;
    private static final HandlerList handlers;
    
    protected NPCClickEvent(final NPC npc, final Player clicker) {
        super(npc);
        this.cancelled = false;
        this.clicker = clicker;
    }
    
    public Player getClicker() {
        return this.clicker;
    }
    
    public HandlerList getHandlers() {
        return NPCClickEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public static HandlerList getHandlerList() {
        return NPCClickEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
