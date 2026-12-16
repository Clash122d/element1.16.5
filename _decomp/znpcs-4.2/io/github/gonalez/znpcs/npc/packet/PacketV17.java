// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.packet;

import io.github.gonalez.znpcs.utility.Utils;
import io.github.gonalez.znpcs.npc.NPC;
import org.bukkit.Bukkit;
import java.lang.reflect.Method;
import io.github.gonalez.znpcs.cache.CacheRegistry;
import java.lang.reflect.Constructor;
import com.mojang.authlib.GameProfile;

public class PacketV17 extends PacketV16
{
    @Override
    public int version() {
        return 17;
    }
    
    @Override
    public Object getPlayerPacket(final Object nmsWorld, final GameProfile gameProfile) throws ReflectiveOperationException {
        return CacheRegistry.PLAYER_CONSTRUCTOR_NEW.load().newInstance(CacheRegistry.GET_SERVER_METHOD.load().invoke(Bukkit.getServer(), new Object[0]), nmsWorld, gameProfile);
    }
    
    @Override
    public void updateGlowPacket(final NPC npc, final Object packet) throws ReflectiveOperationException {
        Utils.setValue(packet, "n", CacheRegistry.ENUM_CHAT_FORMAT_FIND.load().invoke(null, npc.getNpcPojo().getGlowName()));
    }
    
    @Override
    public Object getClickType(final Object interactPacket) {
        return "INTERACT";
    }
}
