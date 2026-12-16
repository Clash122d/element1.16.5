// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.factory;

import org.by1337.blib.network.clientbound.entity.PacketSetEquipment;
import org.bukkit.inventory.ItemStack;
import org.by1337.blib.world.entity.BEquipmentSlot;
import java.util.Map;
import org.by1337.blib.network.clientbound.entity.TeleportEntityPacket;
import org.by1337.blib.network.clientbound.entity.PacketSetEntityData;
import org.by1337.blib.network.clientbound.entity.PacketRemoveEntity;
import org.by1337.blib.network.clientbound.entity.PacketAddEntity;
import org.by1337.blib.world.entity.PacketEntity;

@Deprecated(forRemoval = true)
public interface PacketFactory
{
    PacketAddEntity createPacketAddEntity(final PacketEntity p0);
    
    PacketRemoveEntity createPacketRemoveEntity(final PacketEntity p0);
    
    PacketRemoveEntity createPacketRemoveEntity(final int... p0);
    
    PacketSetEntityData createPacketSetEntityData(final PacketEntity p0);
    
    TeleportEntityPacket createTeleportEntityPacket(final PacketEntity p0);
    
    TeleportEntityPacket createTeleportEntityPacket(final int p0, final double p1, final double p2, final double p3, final float p4, final float p5, final boolean p6);
    
    PacketSetEquipment createPacketSetEquipment(final int p0, final Map<BEquipmentSlot, ItemStack> p1);
}
