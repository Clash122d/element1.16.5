// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.packet;

import org.bukkit.Bukkit;
import java.lang.reflect.Method;
import io.github.gonalez.znpcs.cache.CacheRegistry;
import java.lang.reflect.Constructor;
import com.mojang.authlib.GameProfile;

public class PacketV19 extends PacketV18
{
    @Override
    public int version() {
        return 19;
    }
    
    @Override
    public Object getPlayerPacket(final Object nmsWorld, final GameProfile gameProfile) throws ReflectiveOperationException {
        try {
            return CacheRegistry.PLAYER_CONSTRUCTOR_NEW_1.load().newInstance(CacheRegistry.GET_SERVER_METHOD.load().invoke(Bukkit.getServer(), new Object[0]), nmsWorld, gameProfile, null);
        }
        catch (final Throwable e) {
            return CacheRegistry.PLAYER_CONSTRUCTOR_NEW_2.load().newInstance(CacheRegistry.GET_SERVER_METHOD.load().invoke(Bukkit.getServer(), new Object[0]), nmsWorld, gameProfile);
        }
    }
}
