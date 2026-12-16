// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.proxy.map;

import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.AbstractLazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.AbstractSerializableProxy;

public final class SerializableMapProxy extends AbstractSerializableProxy
{
    public SerializableMapProxy(final String entityName, final Object id, final Boolean readOnly, final String sessionFactoryUuid, final String sessionFactoryName, final boolean allowLoadOutsideTransaction) {
        super(entityName, id, readOnly, sessionFactoryUuid, sessionFactoryName, allowLoadOutsideTransaction);
    }
    
    private Object readResolve() {
        final MapLazyInitializer initializer = new MapLazyInitializer(this.getEntityName(), this.getId(), null);
        this.afterDeserialization(initializer);
        return new MapProxy(initializer);
    }
}
