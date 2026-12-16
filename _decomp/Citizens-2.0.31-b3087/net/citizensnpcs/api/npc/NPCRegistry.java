// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.npc;

import org.bukkit.entity.Entity;
import net.citizensnpcs.api.event.DespawnReason;
import org.bukkit.inventory.ItemStack;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;

public interface NPCRegistry extends Iterable<NPC>
{
    NPC createNPC(final EntityType p0, final String p1);
    
    NPC createNPC(final EntityType p0, final String p1, final Location p2);
    
    NPC createNPC(final EntityType p0, final UUID p1, final int p2, final String p3);
    
    NPC createNPCUsingItem(final EntityType p0, final String p1, final ItemStack p2);
    
    void deregister(final NPC p0);
    
    void deregisterAll();
    
    void despawnNPCs(final DespawnReason p0);
    
    NPC getById(final int p0);
    
    NPC getByUniqueId(final UUID p0);
    
    NPC getByUniqueIdGlobal(final UUID p0);
    
    String getName();
    
    NPC getNPC(final Entity p0);
    
    boolean isNPC(final Entity p0);
    
    void saveToStore();
    
    Iterable<NPC> sorted();
}
