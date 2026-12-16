// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.protocol;

import java.util.Iterator;
import com.comphenix.protocol.events.PacketContainer;
import org.bukkit.entity.Player;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.events.ListenerPriority;
import me.lucko.helper.event.functional.protocol.ProtocolSubscriptionBuilder;
import javax.annotation.Nonnull;
import com.comphenix.protocol.PacketType;

public final class Protocol
{
    @Nonnull
    public static ProtocolSubscriptionBuilder subscribe(@Nonnull final PacketType... packets) {
        return ProtocolSubscriptionBuilder.newBuilder(packets);
    }
    
    @Nonnull
    public static ProtocolSubscriptionBuilder subscribe(@Nonnull final ListenerPriority priority, @Nonnull final PacketType... packets) {
        return ProtocolSubscriptionBuilder.newBuilder(priority, packets);
    }
    
    @Nonnull
    public static ProtocolManager manager() {
        return ProtocolLibrary.getProtocolManager();
    }
    
    public static void sendPacket(@Nonnull final Player player, @Nonnull final PacketContainer packet) {
        manager().sendServerPacket(player, packet);
    }
    
    public static void broadcastPacket(@Nonnull final PacketContainer packet) {
        manager().broadcastServerPacket(packet);
    }
    
    public static void broadcastPacket(@Nonnull final Iterable<Player> players, @Nonnull final PacketContainer packet) {
        for (final Player player : players) {
            sendPacket(player, packet);
        }
    }
}
