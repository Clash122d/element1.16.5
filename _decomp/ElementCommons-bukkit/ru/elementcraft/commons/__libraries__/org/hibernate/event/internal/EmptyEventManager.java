// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.AutoFlushEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.FlushEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CachedDomainDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.Region;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;

public final class EmptyEventManager implements EventManager
{
    @Override
    public HibernateMonitoringEvent beginSessionOpenEvent() {
        return null;
    }
    
    @Override
    public void completeSessionOpenEvent(final HibernateMonitoringEvent sessionOpenEvent, final SharedSessionContractImplementor session) {
    }
    
    @Override
    public HibernateMonitoringEvent beginSessionClosedEvent() {
        return null;
    }
    
    @Override
    public void completeSessionClosedEvent(final HibernateMonitoringEvent sessionClosedEvent, final SharedSessionContractImplementor session) {
    }
    
    @Override
    public HibernateMonitoringEvent beginJdbcConnectionAcquisitionEvent() {
        return null;
    }
    
    @Override
    public void completeJdbcConnectionAcquisitionEvent(final HibernateMonitoringEvent jdbcConnectionAcquisitionEvent, final SharedSessionContractImplementor session, final Object tenantId) {
    }
    
    @Override
    public HibernateMonitoringEvent beginJdbcConnectionReleaseEvent() {
        return null;
    }
    
    @Override
    public void completeJdbcConnectionReleaseEvent(final HibernateMonitoringEvent jdbcConnectionReleaseEvent, final SharedSessionContractImplementor session, final Object tenantId) {
    }
    
    @Override
    public HibernateMonitoringEvent beginJdbcPreparedStatementCreationEvent() {
        return null;
    }
    
    @Override
    public void completeJdbcPreparedStatementCreationEvent(final HibernateMonitoringEvent jdbcPreparedStatementCreation, final String preparedStatementSql) {
    }
    
    @Override
    public HibernateMonitoringEvent beginJdbcPreparedStatementExecutionEvent() {
        return null;
    }
    
    @Override
    public void completeJdbcPreparedStatementExecutionEvent(final HibernateMonitoringEvent jdbcPreparedStatementExecutionEvent, final String preparedStatementSql) {
    }
    
    @Override
    public HibernateMonitoringEvent beginJdbcBatchExecutionEvent() {
        return null;
    }
    
    @Override
    public void completeJdbcBatchExecutionEvent(final HibernateMonitoringEvent jdbcBatchExecutionEvent, final String statementSql) {
    }
    
    @Override
    public HibernateMonitoringEvent beginCachePutEvent() {
        return null;
    }
    
    @Override
    public void completeCachePutEvent(final HibernateMonitoringEvent cachePutEvent, final SharedSessionContractImplementor session, final Region region, final boolean cacheContentChanged, final CacheActionDescription description) {
    }
    
    @Override
    public void completeCachePutEvent(final HibernateMonitoringEvent cachePutEvent, final SharedSessionContractImplementor session, final CachedDomainDataAccess cachedDomainDataAccess, final EntityPersister persister, final boolean cacheContentChanged, final CacheActionDescription description) {
    }
    
    @Override
    public void completeCachePutEvent(final HibernateMonitoringEvent cachePutEvent, final SharedSessionContractImplementor session, final CachedDomainDataAccess cachedDomainDataAccess, final EntityPersister persister, final boolean cacheContentChanged, final boolean isNatualId, final CacheActionDescription description) {
    }
    
    @Override
    public void completeCachePutEvent(final HibernateMonitoringEvent cachePutEvent, final SharedSessionContractImplementor session, final CachedDomainDataAccess cachedDomainDataAccess, final CollectionPersister persister, final boolean cacheContentChanged, final CacheActionDescription description) {
    }
    
    @Override
    public HibernateMonitoringEvent beginCacheGetEvent() {
        return null;
    }
    
    @Override
    public void completeCacheGetEvent(final HibernateMonitoringEvent cacheGetEvent, final SharedSessionContractImplementor session, final Region region, final boolean hit) {
    }
    
    @Override
    public void completeCacheGetEvent(final HibernateMonitoringEvent cacheGetEvent, final SharedSessionContractImplementor session, final Region region, final EntityPersister persister, final boolean isNaturalKey, final boolean hit) {
    }
    
    @Override
    public void completeCacheGetEvent(final HibernateMonitoringEvent cacheGetEvent, final SharedSessionContractImplementor session, final Region region, final CollectionPersister persister, final boolean hit) {
    }
    
    @Override
    public HibernateMonitoringEvent beginFlushEvent() {
        return null;
    }
    
    @Override
    public void completeFlushEvent(final HibernateMonitoringEvent flushEvent, final FlushEvent event) {
    }
    
    @Override
    public void completeFlushEvent(final HibernateMonitoringEvent flushEvent, final FlushEvent event, final boolean autoFlush) {
    }
    
    @Override
    public HibernateMonitoringEvent beginPartialFlushEvent() {
        return null;
    }
    
    @Override
    public void completePartialFlushEvent(final HibernateMonitoringEvent flushEvent, final AutoFlushEvent event) {
    }
    
    @Override
    public HibernateMonitoringEvent beginDirtyCalculationEvent() {
        return null;
    }
    
    @Override
    public void completeDirtyCalculationEvent(final HibernateMonitoringEvent dirtyCalculationEvent, final SharedSessionContractImplementor session, final EntityPersister persister, final EntityEntry entry, final int[] dirtyProperties) {
    }
    
    @Override
    public HibernateMonitoringEvent beginPrePartialFlush() {
        return null;
    }
    
    @Override
    public void completePrePartialFlush(final HibernateMonitoringEvent prePartialFlush, final SharedSessionContractImplementor session) {
    }
}
