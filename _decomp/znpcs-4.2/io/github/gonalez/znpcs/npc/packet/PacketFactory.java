// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.packet;

import io.github.gonalez.znpcs.utility.Utils;
import java.util.function.Function;
import java.util.Comparator;
import com.google.common.collect.ImmutableSet;

public final class PacketFactory
{
    public static final ImmutableSet<Packet> ALL;
    public static final Packet PACKET_FOR_CURRENT_VERSION;
    
    public static Packet findPacketForVersion(final int version) {
        return PacketFactory.ALL.stream().filter(packet -> version >= packet.version()).max(Comparator.comparing((Function<? super Packet, ? extends Comparable>)Packet::version)).orElseThrow(() -> new IllegalArgumentException("No packet instance found for version: " + version));
    }
    
    static {
        ALL = ImmutableSet.of((Object)new PacketV8(), (Object)new PacketV9(), (Object)new PacketV16(), (Object)new PacketV17(), (Object)new PacketV18(), (Object)new PacketV19(), (Object[])new Packet[0]);
        PACKET_FOR_CURRENT_VERSION = findPacketForVersion(Utils.BUKKIT_VERSION);
    }
}
