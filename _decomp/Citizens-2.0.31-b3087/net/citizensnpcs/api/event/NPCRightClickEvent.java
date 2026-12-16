// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.entity.Player;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;

public class NPCRightClickEvent extends NPCClickEvent
{
    private boolean toCancel;
    private static final HandlerList handlers;
    
    public NPCRightClickEvent(final NPC npc, final Player rightClicker) {
        super(npc, rightClicker);
    }
    
    @Override
    public HandlerList getHandlers() {
        return NPCRightClickEvent.handlers;
    }
    
    public boolean isDelayedCancellation() {
        return this.toCancel;
    }
    
    public void setDelayedCancellation(final boolean toCancel) {
        this.toCancel = true;
    }
    
    public static HandlerList getHandlerList() {
        return NPCRightClickEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
