// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.NaturalIdResolutions;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.ResolveNaturalIdEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.ResolveNaturalIdEventListener;

public class DefaultResolveNaturalIdEventListener extends AbstractLockUpgradeEventListener implements ResolveNaturalIdEventListener
{
    private static final CoreMessageLogger LOG;
    
    @Override
    public void onResolveNaturalId(final ResolveNaturalIdEvent event) throws HibernateException {
        event.setEntityId(this.resolveNaturalId(event));
    }
    
    protected Object resolveNaturalId(final ResolveNaturalIdEvent event) {
        final EntityPersister persister = event.getEntityPersister();
        if (DefaultResolveNaturalIdEventListener.LOG.isTraceEnabled()) {
            DefaultResolveNaturalIdEventListener.LOG.tracev("Attempting to resolve: {0}#{1}", MessageHelper.infoString(persister), event.getNaturalIdValues());
        }
        final Object entityId = this.resolveFromCache(event);
        if (entityId != null) {
            if (DefaultResolveNaturalIdEventListener.LOG.isTraceEnabled()) {
                DefaultResolveNaturalIdEventListener.LOG.tracev("Resolved object in cache: {0}#{1}", MessageHelper.infoString(persister), event.getNaturalIdValues());
            }
            return entityId;
        }
        if (DefaultResolveNaturalIdEventListener.LOG.isTraceEnabled()) {
            DefaultResolveNaturalIdEventListener.LOG.tracev("Object not resolved in any cache: {0}#{1}", MessageHelper.infoString(persister), event.getNaturalIdValues());
        }
        return this.loadFromDatasource(event);
    }
    
    protected Object resolveFromCache(final ResolveNaturalIdEvent event) {
        return getNaturalIdResolutions(event).findCachedIdByNaturalId(event.getOrderedNaturalIdValues(), event.getEntityPersister());
    }
    
    protected Object loadFromDatasource(final ResolveNaturalIdEvent event) {
        final EventSource session = event.getSession();
        final EntityPersister entityPersister = event.getEntityPersister();
        final StatisticsImplementor statistics = event.getFactory().getStatistics();
        final boolean statisticsEnabled = statistics.isStatisticsEnabled();
        final long startTime = statisticsEnabled ? System.nanoTime() : 0L;
        final Object pk = entityPersister.loadEntityIdByNaturalId(event.getOrderedNaturalIdValues(), event.getLockOptions(), session);
        if (statisticsEnabled) {
            final long endTime = System.nanoTime();
            final long milliseconds = TimeUnit.MILLISECONDS.convert(endTime - startTime, TimeUnit.NANOSECONDS);
            statistics.naturalIdQueryExecuted(entityPersister.getRootEntityName(), milliseconds);
        }
        if (pk != null) {
            getNaturalIdResolutions(event).cacheResolutionFromLoad(pk, event.getOrderedNaturalIdValues(), entityPersister);
        }
        return pk;
    }
    
    private static NaturalIdResolutions getNaturalIdResolutions(final ResolveNaturalIdEvent event) {
        return event.getSession().getPersistenceContextInternal().getNaturalIdResolutions();
    }
    
    static {
        LOG = CoreLogging.messageLogger(DefaultResolveNaturalIdEventListener.class);
    }
}
