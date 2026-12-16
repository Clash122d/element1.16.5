// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.v1_16_5.network.factory;

import org.by1337.blib.nms.v1_16_5.network.clientbound.PacketSetEquipmentImpl165;
import org.by1337.blib.network.clientbound.entity.PacketSetEquipment;
import org.bukkit.inventory.ItemStack;
import org.by1337.blib.world.entity.BEquipmentSlot;
import java.util.Map;
import org.by1337.blib.nms.v1_16_5.network.clientbound.TeleportEntityPacketImp165;
import org.by1337.blib.network.clientbound.entity.TeleportEntityPacket;
import org.by1337.blib.nms.v1_16_5.network.clientbound.PacketSetEntityDataImpl165;
import org.by1337.blib.network.clientbound.entity.PacketSetEntityData;
import org.by1337.blib.nms.v1_16_5.network.clientbound.PacketRemoveEntityImpl165;
import org.by1337.blib.network.clientbound.entity.PacketRemoveEntity;
import org.by1337.blib.nms.v1_16_5.network.clientbound.PacketAddEntityImpl165;
import org.by1337.blib.network.clientbound.entity.PacketAddEntity;
import org.by1337.blib.world.entity.PacketEntity;
import org.by1337.blib.factory.PacketFactory;

public class PacketFactoryImpl165 implements PacketFactory
{
    @Override
    public PacketAddEntity createPacketAddEntity(final PacketEntity packetEntity) {
        return new PacketAddEntityImpl165(packetEntity);
    }
    
    @Override
    public PacketRemoveEntity createPacketRemoveEntity(final PacketEntity entity) {
        return new PacketRemoveEntityImpl165(entity);
    }
    
    @Override
    public PacketRemoveEntity createPacketRemoveEntity(final int... ids) {
        return new PacketRemoveEntityImpl165(ids);
    }
    
    @Override
    public PacketSetEntityData createPacketSetEntityData(final PacketEntity packetEntity) {
        return new PacketSetEntityDataImpl165(packetEntity);
    }
    
    @Override
    public TeleportEntityPacket createTeleportEntityPacket(final PacketEntity entity) {
        return new TeleportEntityPacketImp165(entity);
    }
    
    @Override
    public TeleportEntityPacket createTeleportEntityPacket(final int id, final double x, final double y, final double z, final float pitch, final float yaw, final boolean onGround) {
        return new TeleportEntityPacketImp165(id, x, y, z, pitch, yaw, onGround);
    }
    
    @Override
    public PacketSetEquipment createPacketSetEquipment(final int entityId, final Map<BEquipmentSlot, ItemStack> slots) {
        return new PacketSetEquipmentImpl165(entityId, slots);
    }
}
