// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.network.clientbound.entity;

import org.by1337.blib.BLib;
import org.by1337.blib.world.entity.PacketEntity;
import org.by1337.blib.network.Packet;

@Deprecated(forRemoval = true)
public interface PacketSetEntityData extends Packet
{
    default PacketSetEntityData newInstance(final PacketEntity entity) {
        return BLib.getPacketFactory().createPacketSetEntityData(entity);
    }
    
    int getId();
    
    void setId(final int p0);
}
