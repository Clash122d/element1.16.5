// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.util.Vector;
import org.bukkit.event.Cancellable;

public class NPCPushEvent extends NPCEvent implements Cancellable
{
    private boolean cancelled;
    private Vector collisionVector;
    private static final HandlerList handlers;
    
    public NPCPushEvent(final NPC npc, final Vector vector) {
        super(npc);
        this.collisionVector = vector;
    }
    
    public Vector getCollisionVector() {
        return this.collisionVector;
    }
    
    public HandlerList getHandlers() {
        return NPCPushEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    public void setCollisionVector(final Vector vector) {
        this.collisionVector = vector;
    }
    
    public static HandlerList getHandlerList() {
        return NPCPushEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
