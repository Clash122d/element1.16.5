// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.netty.channel;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import net.minecraft.util.io.netty.channel.Channel;
import java.net.InetSocketAddress;

public final class ChannelUtils7
{
    private static final long a;
    
    public static InetSocketAddress Vulcan_o(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final long n = ChannelUtils7.a ^ longValue;
        ChannelUtils.Vulcan_j();
        final Channel channel = (Channel)o;
        InetSocketAddress inetSocketAddress;
        try {
            inetSocketAddress = (InetSocketAddress)channel.remoteAddress();
            if (AbstractCheck.Vulcan_K() != 0) {
                ChannelUtils.Vulcan_O(new AbstractCheck[2]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return inetSocketAddress;
    }
    
    static {
        a = Vulcan_a.a(97192390627023172L, 1612899267740862987L, MethodHandles.lookup().lookupClass()).a(232110281012799L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
