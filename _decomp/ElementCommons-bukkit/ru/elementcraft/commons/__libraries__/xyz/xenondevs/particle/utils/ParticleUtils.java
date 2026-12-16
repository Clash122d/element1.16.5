// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleBuilder;
import org.bukkit.Bukkit;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleConstants;
import org.bukkit.entity.Player;
import java.util.Collection;

public final class ParticleUtils
{
    public static void sendBulk(final Collection<Object> packets, final Player player) {
        final Object connection = ReflectionUtils.PLAYER_CONNECTION_CACHE.getConnection(player);
        for (final Object packet : packets) {
            try {
                ParticleConstants.PLAYER_CONNECTION_SEND_PACKET_METHOD.invoke(connection, packet);
            }
            catch (final Exception ex) {}
        }
    }
    
    public static void sendBulk(final Collection<Object> packets, final Collection<Player> players) {
        for (final Player player : players) {
            sendBulk(packets, player);
        }
    }
    
    public static void sendBulk(final Collection<Object> packets) {
        for (final Player player : Bukkit.getOnlinePlayers()) {
            sendBulk(packets, player);
        }
    }
    
    public static void sendBulkBuilders(final Collection<ParticleBuilder> builders, final Player player) {
        sendBulk((Collection<Object>)builders.stream().map((Function<? super ParticleBuilder, ?>)ParticleBuilder::toPacket).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), player);
    }
    
    public static void sendBulkBuilders(final Collection<ParticleBuilder> builders, final Collection<Player> players) {
        final List<Object> packets = builders.stream().map((Function<? super ParticleBuilder, ?>)ParticleBuilder::toPacket).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList());
        for (final Player player : players) {
            sendBulk(packets, player);
        }
    }
    
    public static void sendBulkBuilders(final Collection<ParticleBuilder> builders) {
        final List<Object> packets = builders.stream().map((Function<? super ParticleBuilder, ?>)ParticleBuilder::toPacket).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList());
        for (final Player player : Bukkit.getOnlinePlayers()) {
            sendBulk(packets, player);
        }
    }
}
