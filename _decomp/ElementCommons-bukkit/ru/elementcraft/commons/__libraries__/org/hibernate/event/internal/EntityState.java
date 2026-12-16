// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ForeignKeys;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public enum EntityState
{
    PERSISTENT, 
    TRANSIENT, 
    DETACHED, 
    DELETED;
    
    static final CoreMessageLogger LOG;
    
    public static EntityState getEntityState(final Object entity, final String entityName, final EntityEntry entry, final SessionImplementor source, final Boolean assumedUnsaved) {
        if (entry != null) {
            if (entry.getStatus() != Status.DELETED) {
                if (EntityState.LOG.isTraceEnabled()) {
                    EntityState.LOG.tracev("Persistent instance of: {0}", EventUtil.getLoggableName(entityName, entity));
                }
                return EntityState.PERSISTENT;
            }
            if (EntityState.LOG.isTraceEnabled()) {
                EntityState.LOG.tracev("Deleted instance of: {0}", EventUtil.getLoggableName(entityName, entity));
            }
            return EntityState.DELETED;
        }
        else {
            if (ForeignKeys.isTransient(entityName, entity, assumedUnsaved, source)) {
                if (EntityState.LOG.isTraceEnabled()) {
                    EntityState.LOG.tracev("Transient instance of: {0}", EventUtil.getLoggableName(entityName, entity));
                }
                return EntityState.TRANSIENT;
            }
            if (EntityState.LOG.isTraceEnabled()) {
                EntityState.LOG.tracev("Detached instance of: {0}", EventUtil.getLoggableName(entityName, entity));
            }
            final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
            if (persistenceContext.containsDeletedUnloadedEntityKeys()) {
                final EntityPersister entityPersister = source.getEntityPersister(entityName, entity);
                final Object identifier = entityPersister.getIdentifier(entity, source);
                final EntityKey entityKey = source.generateEntityKey(identifier, entityPersister);
                if (persistenceContext.containsDeletedUnloadedEntityKey(entityKey)) {
                    return EntityState.DELETED;
                }
            }
            return EntityState.DETACHED;
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(EntityState.class);
    }
}
