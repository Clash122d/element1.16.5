// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.inventory.ItemStack;
import java.util.List;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityDeathEvent;

public class NPCDeathEvent extends NPCEvent
{
    private final EntityDeathEvent event;
    private static final HandlerList handlers;
    
    public NPCDeathEvent(final NPC npc, final EntityDeathEvent event) {
        super(npc);
        this.event = event;
    }
    
    public int getDroppedExp() {
        return this.event.getDroppedExp();
    }
    
    public List<ItemStack> getDrops() {
        return this.event.getDrops();
    }
    
    public EntityDeathEvent getEvent() {
        return this.event;
    }
    
    public HandlerList getHandlers() {
        return NPCDeathEvent.handlers;
    }
    
    public void setDroppedExp(final int exp) {
        this.event.setDroppedExp(exp);
    }
    
    public static HandlerList getHandlerList() {
        return NPCDeathEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
