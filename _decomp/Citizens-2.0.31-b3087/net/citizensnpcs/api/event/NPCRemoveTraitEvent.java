// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;

public class NPCRemoveTraitEvent extends NPCTraitEvent
{
    private static final HandlerList handlers;
    
    public NPCRemoveTraitEvent(final NPC npc, final Trait trait) {
        super(npc, trait);
    }
    
    public HandlerList getHandlers() {
        return NPCRemoveTraitEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return NPCRemoveTraitEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
