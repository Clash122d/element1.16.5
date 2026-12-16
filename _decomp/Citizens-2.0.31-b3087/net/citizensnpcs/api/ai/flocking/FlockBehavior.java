// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.flocking;

import org.bukkit.util.Vector;
import java.util.Collection;
import net.citizensnpcs.api.npc.NPC;

public interface FlockBehavior
{
    Vector getVector(final NPC p0, final Collection<NPC> p1);
}
