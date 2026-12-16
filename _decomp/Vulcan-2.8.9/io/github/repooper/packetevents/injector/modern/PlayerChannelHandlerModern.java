// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.injector.modern;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.netty.util.concurrent.Future;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelPromise;
import io.github.repooper.packetevents.processor.PacketProcessorInternal$PacketData;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.PacketEvents;
import io.netty.channel.ChannelHandlerContext;
import org.bukkit.entity.Player;
import io.netty.channel.ChannelHandler$Sharable;
import io.netty.channel.ChannelDuplexHandler;

@ChannelHandler$Sharable
public class PlayerChannelHandlerModern extends ChannelDuplexHandler
{
    public volatile Player player;
    private static String Vulcan_a;
    private static final long a;
    
    public void channelRead(final ChannelHandlerContext channelHandlerContext, final Object o) {
        final long n = PlayerChannelHandlerModern.a ^ 0x424FA20838BCL;
        final long l = n ^ 0x155EC6556725L;
        final long i = n ^ 0x288A2A2B6DB1L;
        final String vulcan_v = Vulcan_v();
        final PacketProcessorInternal$PacketData vulcan_s = PacketEvents.Vulcan_g().Vulcan_b().Vulcan_s(new Object[] { this.player, channelHandlerContext.channel(), o, i });
        final String s = vulcan_v;
        Label_0172: {
            Label_0101: {
                try {
                    if (s == null) {
                        break Label_0101;
                    }
                    final PacketProcessorInternal$PacketData packetProcessorInternal$PacketData = vulcan_s;
                    final Object o2 = packetProcessorInternal$PacketData.packet;
                    if (o2 != null) {
                        break Label_0101;
                    }
                    break Label_0172;
                }
                catch (final Exception ex) {
                    throw a(ex);
                }
                try {
                    final PacketProcessorInternal$PacketData packetProcessorInternal$PacketData = vulcan_s;
                    final Object o2 = packetProcessorInternal$PacketData.packet;
                    if (o2 == null) {
                        break Label_0172;
                    }
                    super.channelRead(channelHandlerContext, vulcan_s.packet);
                }
                catch (final Exception ex2) {
                    throw a(ex2);
                }
            }
            PacketEvents.Vulcan_g().Vulcan_b().Vulcan_r(new Object[] { this.player, channelHandlerContext.channel(), vulcan_s.packet, l });
        }
        if (s == null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    public void write(final ChannelHandlerContext channelHandlerContext, final Object o, final ChannelPromise channelPromise) {
        final long n = PlayerChannelHandlerModern.a ^ 0x63F8AACAB39L;
        final long l = n ^ 0x493E4DAD330CL;
        final long i = n ^ 0x1A56A35E0C72L;
        final String vulcan_v = Vulcan_v();
        Label_0065: {
            Label_0050: {
                try {
                    if (vulcan_v == null) {
                        return;
                    }
                    final Object o2 = o;
                    final boolean b = o2 instanceof ByteBuf;
                    if (b) {
                        break Label_0050;
                    }
                    break Label_0065;
                }
                catch (final Exception ex) {
                    throw a(ex);
                }
                try {
                    final Object o2 = o;
                    final boolean b = o2 instanceof ByteBuf;
                    if (!b) {
                        break Label_0065;
                    }
                    super.write(channelHandlerContext, o, channelPromise);
                }
                catch (final Exception ex2) {
                    throw a(ex2);
                }
            }
            return;
        }
        final PacketProcessorInternal$PacketData vulcan_F = PacketEvents.Vulcan_g().Vulcan_b().Vulcan_F(new Object[] { this.player, channelHandlerContext.channel(), o, l });
        Label_0163: {
            Label_0137: {
                Runnable runnable;
                try {
                    final Object o3;
                    runnable = (Runnable)(o3 = vulcan_F.postAction);
                    if (vulcan_v == null) {
                        break Label_0163;
                    }
                    if (runnable != null) {
                        break Label_0137;
                    }
                    break Label_0137;
                }
                catch (final Exception ex3) {
                    throw a(ex3);
                }
                try {
                    if (runnable != null) {
                        channelPromise.addListener(PlayerChannelHandlerModern::lambda$write$0);
                    }
                }
                catch (final Exception ex4) {
                    throw a(ex4);
                }
            }
            Object o3 = vulcan_F.packet;
            try {
                if (o3 != null) {
                    super.write(channelHandlerContext, vulcan_F.packet, channelPromise);
                    PacketEvents.Vulcan_g().Vulcan_b().Vulcan_a(new Object[] { this.player, channelHandlerContext.channel(), vulcan_F.packet, i });
                }
            }
            catch (final Exception ex5) {
                throw a(ex5);
            }
        }
        try {
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_b("l2IOj");
            }
        }
        catch (final Exception ex6) {
            throw a(ex6);
        }
    }
    
    private static void lambda$write$0(final PacketProcessorInternal$PacketData packetProcessorInternal$PacketData, final Future future) {
        packetProcessorInternal$PacketData.postAction.run();
    }
    
    public static void Vulcan_b(final String vulcan_a) {
        PlayerChannelHandlerModern.Vulcan_a = vulcan_a;
    }
    
    public static String Vulcan_v() {
        return PlayerChannelHandlerModern.Vulcan_a;
    }
    
    static {
        a = me.frep.vulcan.spigot.Vulcan_a.a(-7581388921210821066L, -4109680230868994252L, MethodHandles.lookup().lookupClass()).a(35893161657947L);
        if (Vulcan_v() == null) {
            Vulcan_b("BlWSCb");
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
