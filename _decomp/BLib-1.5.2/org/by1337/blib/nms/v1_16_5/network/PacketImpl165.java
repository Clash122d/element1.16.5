// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.v1_16_5.network;

import org.bukkit.entity.Entity;
import org.by1337.blib.world.BLocation;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.by1337.blib.network.Packet;

public abstract class PacketImpl165 implements Packet
{
    @Override
    public void send(@NotNull final Player player) {
        ((CraftPlayer)player).getHandle().playerConnection.sendPacket((net.minecraft.server.v1_16_R3.Packet)this.create());
    }
    
    @Override
    public void sendAll() {
        Bukkit.getOnlinePlayers().forEach(this::send);
    }
    
    @Override
    public void sendNearby(@NotNull final BLocation location, final int radius) {
        location.getLocation().getWorld().getNearbyEntities(location.getLocation(), (double)radius, (double)radius, (double)radius).stream().filter(entity -> entity instanceof CraftPlayer).map(entity -> (Player)entity).forEach(this::send);
    }
    
    protected abstract net.minecraft.server.v1_16_R3.Packet<?> create();
}
