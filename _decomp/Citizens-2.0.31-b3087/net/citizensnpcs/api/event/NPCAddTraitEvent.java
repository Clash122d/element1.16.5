// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;

public class NPCAddTraitEvent extends NPCTraitEvent
{
    private static final HandlerList handlers;
    
    public NPCAddTraitEvent(final NPC npc, final Trait trait) {
        super(npc, trait);
    }
    
    public HandlerList getHandlers() {
        return NPCAddTraitEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return NPCAddTraitEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
