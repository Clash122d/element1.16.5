// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_16_R3;

import net.minecraft.server.v1_16_R3.Packet;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.nms.common.PacketGroup;

abstract class VersionNMSPacket implements PacketGroup
{
    @Override
    public void sendTo(final Player player) {
        ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)this.getRawPacket());
    }
    
    abstract Packet<?> getRawPacket();
}
