// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;

public class NPCRenameEvent extends NPCEvent
{
    private String newName;
    private final String oldName;
    private static final HandlerList handlers;
    
    public NPCRenameEvent(final NPC npc, final String oldName, final String newName) {
        super(npc);
        this.oldName = oldName;
        this.setNewName(newName);
    }
    
    public HandlerList getHandlers() {
        return NPCRenameEvent.handlers;
    }
    
    public String getNewName() {
        return this.newName;
    }
    
    public String getOldName() {
        return this.oldName;
    }
    
    public void setNewName(final String newName) {
        this.newName = newName;
    }
    
    public static HandlerList getHandlerList() {
        return NPCRenameEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
