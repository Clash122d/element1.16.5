// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.network.clientbound.entity;

import java.util.UUID;
import org.by1337.blib.BLib;
import org.by1337.blib.world.entity.PacketEntity;
import org.by1337.blib.network.Packet;

@Deprecated(forRemoval = true)
public interface PacketAddEntity extends Packet
{
    default PacketAddEntity newInstance(final PacketEntity entity) {
        return BLib.getPacketFactory().createPacketAddEntity(entity);
    }
    
    int getId();
    
    void setId(final int p0);
    
    UUID getUuid();
    
    void setUuid(final UUID p0);
    
    double getX();
    
    void setX(final double p0);
    
    double getY();
    
    void setY(final double p0);
    
    double getZ();
    
    void setZ(final double p0);
    
    int getXa();
    
    void setXa(final int p0);
    
    int getYa();
    
    void setYa(final int p0);
    
    int getZa();
    
    void setZa(final int p0);
    
    int getPitch();
    
    void setPitch(final int p0);
    
    void setPitch(final float p0);
    
    int getYaw();
    
    void setYaw(final int p0);
    
    void setYaw(final float p0);
    
    int getData();
    
    void setData(final int p0);
    
     <T> T getType();
    
     <T> void setType(final T p0);
}
