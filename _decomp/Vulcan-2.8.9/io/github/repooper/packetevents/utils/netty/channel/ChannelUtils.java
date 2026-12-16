// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.netty.channel;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.PacketEvents;
import java.net.InetSocketAddress;
import me.frep.vulcan.spigot.check.AbstractCheck;

public final class ChannelUtils
{
    private static AbstractCheck[] Vulcan_i;
    private static final long a;
    
    public static InetSocketAddress Vulcan__(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final long n2;
        final long n = n2 = (ChannelUtils.a ^ longValue);
        final long l = n2 ^ 0x2B1FF701ED0AL;
        final long i = n2 ^ 0x652C7B98440EL;
        final AbstractCheck[] vulcan_j = Vulcan_j();
        try {
            if (o == null) {
                return null;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        Object vulcan_G = null;
        Object[] array4 = null;
        Object[] array3 = null;
        Label_0138: {
            Label_0123: {
                Label_0093: {
                    ServerVersion serverVersion;
                    try {
                        serverVersion = (ServerVersion)(vulcan_G = PacketEvents.Vulcan_g().Vulcan_m().Vulcan_G(new Object[0]));
                        final Object[] array2 = array3 = (array4 = vulcan_j);
                        if (n <= 0L) {
                            break Label_0138;
                        }
                        if (array2 != null) {
                            break Label_0123;
                        }
                        final ServerVersion serverVersion2 = ServerVersion.v_1_7_10;
                        if (serverVersion == serverVersion2) {
                            break Label_0093;
                        }
                        break Label_0093;
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                    try {
                        final ServerVersion serverVersion2 = ServerVersion.v_1_7_10;
                        if (serverVersion == serverVersion2) {
                            return ChannelUtils7.Vulcan_o(new Object[] { i, o });
                        }
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                vulcan_G = o;
            }
            (array3 = (array4 = new Object[2]))[1] = l;
        }
        array3[0] = vulcan_G;
        return ChannelUtils8.Vulcan_S(array4);
    }
    
    public static void Vulcan_O(final AbstractCheck[] vulcan_i) {
        ChannelUtils.Vulcan_i = vulcan_i;
    }
    
    public static AbstractCheck[] Vulcan_j() {
        return ChannelUtils.Vulcan_i;
    }
    
    static {
        a = Vulcan_a.a(5689849480038781811L, -740477148645690680L, MethodHandles.lookup().lookupClass()).a(29050587344104L);
        if (Vulcan_j() != null) {
            Vulcan_O(new AbstractCheck[5]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
