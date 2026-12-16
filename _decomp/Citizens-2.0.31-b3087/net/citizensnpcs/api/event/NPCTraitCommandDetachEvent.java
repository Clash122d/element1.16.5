// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import net.citizensnpcs.api.trait.Trait;
import org.bukkit.command.CommandSender;

public class NPCTraitCommandDetachEvent extends NPCEvent
{
    private final CommandSender sender;
    private final Class<? extends Trait> traitClass;
    private static final HandlerList handlers;
    
    public NPCTraitCommandDetachEvent(final NPC npc, final Class<? extends Trait> traitClass, final CommandSender sender) {
        super(npc);
        this.traitClass = traitClass;
        this.sender = sender;
    }
    
    public CommandSender getCommandSender() {
        return this.sender;
    }
    
    public HandlerList getHandlers() {
        return NPCTraitCommandDetachEvent.handlers;
    }
    
    public Class<? extends Trait> getTraitClass() {
        return this.traitClass;
    }
    
    public static HandlerList getHandlerList() {
        return NPCTraitCommandDetachEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
