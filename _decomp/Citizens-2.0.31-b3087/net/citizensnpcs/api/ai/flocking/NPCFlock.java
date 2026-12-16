// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.flocking;

import java.util.Collection;
import net.citizensnpcs.api.npc.NPC;

public interface NPCFlock
{
    Collection<NPC> getNearby(final NPC p0);
}
