// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.event.impl;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.event.PacketListenerAbstract;
import io.github.repooper.packetevents.utils.player.ClientVersion;
import io.github.repooper.packetevents.utils.netty.channel.ChannelUtils;
import java.net.InetSocketAddress;
import io.github.repooper.packetevents.PacketEvents;
import ac.vulcan.anticheat.Vulcan_sl;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.entity.Player;
import io.github.repooper.packetevents.event.eventtypes.PlayerEvent;
import io.github.repooper.packetevents.event.PacketEvent;

public class PostPlayerInjectEvent extends PacketEvent implements PlayerEvent
{
    private final Player player;
    private final boolean async;
    private static int Vulcan_J;
    private static final long a;
    
    public PostPlayerInjectEvent(final Player player, final boolean async) {
        final long n = PostPlayerInjectEvent.a ^ 0x3D5B75372A44L;
        final int vulcan_f = Vulcan_f();
        this.player = player;
        int n2 = vulcan_f;
        try {
            this.async = async;
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_O(++n2);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    @Vulcan_sl
    @Override
    public Player Vulcan_K(final Object[] array) {
        return this.player;
    }
    
    @Vulcan_sl
    public Object Vulcan_B(final Object[] array) {
        return PacketEvents.Vulcan_g().Vulcan_R().Vulcan_L(new Object[] { PostPlayerInjectEvent.a ^ (long)array[0] ^ 0x51B47493F64BL, this.player });
    }
    
    @Vulcan_sl
    public InetSocketAddress Vulcan_Q(final Object[] array) {
        final long n = PostPlayerInjectEvent.a ^ (long)array[0];
        return ChannelUtils.Vulcan__(new Object[] { n ^ 0x1269A05A318BL, this.Vulcan_B(new Object[] { n ^ 0x81138149B7AL }) });
    }
    
    @Vulcan_sl
    public ClientVersion Vulcan_w(final Object[] array) {
        return PacketEvents.Vulcan_g().Vulcan_R().Vulcan_w(this.player, PostPlayerInjectEvent.a ^ (long)array[0] ^ 0x6A2E756F128EL);
    }
    
    public boolean Vulcan_B(final Object[] array) {
        return this.async;
    }
    
    @Override
    public void Vulcan_K(final Object[] array) {
        final PacketListenerAbstract packetListenerAbstract = (PacketListenerAbstract)array[0];
        ((Long)array[1]).longValue();
        packetListenerAbstract.Vulcan_c(this);
    }
    
    @Override
    public boolean Vulcan_c(final Object[] array) {
        return true;
    }
    
    public static void Vulcan_O(final int vulcan_J) {
        PostPlayerInjectEvent.Vulcan_J = vulcan_J;
    }
    
    public static int Vulcan_g() {
        return PostPlayerInjectEvent.Vulcan_J;
    }
    
    public static int Vulcan_f() {
        final int vulcan_g = Vulcan_g();
        try {
            if (vulcan_g == 0) {
                return 125;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        a = Vulcan_a.a(-682792746978277792L, 7487771773170479814L, MethodHandles.lookup().lookupClass()).a(90467826896956L);
        if (Vulcan_f() == 0) {
            Vulcan_O(58);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
