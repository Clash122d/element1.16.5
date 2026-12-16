// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.event.eventtypes;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.reflection.ClassUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packettype.PacketType;
import io.github.repooper.packetevents.utils.netty.channel.ChannelUtils;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.net.InetSocketAddress;
import io.github.repooper.packetevents.event.PacketEvent;

public abstract class NMSPacketEvent extends PacketEvent implements CallableEvent
{
    private final Object channel;
    private final InetSocketAddress socketAddress;
    private final byte packetID;
    protected NMSPacket packet;
    private static int Vulcan_K;
    private static final long a;
    
    public NMSPacketEvent(final Object channel, final NMSPacket packet) {
        final long l = NMSPacketEvent.a ^ 0xA04DDEBA2DAL ^ 0xCE99E99629AL;
        final int vulcan_V = Vulcan_V();
        this.channel = channel;
        this.socketAddress = ChannelUtils.Vulcan__(new Object[] { l, channel });
        final int n = vulcan_V;
        this.packet = packet;
        this.packetID = PacketType.packetIDMap.getOrDefault(packet.Vulcan_y(new Object[0]).getClass(), -128);
        if (n == 0) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    public final InetSocketAddress Vulcan_c(final Object[] array) {
        return this.socketAddress;
    }
    
    public Object Vulcan_o(final Object[] array) {
        return this.channel;
    }
    
    @Deprecated
    public final String Vulcan_c(final Object[] array) {
        return ClassUtil.Vulcan_W(new Object[] { this.packet.Vulcan_y(new Object[0]).getClass() });
    }
    
    public final NMSPacket Vulcan_K(final Object[] array) {
        return this.packet;
    }
    
    public final void Vulcan_n(final Object[] array) {
        this.packet = (NMSPacket)array[0];
    }
    
    public byte Vulcan_p(final Object[] array) {
        return this.packetID;
    }
    
    @Override
    public boolean Vulcan_c(final Object[] array) {
        return true;
    }
    
    public static void Vulcan_I(final int vulcan_K) {
        NMSPacketEvent.Vulcan_K = vulcan_K;
    }
    
    public static int Vulcan_h() {
        return NMSPacketEvent.Vulcan_K;
    }
    
    public static int Vulcan_V() {
        final int vulcan_h = Vulcan_h();
        try {
            if (vulcan_h == 0) {
                return 84;
            }
        }
        catch (final RuntimeException ex) {
            throw b(ex);
        }
        return 0;
    }
    
    static {
        a = Vulcan_a.a(-7104921203677028100L, 2974386215271324487L, MethodHandles.lookup().lookupClass()).a(29975960998730L);
        if (Vulcan_V() == 0) {
            Vulcan_I(63);
        }
    }
    
    private static RuntimeException b(final RuntimeException ex) {
        return ex;
    }
}
