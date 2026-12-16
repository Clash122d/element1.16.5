// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.injector.modern.early;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelHandler;
import io.github.repooper.packetevents.PacketEvents;
import io.github.repooper.packetevents.injector.modern.PlayerChannelHandlerModern;
import io.github.repooper.packetevents.utils.reflection.ClassUtil;
import io.netty.channel.Channel;
import java.lang.reflect.Method;
import io.netty.channel.ChannelInitializer;

public class PEChannelInitializerModern extends ChannelInitializer
{
    private final ChannelInitializer oldChannelInitializer;
    private Method initChannelMethod;
    private static final long a;
    
    public PEChannelInitializerModern(final ChannelInitializer oldChannelInitializer) {
        final long l = PEChannelInitializerModern.a ^ 0x2156D6808E46L ^ 0x2B06D91981DEL;
        this.oldChannelInitializer = oldChannelInitializer;
        this.Vulcan_S(new Object[] { l });
    }
    
    public static void Vulcan_m(final Object[] array) {
        final long longValue = (long)array[0];
        final Channel channel = (Channel)array[1];
        final long n = PEChannelInitializerModern.a ^ longValue;
        final String[] vulcan_Z = EarlyChannelInjectorModern.Vulcan_Z();
        boolean b2 = false;
        Label_0082: {
            boolean b = false;
            Label_0047: {
                Channel channel2;
                try {
                    channel2 = channel;
                    if (vulcan_Z == null) {
                        break Label_0047;
                    }
                    if (channel2 == null) {
                        return;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    b = (b2 = ClassUtil.Vulcan_W(new Object[] { channel2.getClass() }).equals("FakeChannel"));
                    if (vulcan_Z == null) {
                        break Label_0082;
                    }
                    if (!b) {
                        break Label_0082;
                    }
                    return;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (b) {
                    return;
                }
                b2 = ClassUtil.Vulcan_W(new Object[] { channel.getClass() }).equals("SpoofedChannel");
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        if (!b2) {
            final PlayerChannelHandlerModern playerChannelHandlerModern = new PlayerChannelHandlerModern();
            if (channel.pipeline().get("packet_handler") != null) {
                final String vulcan_W = PacketEvents.Vulcan_g().Vulcan_W();
                ChannelPipeline channelPipeline2 = null;
                String s2 = null;
                Label_0196: {
                    Label_0188: {
                        ChannelPipeline channelPipeline;
                        String s;
                        try {
                            channelPipeline = (channelPipeline2 = channel.pipeline());
                            if (n <= 0L) {
                                return;
                            }
                            s = (s2 = vulcan_W);
                            if (vulcan_Z == null) {
                                break Label_0196;
                            }
                            final ChannelHandler channelHandler = channelPipeline.get(s);
                            if (channelHandler != null) {
                                return;
                            }
                            break Label_0188;
                        }
                        catch (final RuntimeException ex4) {
                            throw a(ex4);
                        }
                        try {
                            final ChannelHandler channelHandler = channelPipeline.get(s);
                            if (channelHandler != null) {
                                return;
                            }
                        }
                        catch (final RuntimeException ex5) {
                            throw a(ex5);
                        }
                    }
                    channelPipeline2 = channel.pipeline();
                    s2 = "packet_handler";
                }
                channelPipeline2.addBefore(s2, vulcan_W, (ChannelHandler)playerChannelHandlerModern);
            }
        }
    }
    
    private void Vulcan_S(final Object[] array) {
        this.initChannelMethod = Reflection.Vulcan_N(new Object[] { this.oldChannelInitializer.getClass(), "initChannel", 0, PEChannelInitializerModern.a ^ (long)array[0] ^ 0xA1015C4C646L });
    }
    
    public ChannelInitializer Vulcan_Z(final Object[] array) {
        return this.oldChannelInitializer;
    }
    
    protected void initChannel(final Channel channel) {
        final long l = PEChannelInitializerModern.a ^ 0x5F669EFB2686L ^ 0x284A9F5CCA58L;
        this.initChannelMethod.invoke(this.oldChannelInitializer, channel);
        Vulcan_m(new Object[] { l, channel });
    }
    
    static {
        a = Vulcan_a.a(-2018655023424714863L, -132237484782846398L, MethodHandles.lookup().lookupClass()).a(139292686942620L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
