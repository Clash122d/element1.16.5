// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import java.util.Iterator;
import java.util.Set;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.List;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class BatchFetchQueueHelper
{
    private static final CoreMessageLogger LOG;
    
    private BatchFetchQueueHelper() {
    }
    
    public static void removeNotFoundBatchLoadableEntityKeys(final Serializable[] ids, final List<?> results, final EntityPersister persister, final SharedSessionContractImplementor session) {
        if (ids.length != results.size() && session.getLoadQueryInfluencers().effectivelyBatchLoadable(persister)) {
            BatchFetchQueueHelper.LOG.debug("Not all entities were loaded.");
            final Set<Serializable> idSet = new HashSet<Serializable>(Arrays.asList(ids));
            for (final Object result : results) {
                idSet.remove(session.getContextEntityIdentifier(result));
            }
            if (BatchFetchQueueHelper.LOG.isDebugEnabled()) {
                BatchFetchQueueHelper.LOG.debug("Entities of type [" + persister.getEntityName() + "] not found; IDs: " + idSet);
            }
            for (final Object id : idSet) {
                removeBatchLoadableEntityKey(id, persister, session);
            }
        }
    }
    
    public static void removeBatchLoadableEntityKey(final Object id, final EntityPersister persister, final SharedSessionContractImplementor session) {
        session.getPersistenceContextInternal().getBatchFetchQueue().removeBatchLoadableEntityKey(session.generateEntityKey(id, persister));
    }
    
    public static void removeBatchLoadableEntityKey(final EntityKey entityKey, final SharedSessionContractImplementor session) {
        session.getPersistenceContextInternal().getBatchFetchQueue().removeBatchLoadableEntityKey(entityKey);
    }
    
    public static void removeBatchLoadableEntityKey(final Object id, final EntityMappingType entityMappingType, final SharedSessionContractImplementor session) {
        removeBatchLoadableEntityKey(id, entityMappingType.getEntityPersister(), session);
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, BatchFetchQueueHelper.class.getName());
    }
}
