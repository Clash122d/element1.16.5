// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.injector.legacy;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import net.minecraft.util.io.netty.util.concurrent.Future;
import net.minecraft.util.io.netty.buffer.ByteBuf;
import net.minecraft.util.io.netty.channel.ChannelPromise;
import io.github.repooper.packetevents.processor.PacketProcessorInternal$PacketData;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.PacketEvents;
import net.minecraft.util.io.netty.channel.ChannelHandlerContext;
import org.bukkit.entity.Player;
import net.minecraft.util.io.netty.channel.ChannelHandler$Sharable;
import net.minecraft.util.io.netty.channel.ChannelDuplexHandler;

@ChannelHandler$Sharable
public class PlayerChannelHandlerLegacy extends ChannelDuplexHandler
{
    public volatile Player player;
    private static String Vulcan_l;
    private static final long a;
    
    public void channelRead(final ChannelHandlerContext channelHandlerContext, final Object o) {
        final long n = PlayerChannelHandlerLegacy.a ^ 0x7BD63933FA46L;
        final long l = n ^ 0x41987329C13EL;
        final long i = n ^ 0x7C4C9F57CBAAL;
        final String vulcan_e = Vulcan_e();
        final PacketProcessorInternal$PacketData vulcan_s = PacketEvents.Vulcan_g().Vulcan_b().Vulcan_s(new Object[] { this.player, channelHandlerContext.channel(), o, i });
        final String s = vulcan_e;
        Label_0172: {
            Label_0101: {
                try {
                    if (s != null) {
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
        if (s != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    public void write(final ChannelHandlerContext channelHandlerContext, final Object o, final ChannelPromise channelPromise) {
        final long n = PlayerChannelHandlerLegacy.a ^ 0x20CB1E0FE91L;
        final long l = n ^ 0x205258A60245L;
        final long i = n ^ 0x733AB6553D3BL;
        final String vulcan_e = Vulcan_e();
        Label_0065: {
            Label_0050: {
                try {
                    if (vulcan_e != null) {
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
                    if (vulcan_e != null) {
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
                        channelPromise.addListener(PlayerChannelHandlerLegacy::lambda$write$0);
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
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_A("ZEvUzc");
            }
        }
        catch (final Exception ex6) {
            throw a(ex6);
        }
    }
    
    private static void lambda$write$0(final PacketProcessorInternal$PacketData packetProcessorInternal$PacketData, final Future future) {
        packetProcessorInternal$PacketData.postAction.run();
    }
    
    public static void Vulcan_A(final String vulcan_l) {
        PlayerChannelHandlerLegacy.Vulcan_l = vulcan_l;
    }
    
    public static String Vulcan_e() {
        return PlayerChannelHandlerLegacy.Vulcan_l;
    }
    
    static {
        a = Vulcan_a.a(2464019666261976178L, 7617207689897907537L, MethodHandles.lookup().lookupClass()).a(118524301926206L);
        if (Vulcan_e() != null) {
            Vulcan_A("bHDn8");
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
