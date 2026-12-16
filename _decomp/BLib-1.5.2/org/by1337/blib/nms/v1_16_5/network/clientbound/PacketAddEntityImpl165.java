// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.v1_16_5.network.clientbound;

import net.minecraft.server.v1_16_R3.IRegistry;
import net.minecraft.server.v1_16_R3.MathHelper;
import net.minecraft.server.v1_16_R3.Vec3D;
import org.by1337.blib.nms.v1_16_5.world.entity.PacketEntityImpl165;
import org.by1337.blib.world.entity.PacketEntity;
import java.io.IOException;
import net.minecraft.server.v1_16_R3.PacketDataSerializer;
import io.netty.buffer.Unpooled;
import net.minecraft.server.v1_16_R3.PacketPlayOutSpawnEntity;
import net.minecraft.server.v1_16_R3.Packet;
import net.minecraft.server.v1_16_R3.EntityTypes;
import java.util.UUID;
import org.by1337.blib.network.clientbound.entity.PacketAddEntity;
import org.by1337.blib.nms.v1_16_5.network.PacketImpl165;

public class PacketAddEntityImpl165 extends PacketImpl165 implements PacketAddEntity
{
    private int id;
    private UUID uuid;
    private double x;
    private double y;
    private double z;
    private int xa;
    private int ya;
    private int za;
    private int pitch;
    private int yaw;
    private EntityTypes<?> type;
    private int data;
    
    @Override
    protected net.minecraft.server.v1_16_R3.Packet<?> create() {
        try {
            final PacketPlayOutSpawnEntity packet = new PacketPlayOutSpawnEntity();
            packet.a(this.write(new PacketDataSerializer(Unpooled.buffer())));
            return (net.minecraft.server.v1_16_R3.Packet<?>)packet;
        }
        catch (final IOException var2) {
            throw new RuntimeException(var2);
        }
    }
    
    public PacketAddEntityImpl165(final PacketEntity packetEntity) {
        this.init((PacketEntityImpl165)packetEntity, 0);
    }
    
    public void init(final int id, final UUID uuid, final double x, final double y, final double z, final float pitch, final float yaw, final EntityTypes<?> types, final int data, final Vec3D var12) {
        this.id = id;
        this.uuid = uuid;
        this.x = x;
        this.y = y;
        this.z = z;
        this.pitch = MathHelper.d(pitch * 256.0f / 360.0f);
        this.yaw = MathHelper.d(yaw * 256.0f / 360.0f);
        this.type = types;
        this.data = data;
        this.xa = (int)(MathHelper.a(var12.x, -3.9, 3.9) * 8000.0);
        this.ya = (int)(MathHelper.a(var12.y, -3.9, 3.9) * 8000.0);
        this.za = (int)(MathHelper.a(var12.z, -3.9, 3.9) * 8000.0);
    }
    
    private void init(final PacketEntityImpl165 entity, final int data) {
        this.init(entity.getId(), entity.uuid(), entity.getLocation().getX(), entity.getLocation().getY(), entity.getLocation().getZ(), entity.getLocation().getPitch(), entity.getLocation().getYaw(), entity.getType(), data, new Vec3D((double)entity.getXa(), (double)entity.getYa(), (double)entity.getZa()));
    }
    
    private PacketDataSerializer write(final PacketDataSerializer byteBuf) {
        byteBuf.d(this.id);
        byteBuf.a(this.uuid);
        byteBuf.d(IRegistry.ENTITY_TYPE.a((Object)this.type));
        byteBuf.writeDouble(this.x);
        byteBuf.writeDouble(this.y);
        byteBuf.writeDouble(this.z);
        byteBuf.writeByte(this.pitch);
        byteBuf.writeByte(this.yaw);
        byteBuf.writeInt(this.data);
        byteBuf.writeShort(this.xa);
        byteBuf.writeShort(this.ya);
        byteBuf.writeShort(this.za);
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
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Override
    public void setUuid(final UUID uuid) {
        this.uuid = uuid;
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
    public int getXa() {
        return this.xa;
    }
    
    @Override
    public void setXa(final int xa) {
        this.xa = xa;
    }
    
    @Override
    public int getYa() {
        return this.ya;
    }
    
    @Override
    public void setYa(final int ya) {
        this.ya = ya;
    }
    
    @Override
    public int getZa() {
        return this.za;
    }
    
    @Override
    public void setZa(final int za) {
        this.za = za;
    }
    
    @Override
    public int getPitch() {
        return this.pitch;
    }
    
    @Override
    public void setPitch(final int pitch) {
        this.pitch = pitch;
    }
    
    @Override
    public void setPitch(final float pitch) {
        this.pitch = MathHelper.d(pitch * 256.0f / 360.0f);
    }
    
    @Override
    public int getYaw() {
        return this.yaw;
    }
    
    @Override
    public void setYaw(final int yaw) {
        this.yaw = yaw;
    }
    
    @Override
    public void setYaw(final float yaw) {
        this.yaw = MathHelper.d(yaw * 256.0f / 360.0f);
    }
    
    @Override
    public EntityTypes<?> getType() {
        return this.type;
    }
    
    public void setType(final EntityTypes<?> type) {
        this.type = type;
    }
    
    @Override
    public int getData() {
        return this.data;
    }
    
    @Override
    public void setData(final int data) {
        this.data = data;
    }
    
    @Override
    public <T> void setType(final T type) {
        this.setType((EntityTypes<?>)type);
    }
}
