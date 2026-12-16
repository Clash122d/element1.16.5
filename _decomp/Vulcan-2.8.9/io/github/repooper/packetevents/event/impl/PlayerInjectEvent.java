// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.event.impl;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.event.PacketListenerAbstract;
import ac.vulcan.anticheat.Vulcan_Qh;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.netty.channel.ChannelUtils;
import io.github.repooper.packetevents.PacketEvents;
import java.net.InetSocketAddress;
import org.bukkit.entity.Player;
import io.github.repooper.packetevents.event.eventtypes.PlayerEvent;
import io.github.repooper.packetevents.event.eventtypes.CancellableEvent;
import io.github.repooper.packetevents.event.PacketEvent;

public final class PlayerInjectEvent extends PacketEvent implements CancellableEvent, PlayerEvent
{
    private final Player player;
    private final InetSocketAddress address;
    private boolean cancelled;
    private static final long a;
    
    public PlayerInjectEvent(final Player player) {
        final long n = PlayerInjectEvent.a ^ 0x458F2B60354CL;
        final long l = n ^ 0x4464AA751744L;
        final long i = n ^ 0x72956F85A56AL;
        final int vulcan_g = PostPlayerInjectEvent.Vulcan_g();
        this.player = player;
        final int n2 = vulcan_g;
        this.address = ChannelUtils.Vulcan__(new Object[] { l, PacketEvents.Vulcan_g().Vulcan_R().Vulcan_L(new Object[] { i, player }) });
        if (n2 != 0) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    @Override
    public boolean Vulcan_D(final Object[] array) {
        return this.cancelled;
    }
    
    @Override
    public void Vulcan_H(final Object[] array) {
        this.cancelled = (boolean)array[0];
    }
    
    @Vulcan_Qh
    @Override
    public Player Vulcan_K(final Object[] array) {
        return this.player;
    }
    
    @Vulcan_Qh
    public InetSocketAddress Vulcan_v(final Object[] array) {
        return this.address;
    }
    
    @Deprecated
    public boolean Vulcan_s(final Object[] array) {
        return false;
    }
    
    @Override
    public void Vulcan_K(final Object[] array) {
        final PacketListenerAbstract packetListenerAbstract = (PacketListenerAbstract)array[0];
        ((Long)array[1]).longValue();
        packetListenerAbstract.Vulcan_n(new Object[] { this });
    }
    
    @Override
    public boolean Vulcan_c(final Object[] array) {
        return true;
    }
    
    static {
        a = Vulcan_a.a(-3925059744762476711L, 5184345185162299014L, MethodHandles.lookup().lookupClass()).a(224148376867824L);
    }
}
