// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.common.entity;

import me.filoghost.holographicdisplays.nms.common.PacketGroup;
import org.bukkit.inventory.ItemStack;
import me.filoghost.holographicdisplays.common.PositionCoordinates;

public interface ItemNMSPacketEntity extends NMSPacketEntity
{
    public static final double ITEM_Y_OFFSET = 0.0;
    public static final double ITEM_HEIGHT = 0.7;
    
    PacketGroup newSpawnPackets(final PositionCoordinates p0, final ItemStack p1);
    
    PacketGroup newChangePackets(final ItemStack p0);
}
