// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.trait;

import java.util.Collection;
import net.citizensnpcs.api.npc.NPC;

public interface TraitFactory
{
    void addDefaultTraits(final NPC p0);
    
    void deregisterTrait(final TraitInfo p0);
    
    Collection<TraitInfo> getRegisteredTraits();
    
     <T extends Trait> T getTrait(final Class<T> p0);
    
     <T extends Trait> T getTrait(final String p0);
    
    Class<? extends Trait> getTraitClass(final String p0);
    
    void registerTrait(final TraitInfo p0);
}
