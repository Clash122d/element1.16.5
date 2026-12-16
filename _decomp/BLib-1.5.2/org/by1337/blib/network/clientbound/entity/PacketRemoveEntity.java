// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.network.clientbound.entity;

import org.by1337.blib.BLib;
import org.by1337.blib.world.entity.PacketEntity;
import org.by1337.blib.network.Packet;

@Deprecated(forRemoval = true)
public interface PacketRemoveEntity extends Packet
{
    default PacketRemoveEntity newInstance(final PacketEntity entity) {
        return BLib.getPacketFactory().createPacketRemoveEntity(entity);
    }
    
    default PacketRemoveEntity newInstance(final int... ids) {
        return BLib.getPacketFactory().createPacketRemoveEntity(ids);
    }
    
    int[] getIds();
    
    void setIds(final int[] p0);
}
