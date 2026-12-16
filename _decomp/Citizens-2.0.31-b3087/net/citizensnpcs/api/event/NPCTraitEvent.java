// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.trait.Trait;

public abstract class NPCTraitEvent extends NPCEvent
{
    private final Trait trait;
    
    protected NPCTraitEvent(final NPC npc, final Trait trait) {
        super(npc);
        this.trait = trait;
    }
    
    public Trait getTrait() {
        return this.trait;
    }
}
