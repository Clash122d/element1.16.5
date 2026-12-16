// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.flocking;

import java.util.Iterator;
import org.bukkit.util.Vector;
import java.util.Collection;
import com.google.common.collect.Collections2;
import java.util.Arrays;
import net.citizensnpcs.api.npc.NPC;
import java.util.List;

public class Flocker implements Runnable
{
    private final List<FlockBehavior> behaviors;
    private final NPCFlock flock;
    private double maxForce;
    private final NPC npc;
    public static double HIGH_INFLUENCE;
    public static double LOW_INFLUENCE;
    
    public Flocker(final NPC npc, final NPCFlock flock, final FlockBehavior... behaviors) {
        this.maxForce = 1.5;
        this.npc = npc;
        this.flock = flock;
        this.behaviors = Arrays.asList(behaviors);
    }
    
    @Override
    public void run() {
        final Collection<NPC> nearby = Collections2.filter((Collection)this.flock.getNearby(this.npc), npc -> npc.isSpawned());
        if (nearby.isEmpty()) {
            return;
        }
        Vector base = new Vector(0, 0, 0);
        for (final FlockBehavior behavior : this.behaviors) {
            base.add(behavior.getVector(this.npc, nearby));
        }
        base = clip(this.maxForce, base);
        this.npc.getEntity().setVelocity(this.npc.getEntity().getVelocity().add(base));
    }
    
    public void setMaxForce(final double maxForce) {
        if (maxForce == 0.0) {
            throw new IllegalArgumentException();
        }
        this.maxForce = maxForce;
    }
    
    private static Vector clip(final double max, final Vector vector) {
        if (vector.length() > max) {
            return vector.normalize().multiply(max);
        }
        return vector;
    }
    
    static {
        Flocker.HIGH_INFLUENCE = 0.05;
        Flocker.LOW_INFLUENCE = 0.005;
    }
}
