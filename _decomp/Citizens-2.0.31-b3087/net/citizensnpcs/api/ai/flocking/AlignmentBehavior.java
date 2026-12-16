// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.flocking;

import java.util.Iterator;
import org.bukkit.util.Vector;
import java.util.Collection;
import net.citizensnpcs.api.npc.NPC;

public class AlignmentBehavior implements FlockBehavior
{
    private final double weight;
    
    public AlignmentBehavior(final double weight) {
        this.weight = weight;
    }
    
    @Override
    public Vector getVector(final NPC npc, final Collection<NPC> nearby) {
        Vector velocities = new Vector(0, 0, 0);
        for (final NPC neighbor : nearby) {
            velocities = velocities.add(neighbor.getEntity().getVelocity());
        }
        final Vector desired = velocities.multiply(1.0 / nearby.size());
        return desired.subtract(npc.getEntity().getVelocity()).multiply(this.weight);
    }
}
