// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.core.factory;

import org.by1337.blib.nms.v1_16_5.world.entity.PacketArmorStandImp165;
import org.by1337.blib.world.entity.PacketArmorStand;
import org.by1337.blib.util.Version;
import java.util.HashMap;
import org.by1337.blib.world.BLocation;
import org.by1337.blib.world.entity.PacketEntity;
import java.util.Map;
import org.by1337.blib.factory.PacketEntityFactory;

public class BPacketEntityFactory implements PacketEntityFactory
{
    private static final Map<Class<? extends PacketEntity>, OneArgSupplier<? extends PacketEntity, BLocation>> entityMap;
    
    public static void registerEntity(final Class<? extends PacketEntity> entityClass, final OneArgSupplier<? extends PacketEntity, BLocation> supplier) {
        BPacketEntityFactory.entityMap.put(entityClass, supplier);
    }
    
    @Override
    public <T extends PacketEntity> T create(final BLocation location, final Class<T> entityClass) {
        final OneArgSupplier<? extends PacketEntity, BLocation> supplier = BPacketEntityFactory.entityMap.getOrDefault(entityClass, null);
        if (supplier == null) {
            throw new IllegalStateException("Unsupported entity");
        }
        return (T)supplier.create(location);
    }
    
    static {
        entityMap = new HashMap<Class<? extends PacketEntity>, OneArgSupplier<? extends PacketEntity, BLocation>>();
        if (Version.VERSION == Version.V1_16_5) {
            registerEntity(PacketArmorStand.class, PacketArmorStandImp165::new);
        }
    }
}
