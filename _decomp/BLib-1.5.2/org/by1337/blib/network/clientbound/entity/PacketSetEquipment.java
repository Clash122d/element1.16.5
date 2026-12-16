// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.network.clientbound.entity;

import org.by1337.blib.BLib;
import org.bukkit.inventory.ItemStack;
import org.by1337.blib.world.entity.BEquipmentSlot;
import java.util.Map;
import org.by1337.blib.network.Packet;

@Deprecated(forRemoval = true)
public interface PacketSetEquipment extends Packet
{
    default PacketSetEquipment newInstance(final int entityId, final Map<BEquipmentSlot, ItemStack> slots) {
        return BLib.getPacketFactory().createPacketSetEquipment(entityId, slots);
    }
    
    int getEntityId();
    
    void setEntityId(final int p0);
    
    Map<BEquipmentSlot, ItemStack> getSlots();
    
    void setSlots(final Map<BEquipmentSlot, ItemStack> p0);
}
