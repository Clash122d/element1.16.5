// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc;

import org.bukkit.entity.Entity;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;

public interface EntityController
{
    void create(final Location p0, final NPC p1);
    
    void die();
    
    Entity getBukkitEntity();
    
    void remove();
    
    boolean spawn(final Location p0);
}
