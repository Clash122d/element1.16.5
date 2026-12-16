// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;

public abstract class NPCEvent extends CitizensEvent
{
    final NPC npc;
    
    protected NPCEvent(final NPC npc) {
        this.npc = npc;
    }
    
    public NPC getNPC() {
        return this.npc;
    }
}
