// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.flocking;

import org.bukkit.World;
import java.util.Iterator;
import org.bukkit.util.Vector;
import java.util.Collection;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;

public class CohesionBehavior implements FlockBehavior
{
    private final double weight;
    private static final Location CACHE;
    
    public CohesionBehavior(final double weight) {
        this.weight = weight;
    }
    
    @Override
    public Vector getVector(final NPC npc, final Collection<NPC> nearby) {
        Vector positions = new Vector(0, 0, 0);
        for (final NPC neighbor : nearby) {
            positions = positions.add(neighbor.getEntity().getLocation(CohesionBehavior.CACHE).toVector());
        }
        final Vector center = positions.multiply(1.0 / nearby.size());
        final Vector temp = npc.getEntity().getLocation(CohesionBehavior.CACHE).toVector().subtract(center);
        if (temp.length() == 0.0) {
            return new Vector(0, 0, 0);
        }
        return temp.normalize().multiply(this.weight);
    }
    
    static {
        CACHE = new Location((World)null, 0.0, 0.0, 0.0);
    }
}
