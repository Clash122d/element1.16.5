// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.flocking;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.Collection;
import java.util.ArrayList;
import net.citizensnpcs.api.npc.NPC;
import java.util.List;

public class GroupNPCFlock implements NPCFlock
{
    private final List<NPC> npcs;
    private final double radius;
    
    public GroupNPCFlock(final Iterable<NPC> npcs, final double radius) {
        this.npcs = new ArrayList<NPC>();
        this.radius = radius;
    }
    
    @Override
    public Collection<NPC> getNearby(final NPC npc) {
        if (this.radius < 0.0) {
            return this.npcs;
        }
        return this.npcs.stream().filter((Predicate<? super Object>)new Predicate<NPC>() {
            @Override
            public boolean test(final NPC input) {
                return input.getStoredLocation().distance(npc.getStoredLocation()) < GroupNPCFlock.this.radius;
            }
        }).collect((Collector<? super Object, ?, Collection<NPC>>)Collectors.toList());
    }
    
    public List<NPC> getNPCs() {
        return this.npcs;
    }
    
    public static GroupNPCFlock create(final Iterable<NPC> npcs) {
        return new GroupNPCFlock(npcs, -1.0);
    }
    
    public static GroupNPCFlock createWithRadius(final Iterable<NPC> npcs, final double radius) {
        return new GroupNPCFlock(npcs, radius);
    }
}
