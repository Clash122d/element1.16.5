// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.v1_16_5.network.clientbound;

import java.io.IOException;
import net.minecraft.server.v1_16_R3.PacketDataSerializer;
import io.netty.buffer.Unpooled;
import net.minecraft.server.v1_16_R3.PacketPlayOutEntityTeleport;
import net.minecraft.server.v1_16_R3.Packet;
import org.by1337.blib.world.entity.PacketEntity;
import org.by1337.blib.network.clientbound.entity.TeleportEntityPacket;
import org.by1337.blib.nms.v1_16_5.network.PacketImpl165;

public class TeleportEntityPacketImp165 extends PacketImpl165 implements TeleportEntityPacket
{
    private int id;
    private double x;
    private double y;
    private double z;
    private byte pitch;
    private byte yaw;
    private boolean onGround;
    
    public TeleportEntityPacketImp165(final PacketEntity entity) {
        this.id = entity.getId();
        this.x = entity.getLocation().getX();
        this.y = entity.getLocation().getY();
        this.z = entity.getLocation().getZ();
        this.pitch = (byte)(entity.getLocation().getPitch() * 256.0f / 360.0f);
        this.yaw = (byte)(entity.getLocation().getYaw() * 256.0f / 360.0f);
        this.onGround = true;
    }
    
    public TeleportEntityPacketImp165(final int id, final double x, final double y, final double z, final float pitch, final float yaw, final boolean onGround) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.z = z;
        this.pitch = (byte)(pitch * 256.0f / 360.0f);
        this.yaw = (byte)(yaw * 256.0f / 360.0f);
        this.onGround = onGround;
    }
    
    @Override
    protected net.minecraft.server.v1_16_R3.Packet<?> create() {
        try {
            final PacketPlayOutEntityTeleport packet = new PacketPlayOutEntityTeleport();
            packet.a(this.write(new PacketDataSerializer(Unpooled.buffer())));
            return (net.minecraft.server.v1_16_R3.Packet<?>)packet;
        }
        catch (final IOException var2) {
            throw new RuntimeException(var2);
        }
    }
    
    public PacketDataSerializer write(final PacketDataSerializer byteBuf) {
        byteBuf.d(this.id);
        byteBuf.writeDouble(this.x);
        byteBuf.writeDouble(this.y);
        byteBuf.writeDouble(this.z);
        byteBuf.writeByte((int)this.pitch);
        byteBuf.writeByte((int)this.yaw);
        byteBuf.writeBoolean(this.onGround);
        return byteBuf;
    }
    
    @Override
    public int getId() {
        return this.id;
    }
    
    @Override
    public void setId(final int id) {
        this.id = id;
    }
    
    @Override
    public double getX() {
        return this.x;
    }
    
    @Override
    public void setX(final double x) {
        this.x = x;
    }
    
    @Override
    public double getY() {
        return this.y;
    }
    
    @Override
    public void setY(final double y) {
        this.y = y;
    }
    
    @Override
    public double getZ() {
        return this.z;
    }
    
    @Override
    public void setZ(final double z) {
        this.z = z;
    }
    
    @Override
    public byte getPitch() {
        return this.pitch;
    }
    
    @Override
    public void setPitch(final byte pitch) {
        this.pitch = pitch;
    }
    
    @Override
    public void setPitch(final float pitch) {
        this.pitch = (byte)(pitch * 256.0f / 360.0f);
    }
    
    @Override
    public void setYaw(final float yaw) {
        this.yaw = (byte)(yaw * 256.0f / 360.0f);
    }
    
    @Override
    public byte getYaw() {
        return this.yaw;
    }
    
    @Override
    public void setYaw(final byte yaw) {
        this.yaw = yaw;
    }
    
    @Override
    public boolean isOnGround() {
        return this.onGround;
    }
    
    @Override
    public void setOnGround(final boolean onGround) {
        this.onGround = onGround;
    }
}
