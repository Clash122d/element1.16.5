// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.entity.Player;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;

public class NPCLeftClickEvent extends NPCClickEvent
{
    private static final HandlerList handlers;
    
    public NPCLeftClickEvent(final NPC npc, final Player leftClicker) {
        super(npc, leftClicker);
    }
    
    @Override
    public HandlerList getHandlers() {
        return NPCLeftClickEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return NPCLeftClickEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
