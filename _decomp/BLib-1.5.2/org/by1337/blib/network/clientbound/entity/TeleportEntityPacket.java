// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.network.clientbound.entity;

import org.by1337.blib.BLib;
import org.by1337.blib.world.entity.PacketEntity;
import org.by1337.blib.network.Packet;

@Deprecated(forRemoval = true)
public interface TeleportEntityPacket extends Packet
{
    default TeleportEntityPacket newInstance(final PacketEntity entity) {
        return BLib.getPacketFactory().createTeleportEntityPacket(entity);
    }
    
    default TeleportEntityPacket newInstance(final int id, final double x, final double y, final double z, final float pitch, final float yaw, final boolean onGround) {
        return BLib.getPacketFactory().createTeleportEntityPacket(id, x, y, z, pitch, yaw, onGround);
    }
    
    int getId();
    
    void setId(final int p0);
    
    double getX();
    
    void setX(final double p0);
    
    double getY();
    
    void setY(final double p0);
    
    double getZ();
    
    void setZ(final double p0);
    
    byte getPitch();
    
    void setPitch(final byte p0);
    
    void setPitch(final float p0);
    
    byte getYaw();
    
    void setYaw(final byte p0);
    
    void setYaw(final float p0);
    
    boolean isOnGround();
    
    void setOnGround(final boolean p0);
}
