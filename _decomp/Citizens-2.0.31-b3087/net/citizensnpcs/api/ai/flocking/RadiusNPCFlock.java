// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.flocking;

import java.util.Iterator;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.entity.Entity;
import com.google.common.collect.Lists;
import net.citizensnpcs.api.npc.NPC;
import java.util.Collection;

public class RadiusNPCFlock implements NPCFlock
{
    private Collection<NPC> cached;
    private int cacheTicks;
    private final int maxCacheTicks;
    private final double radius;
    
    public RadiusNPCFlock(final double radius) {
        this(radius, 30);
    }
    
    public RadiusNPCFlock(final double radius, final int maxCacheTicks) {
        this.cacheTicks = 0;
        this.radius = radius;
        this.maxCacheTicks = maxCacheTicks;
    }
    
    @Override
    public Collection<NPC> getNearby(final NPC npc) {
        if (this.cached != null && this.cacheTicks++ < this.maxCacheTicks) {
            return this.cached;
        }
        this.cached = null;
        this.cacheTicks = 0;
        final Collection<NPC> ret = Lists.newArrayList();
        for (final Entity entity : npc.getEntity().getNearbyEntities(this.radius, this.radius, this.radius)) {
            final NPC npc2 = CitizensAPI.getNPCRegistry().getNPC(entity);
            if (npc2 != null && npc2.getNavigator().isNavigating()) {
                ret.add(npc2);
            }
        }
        if (this.maxCacheTicks <= 0) {
            return ret;
        }
        return this.cached = ret;
    }
}
