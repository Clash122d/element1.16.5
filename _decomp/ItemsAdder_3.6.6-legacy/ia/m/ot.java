// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import com.comphenix.protocol.events.PacketEvent;
import org.bukkit.entity.Player;
import com.google.common.cache.Cache;

public interface oT
{
    public static final Cache<Player, oU> Oe = CacheBuilder.newBuilder().expireAfterWrite(30L, TimeUnit.MINUTES).build();
    
    default void bs(final Player player) {
        oT.Oe.invalidate((Object)player);
    }
    
    default void o(final PacketEvent packetEvent) {
        throw new RuntimeException("Not implemented!");
    }
}
