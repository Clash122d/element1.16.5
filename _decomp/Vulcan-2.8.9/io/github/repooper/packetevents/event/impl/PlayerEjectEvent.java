// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.event.impl;

import io.github.repooper.packetevents.event.PacketListenerAbstract;
import ac.vulcan.anticheat.Vulcan_sl;
import org.bukkit.entity.Player;
import io.github.repooper.packetevents.event.eventtypes.PlayerEvent;
import io.github.repooper.packetevents.event.eventtypes.CancellableEvent;
import io.github.repooper.packetevents.event.PacketEvent;

public final class PlayerEjectEvent extends PacketEvent implements CancellableEvent, PlayerEvent
{
    private final Player player;
    private boolean cancelled;
    
    public PlayerEjectEvent(final Player player) {
        this.player = player;
    }
    
    @Override
    public boolean Vulcan_D(final Object[] array) {
        return this.cancelled;
    }
    
    @Override
    public void Vulcan_H(final Object[] array) {
        this.cancelled = (boolean)array[0];
    }
    
    @Vulcan_sl
    @Override
    public Player Vulcan_K(final Object[] array) {
        return this.player;
    }
    
    @Deprecated
    public boolean Vulcan_U(final Object[] array) {
        return false;
    }
    
    @Override
    public void Vulcan_K(final Object[] array) {
        final PacketListenerAbstract packetListenerAbstract = (PacketListenerAbstract)array[0];
        ((Long)array[1]).longValue();
        packetListenerAbstract.Vulcan_a(this);
    }
    
    @Override
    public boolean Vulcan_c(final Object[] array) {
        return true;
    }
}
