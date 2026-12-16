// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SubselectFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.SoftLock;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.LoaderLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.ObjectDeletedException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;

public class LoaderHelper
{
    public static void upgradeLock(final Object object, EntityEntry entry, final LockOptions lockOptions, final EventSource session) {
        final LockMode requestedLockMode = lockOptions.getLockMode();
        if (requestedLockMode.greaterThan(entry.getLockMode())) {
            if (entry.getStatus().isDeletedOrGone()) {
                throw new ObjectDeletedException("attempted to lock a deleted instance", entry.getId(), entry.getPersister().getEntityName());
            }
            final EntityPersister persister = entry.getPersister();
            if (LoaderLogging.LOADER_LOGGER.isTraceEnabled()) {
                LoaderLogging.LOADER_LOGGER.tracef("Locking `%s( %s )` in `%s` lock-mode", persister.getEntityName(), entry.getId(), requestedLockMode);
            }
            final boolean cachingEnabled = persister.canWriteToCache();
            SoftLock lock = null;
            Object ck = null;
            try {
                if (cachingEnabled) {
                    final EntityDataAccess cache = persister.getCacheAccessStrategy();
                    ck = cache.generateCacheKey(entry.getId(), persister, session.getFactory(), session.getTenantIdentifier());
                    lock = cache.lockItem(session, ck, entry.getVersion());
                }
                if (persister.isVersioned() && entry.getVersion() == null) {
                    if (Hibernate.isPropertyInitialized(object, persister.getVersionMapping().getPartName())) {
                        throw new IllegalStateException(String.format("Trying to lock versioned entity %s but found null version", MessageHelper.infoString(persister.getEntityName(), entry.getId())));
                    }
                    Hibernate.initialize(object);
                    entry = session.getPersistenceContextInternal().getEntry(object);
                    assert entry.getVersion() != null;
                }
                if (persister.isVersioned() && requestedLockMode == LockMode.PESSIMISTIC_FORCE_INCREMENT) {
                    final Object nextVersion = persister.forceVersionIncrement(entry.getId(), entry.getVersion(), false, session);
                    entry.forceLocked(object, nextVersion);
                }
                else if (entry.isExistsInDatabase()) {
                    persister.lock(entry.getId(), entry.getVersion(), object, lockOptions, session);
                }
                else {
                    session.forceFlush(entry);
                }
                entry.setLockMode(requestedLockMode);
            }
            finally {
                if (cachingEnabled) {
                    persister.getCacheAccessStrategy().unlockItem(session, ck, lock);
                }
            }
        }
    }
    
    public static Boolean getReadOnlyFromLoadQueryInfluencers(final SharedSessionContractImplementor session) {
        return getReadOnlyFromLoadQueryInfluencers(session.getLoadQueryInfluencers());
    }
    
    public static Boolean getReadOnlyFromLoadQueryInfluencers(final LoadQueryInfluencers loadQueryInfluencers) {
        if (loadQueryInfluencers == null) {
            return null;
        }
        return loadQueryInfluencers.getReadOnly();
    }
    
    public static <K> K[] normalizeKeys(final K[] keys, final BasicValuedModelPart keyPart, final SharedSessionContractImplementor session, final SessionFactoryImplementor sessionFactory) {
        assert keys.getClass().isArray();
        final JavaType<K> keyJavaType = (JavaType<K>)keyPart.getJavaType();
        final Class<K> keyClass = keyJavaType.getJavaTypeClass();
        if (keys.getClass().getComponentType().equals(keyClass)) {
            return keys;
        }
        final K[] typedArray = createTypedArray(keyClass, keys.length);
        final boolean coerce = !sessionFactory.getJpaMetamodel().getJpaCompliance().isLoadByIdComplianceEnabled();
        if (!coerce) {
            System.arraycopy(keys, 0, typedArray, 0, keys.length);
        }
        else {
            for (int i = 0; i < keys.length; ++i) {
                typedArray[i] = keyJavaType.coerce(keys[i], session);
            }
        }
        return typedArray;
    }
    
    public static <X> X[] createTypedArray(final Class<X> elementClass, final int length) {
        return (X[])Array.newInstance(elementClass, length);
    }
    
    public static <R, K> List<R> loadByArrayParameter(final K[] idsToInitialize, final SelectStatement sqlAst, final JdbcOperationQuerySelect jdbcOperation, final JdbcParameter jdbcParameter, final JdbcMapping arrayJdbcMapping, final Object entityId, final Object entityInstance, final EntityMappingType rootEntityDescriptor, final LockOptions lockOptions, final Boolean readOnly, final SharedSessionContractImplementor session) {
        assert jdbcOperation != null;
        assert jdbcParameter != null;
        final JdbcParameterBindings jdbcParameterBindings = new JdbcParameterBindingsImpl(1);
        jdbcParameterBindings.addBinding(jdbcParameter, new JdbcParameterBindingImpl(arrayJdbcMapping, idsToInitialize));
        final SubselectFetch.RegistrationHandler subSelectFetchableKeysHandler = SubselectFetch.createRegistrationHandler(session.getPersistenceContext().getBatchFetchQueue(), sqlAst, JdbcParametersList.singleton(jdbcParameter), jdbcParameterBindings);
        return session.getJdbcServices().getJdbcSelectExecutor().list(jdbcOperation, jdbcParameterBindings, new SingleIdExecutionContext(entityId, entityInstance, rootEntityDescriptor, readOnly, lockOptions, subSelectFetchableKeysHandler, session), RowTransformerStandardImpl.instance(), null, ListResultsConsumer.UniqueSemantic.FILTER, idsToInitialize.length);
    }
}
