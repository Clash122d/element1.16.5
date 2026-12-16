// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.netty.channel;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.netty.channel.Channel;
import java.net.InetSocketAddress;

public final class ChannelUtils8
{
    private static final long a;
    
    public static InetSocketAddress Vulcan_S(final Object[] array) {
        final Object o = array[0];
        final long n = ChannelUtils8.a ^ (long)array[1];
        final AbstractCheck[] vulcan_j = ChannelUtils.Vulcan_j();
        final Channel channel = (Channel)o;
        final AbstractCheck[] array2 = vulcan_j;
        final InetSocketAddress inetSocketAddress = (InetSocketAddress)channel.remoteAddress();
        if (array2 != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return inetSocketAddress;
    }
    
    static {
        a = Vulcan_a.a(9103263807617694009L, -8512317522424802143L, MethodHandles.lookup().lookupClass()).a(200321147510627L);
    }
}
