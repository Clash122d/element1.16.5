// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.v1_16_5.network.clientbound;

import io.netty.buffer.Unpooled;
import net.minecraft.server.v1_16_R3.PacketPlayOutEntityMetadata;
import net.minecraft.server.v1_16_R3.Packet;
import java.io.IOException;
import net.minecraft.server.v1_16_R3.PacketDataSerializer;
import org.by1337.blib.nms.v1_16_5.world.entity.PacketEntityImpl165;
import org.by1337.blib.world.entity.PacketEntity;
import net.minecraft.server.v1_16_R3.DataWatcher;
import java.util.List;
import org.by1337.blib.network.clientbound.entity.PacketSetEntityData;
import org.by1337.blib.nms.v1_16_5.network.PacketImpl165;

public class PacketSetEntityDataImpl165 extends PacketImpl165 implements PacketSetEntityData
{
    private int id;
    private List<DataWatcher.Item<?>> packedItems;
    
    public PacketSetEntityDataImpl165(final PacketEntity packetEntity) {
        this(packetEntity, true);
    }
    
    public PacketSetEntityDataImpl165(final PacketEntity packetEntity, final boolean all) {
        this.init((PacketEntityImpl165)packetEntity, all);
    }
    
    private void init(final PacketEntityImpl165 entity, final boolean all) {
        this.id = entity.getId();
        if (all) {
            this.packedItems = entity.getEntityData().c();
            entity.getEntityData().e();
        }
        else {
            this.packedItems = entity.getEntityData().b();
        }
    }
    
    private PacketDataSerializer write(final PacketDataSerializer buffer) {
        try {
            buffer.d(this.id);
            DataWatcher.a((List)this.packedItems, buffer);
            return buffer;
        }
        catch (final IOException var3) {
            throw new RuntimeException(var3);
        }
    }
    
    @Override
    protected net.minecraft.server.v1_16_R3.Packet<?> create() {
        try {
            final PacketPlayOutEntityMetadata packet = new PacketPlayOutEntityMetadata();
            packet.a(this.write(new PacketDataSerializer(Unpooled.buffer())));
            return (net.minecraft.server.v1_16_R3.Packet<?>)packet;
        }
        catch (final IOException var2) {
            throw new RuntimeException(var2);
        }
    }
    
    @Override
    public int getId() {
        return this.id;
    }
    
    @Override
    public void setId(final int id) {
        this.id = id;
    }
}
