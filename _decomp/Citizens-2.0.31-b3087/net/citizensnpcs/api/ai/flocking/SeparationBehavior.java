// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.flocking;

import java.util.Iterator;
import org.bukkit.util.Vector;
import java.util.Collection;
import net.citizensnpcs.api.npc.NPC;

public class SeparationBehavior implements FlockBehavior
{
    private double separation;
    private final double weight;
    
    public SeparationBehavior(final double weight) {
        this.separation = 0.5;
        this.weight = weight;
    }
    
    public SeparationBehavior(final double weight, final double separation) {
        this.separation = 0.5;
        this.separation = separation;
        this.weight = weight;
    }
    
    @Override
    public Vector getVector(final NPC npc, final Collection<NPC> nearby) {
        Vector steering = new Vector(0, 0, 0);
        final Vector pos = npc.getEntity().getLocation().toVector();
        int count = 0;
        for (final NPC neighbor : nearby) {
            final Vector diff = pos.subtract(neighbor.getEntity().getLocation().toVector()).setY(0);
            final double dist = diff.length();
            if (dist <= this.separation) {
                if (dist == 0.0) {
                    continue;
                }
                steering = steering.add(diff.normalize().multiply(1.0 / (dist * 50.0)));
                ++count;
            }
        }
        count = Math.max(1, count);
        steering = steering.divide(new Vector(count, count, count));
        return steering.setY(0).multiply(this.weight);
    }
}
