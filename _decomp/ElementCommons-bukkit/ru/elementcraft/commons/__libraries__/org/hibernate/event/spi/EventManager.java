// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CachedDomainDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.Region;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.JavaServiceLoadable;

@JavaServiceLoadable
@Incubating
public interface EventManager
{
    HibernateMonitoringEvent beginSessionOpenEvent();
    
    void completeSessionOpenEvent(final HibernateMonitoringEvent p0, final SharedSessionContractImplementor p1);
    
    HibernateMonitoringEvent beginSessionClosedEvent();
    
    void completeSessionClosedEvent(final HibernateMonitoringEvent p0, final SharedSessionContractImplementor p1);
    
    HibernateMonitoringEvent beginJdbcConnectionAcquisitionEvent();
    
    void completeJdbcConnectionAcquisitionEvent(final HibernateMonitoringEvent p0, final SharedSessionContractImplementor p1, final Object p2);
    
    HibernateMonitoringEvent beginJdbcConnectionReleaseEvent();
    
    void completeJdbcConnectionReleaseEvent(final HibernateMonitoringEvent p0, final SharedSessionContractImplementor p1, final Object p2);
    
    HibernateMonitoringEvent beginJdbcPreparedStatementCreationEvent();
    
    void completeJdbcPreparedStatementCreationEvent(final HibernateMonitoringEvent p0, final String p1);
    
    HibernateMonitoringEvent beginJdbcPreparedStatementExecutionEvent();
    
    void completeJdbcPreparedStatementExecutionEvent(final HibernateMonitoringEvent p0, final String p1);
    
    HibernateMonitoringEvent beginJdbcBatchExecutionEvent();
    
    void completeJdbcBatchExecutionEvent(final HibernateMonitoringEvent p0, final String p1);
    
    HibernateMonitoringEvent beginCachePutEvent();
    
    void completeCachePutEvent(final HibernateMonitoringEvent p0, final SharedSessionContractImplementor p1, final Region p2, final boolean p3, final CacheActionDescription p4);
    
    void completeCachePutEvent(final HibernateMonitoringEvent p0, final SharedSessionContractImplementor p1, final CachedDomainDataAccess p2, final EntityPersister p3, final boolean p4, final CacheActionDescription p5);
    
    void completeCachePutEvent(final HibernateMonitoringEvent p0, final SharedSessionContractImplementor p1, final CachedDomainDataAccess p2, final EntityPersister p3, final boolean p4, final boolean p5, final CacheActionDescription p6);
    
    void completeCachePutEvent(final HibernateMonitoringEvent p0, final SharedSessionContractImplementor p1, final CachedDomainDataAccess p2, final CollectionPersister p3, final boolean p4, final CacheActionDescription p5);
    
    HibernateMonitoringEvent beginCacheGetEvent();
    
    void completeCacheGetEvent(final HibernateMonitoringEvent p0, final SharedSessionContractImplementor p1, final Region p2, final boolean p3);
    
    void completeCacheGetEvent(final HibernateMonitoringEvent p0, final SharedSessionContractImplementor p1, final Region p2, final EntityPersister p3, final boolean p4, final boolean p5);
    
    void completeCacheGetEvent(final HibernateMonitoringEvent p0, final SharedSessionContractImplementor p1, final Region p2, final CollectionPersister p3, final boolean p4);
    
    HibernateMonitoringEvent beginFlushEvent();
    
    void completeFlushEvent(final HibernateMonitoringEvent p0, final FlushEvent p1);
    
    void completeFlushEvent(final HibernateMonitoringEvent p0, final FlushEvent p1, final boolean p2);
    
    HibernateMonitoringEvent beginPartialFlushEvent();
    
    void completePartialFlushEvent(final HibernateMonitoringEvent p0, final AutoFlushEvent p1);
    
    HibernateMonitoringEvent beginDirtyCalculationEvent();
    
    void completeDirtyCalculationEvent(final HibernateMonitoringEvent p0, final SharedSessionContractImplementor p1, final EntityPersister p2, final EntityEntry p3, final int[] p4);
    
    HibernateMonitoringEvent beginPrePartialFlush();
    
    void completePrePartialFlush(final HibernateMonitoringEvent p0, final SharedSessionContractImplementor p1);
    
    public enum CacheActionDescription
    {
        ENTITY_INSERT("Entity Insert"), 
        ENTITY_AFTER_INSERT("Entity After Insert"), 
        ENTITY_UPDATE("Entity Update"), 
        ENTITY_LOAD("Entity Load"), 
        ENTITY_AFTER_UPDATE("Entity After Update"), 
        TIMESTAMP_PRE_INVALIDATE("Timestamp Pre Invalidate"), 
        TIMESTAMP_INVALIDATE("Timestamp Invalidate"), 
        COLLECTION_INSERT("Collection Insert"), 
        QUERY_RESULT("Query Result");
        
        private final String text;
        
        private CacheActionDescription(final String text) {
            this.text = text;
        }
        
        @Override
        public String toString() {
            return this.text;
        }
        
        public String getText() {
            return this.text;
        }
    }
}
