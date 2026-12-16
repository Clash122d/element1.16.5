// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.proxy;

import java.io.Serializable;

public abstract class AbstractSerializableProxy implements Serializable
{
    private final String entityName;
    private final Object id;
    private final Boolean readOnly;
    protected final String sessionFactoryUuid;
    protected final String sessionFactoryName;
    private final boolean allowLoadOutsideTransaction;
    
    protected AbstractSerializableProxy(final String entityName, final Object id, final Boolean readOnly, final String sessionFactoryUuid, final String sessionFactoryName, final boolean allowLoadOutsideTransaction) {
        this.entityName = entityName;
        this.id = id;
        this.readOnly = readOnly;
        this.sessionFactoryUuid = sessionFactoryUuid;
        this.sessionFactoryName = sessionFactoryName;
        this.allowLoadOutsideTransaction = allowLoadOutsideTransaction;
    }
    
    protected String getEntityName() {
        return this.entityName;
    }
    
    protected Object getId() {
        return this.id;
    }
    
    protected void afterDeserialization(final AbstractLazyInitializer li) {
        li.afterDeserialization(this.readOnly, this.sessionFactoryUuid, this.sessionFactoryName, this.allowLoadOutsideTransaction);
    }
}
