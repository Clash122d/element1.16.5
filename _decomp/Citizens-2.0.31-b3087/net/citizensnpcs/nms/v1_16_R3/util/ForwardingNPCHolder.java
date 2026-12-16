// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.util;

import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.entity.Entity;
import net.citizensnpcs.npc.ai.NPCHolder;

public interface ForwardingNPCHolder extends NPCHolder, Entity
{
    default NPC getNPC() {
        final net.minecraft.server.v1_16_R3.Entity handle = NMSImpl.getHandle((Entity)this);
        if (!(handle instanceof NPCHolder)) {
            if (Messaging.isDebugging()) {
                Messaging.debug("ForwardingNPCHolder with an improper bukkit entity", this, handle);
            }
            return null;
        }
        return ((NPCHolder)handle).getNPC();
    }
}
