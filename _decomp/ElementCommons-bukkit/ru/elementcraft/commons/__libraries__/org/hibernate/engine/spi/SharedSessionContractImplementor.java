// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.StatelessSession;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.Transaction;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TransactionRequiredException;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.CacheTransactionSynchronization;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryProducerImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionOwner;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;

public interface SharedSessionContractImplementor extends SharedSessionContract, JdbcSessionOwner, TransactionCoordinatorBuilder.Options, LobCreationContext, WrapperOptions, QueryProducerImplementor, JavaType.CoercionContext
{
    SessionFactoryImplementor getFactory();
    
    default SessionFactoryImplementor getSessionFactory() {
        return this.getFactory();
    }
    
    default TypeConfiguration getTypeConfiguration() {
        return this.getFactory().getTypeConfiguration();
    }
    
    SessionEventListenerManager getEventListenerManager();
    
    PersistenceContext getPersistenceContext();
    
    JdbcCoordinator getJdbcCoordinator();
    
    JdbcServices getJdbcServices();
    
    UUID getSessionIdentifier();
    
    default SharedSessionContractImplementor getSession() {
        return this;
    }
    
    default Object getSessionToken() {
        return this;
    }
    
    boolean isClosed();
    
    default boolean isOpenOrWaitingForAutoClose() {
        return !this.isClosed();
    }
    
    default void checkOpen() {
        this.checkOpen(true);
    }
    
    void checkOpen(final boolean p0);
    
    void prepareForQueryExecution(final boolean p0);
    
    void markForRollbackOnly();
    
    CacheTransactionSynchronization getCacheTransactionSynchronization();
    
    boolean isTransactionInProgress();
    
    default void checkTransactionNeededForUpdateOperation(final String exceptionMessage) {
        if (!this.isTransactionInProgress()) {
            throw new TransactionRequiredException(exceptionMessage);
        }
    }
    
    Transaction accessTransaction();
    
    EntityKey generateEntityKey(final Object p0, final EntityPersister p1);
    
    Interceptor getInterceptor();
    
    @Deprecated(since = "6")
    void setAutoClear(final boolean p0);
    
    void initializeCollection(final PersistentCollection<?> p0, final boolean p1) throws HibernateException;
    
    Object internalLoad(final String p0, final Object p1, final boolean p2, final boolean p3) throws HibernateException;
    
    Object immediateLoad(final String p0, final Object p1) throws HibernateException;
    
    EntityPersister getEntityPersister(final String p0, final Object p1) throws HibernateException;
    
    Object getEntityUsingInterceptor(final EntityKey p0) throws HibernateException;
    
    Object getContextEntityIdentifier(final Object p0);
    
    String bestGuessEntityName(final Object p0);
    
    default String bestGuessEntityName(final Object object, final EntityEntry entry) {
        return this.bestGuessEntityName(object);
    }
    
    String guessEntityName(final Object p0) throws HibernateException;
    
    Object instantiate(final String p0, final Object p1) throws HibernateException;
    
    Object instantiate(final EntityPersister p0, final Object p1) throws HibernateException;
    
    boolean isDefaultReadOnly();
    
    CacheMode getCacheMode();
    
    void setCacheMode(final CacheMode p0);
    
    void setCriteriaCopyTreeEnabled(final boolean p0);
    
    boolean isCriteriaCopyTreeEnabled();
    
    boolean getNativeJdbcParametersIgnored();
    
    void setNativeJdbcParametersIgnored(final boolean p0);
    
    @Deprecated(since = "6")
    FlushModeType getFlushMode();
    
    void setHibernateFlushMode(final FlushMode p0);
    
    FlushMode getHibernateFlushMode();
    
    void flush();
    
    default boolean isEventSource() {
        return false;
    }
    
    default EventSource asEventSource() {
        throw new ClassCastException("session is not an EventSource");
    }
    
    void afterScrollOperation();
    
    @Deprecated(since = "6")
    boolean shouldAutoClose();
    
    @Deprecated(since = "6")
    boolean isAutoCloseSessionEnabled();
    
    LoadQueryInfluencers getLoadQueryInfluencers();
    
    ExceptionConverter getExceptionConverter();
    
    default Integer getConfiguredJdbcBatchSize() {
        final Integer sessionJdbcBatchSize = this.getJdbcBatchSize();
        return (sessionJdbcBatchSize == null) ? this.getFactory().getSessionFactoryOptions().getJdbcBatchSize() : sessionJdbcBatchSize;
    }
    
    PersistenceContext getPersistenceContextInternal();
    
    boolean autoFlushIfRequired(final Set<String> p0) throws HibernateException;
    
    default boolean autoFlushIfRequired(final Set<String> querySpaces, final boolean skipPreFlush) throws HibernateException {
        return this.autoFlushIfRequired(querySpaces);
    }
    
    default void autoPreFlush() {
    }
    
    @Deprecated(since = "6", forRemoval = true)
    default boolean isEnforcingFetchGraph() {
        return false;
    }
    
    @Deprecated(since = "6", forRemoval = true)
    default void setEnforcingFetchGraph(final boolean enforcingFetchGraph) {
    }
    
    void afterOperation(final boolean p0);
    
    default SessionImplementor asSessionImplementor() {
        throw new ClassCastException("session is not a SessionImplementor");
    }
    
    default boolean isSessionImplementor() {
        return false;
    }
    
    default StatelessSession asStatelessSession() {
        throw new ClassCastException("session is not a StatelessSession");
    }
    
    default boolean isStatelessSession() {
        return false;
    }
}
