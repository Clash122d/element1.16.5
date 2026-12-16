// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.util;

import net.citizensnpcs.api.util.Messaging;
import com.google.common.base.Joiner;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.entity.Entity;
import net.citizensnpcs.npc.ai.NPCHolder;

public interface ForwardingNPCHolder extends NPCHolder, Entity
{
    default NPC getNPC() {
        final net.minecraft.world.entity.Entity handle = NMSImpl.getHandle((Entity)this);
        if (!(handle instanceof NPCHolder)) {
            Messaging.idebug(() -> Joiner.on(' ').join((Object)"ForwardingNPCHolder with an improper bukkit entity", (Object)this, new Object[] { handle }));
            return null;
        }
        return ((NPCHolder)handle).getNPC();
    }
}
