// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.packet;

import io.github.gonalez.znpcs.utility.Utils;
import io.github.gonalez.znpcs.cache.CacheRegistry;
import java.lang.reflect.Method;
import io.github.gonalez.znpcs.npc.NPC;

public class PacketV18 extends PacketV17
{
    @Override
    public int version() {
        return 18;
    }
    
    @Override
    public void updateGlowPacket(final NPC npc, final Object packet) throws ReflectiveOperationException {
        Utils.setValue(packet, "m", CacheRegistry.ENUM_CHAT_FORMAT_FIND.load().invoke(null, npc.getNpcPojo().getGlowName()));
    }
}
