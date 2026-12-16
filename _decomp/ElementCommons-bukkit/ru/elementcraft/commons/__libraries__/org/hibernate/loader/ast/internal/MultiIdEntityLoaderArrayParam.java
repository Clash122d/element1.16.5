// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import java.lang.reflect.Array;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.BatchFetchQueue;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.BatchFetchQueueHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ManagedResultConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SubselectFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LoadEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LoadEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiIdLoadOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicEntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.SqlArrayMultiKeyLoader;

public class MultiIdEntityLoaderArrayParam<E> extends AbstractMultiIdEntityLoader<E> implements SqlArrayMultiKeyLoader
{
    private final JdbcMapping arrayJdbcMapping;
    private final JdbcParameter jdbcParameter;
    
    public MultiIdEntityLoaderArrayParam(final EntityMappingType entityDescriptor, final SessionFactoryImplementor sessionFactory) {
        super(entityDescriptor, sessionFactory);
        final Class<?> arrayClass = this.createTypedArray(0).getClass();
        this.arrayJdbcMapping = MultiKeyLoadHelper.resolveArrayJdbcMapping(this.getSessionFactory().getTypeConfiguration().getBasicTypeRegistry().getRegisteredType(arrayClass), this.getIdentifierMapping().getJdbcMapping(), arrayClass, this.getSessionFactory());
        this.jdbcParameter = new JdbcParameterImpl(this.arrayJdbcMapping);
    }
    
    @Override
    public BasicEntityIdentifierMapping getIdentifierMapping() {
        return (BasicEntityIdentifierMapping)super.getIdentifierMapping();
    }
    
    @Override
    protected <K> List<E> performOrderedMultiLoad(final K[] ids, final MultiIdLoadOptions loadOptions, final EventSource session) {
        if (MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.isTraceEnabled()) {
            MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.tracef("MultiIdEntityLoaderArrayParam#performOrderedMultiLoad - %s", this.getLoadable().getEntityName());
        }
        final boolean coerce = !this.getSessionFactory().getJpaMetamodel().getJpaCompliance().isLoadByIdComplianceEnabled();
        final LockOptions lockOptions = (loadOptions.getLockOptions() == null) ? new LockOptions(LockMode.NONE) : loadOptions.getLockOptions();
        final List<Object> result = CollectionHelper.arrayList(ids.length);
        List<Object> idsToLoadFromDatabase = null;
        List<Integer> idsToLoadFromDatabaseResultIndexes = null;
        for (int i = 0; i < ids.length; ++i) {
            Object id;
            if (coerce) {
                id = this.getLoadable().getIdentifierMapping().getJavaType().coerce(ids[i], session);
            }
            else {
                id = ids[i];
            }
            final EntityKey entityKey = new EntityKey(id, this.getLoadable().getEntityPersister());
            if (loadOptions.isSessionCheckingEnabled() || loadOptions.isSecondLevelCacheCheckingEnabled()) {
                final LoadEvent loadEvent = new LoadEvent(id, this.getLoadable().getJavaType().getJavaTypeClass().getName(), lockOptions, session, LoaderHelper.getReadOnlyFromLoadQueryInfluencers(session));
                Object managedEntity = null;
                if (loadOptions.isSessionCheckingEnabled()) {
                    final CacheEntityLoaderHelper.PersistenceContextEntry persistenceContextEntry = CacheEntityLoaderHelper.loadFromSessionCacheStatic(loadEvent, entityKey, LoadEventListener.GET);
                    managedEntity = persistenceContextEntry.getEntity();
                    if (managedEntity != null && !loadOptions.isReturnOfDeletedEntitiesEnabled() && !persistenceContextEntry.isManaged()) {
                        result.add(i, null);
                        continue;
                    }
                }
                if (managedEntity == null && loadOptions.isSecondLevelCacheCheckingEnabled()) {
                    managedEntity = CacheEntityLoaderHelper.INSTANCE.loadFromSecondLevelCache(loadEvent, this.getLoadable().getEntityPersister(), entityKey);
                }
                if (managedEntity != null) {
                    result.add(i, managedEntity);
                    continue;
                }
            }
            if (idsToLoadFromDatabase == null) {
                idsToLoadFromDatabase = new ArrayList<Object>();
                idsToLoadFromDatabaseResultIndexes = new ArrayList<Integer>();
            }
            result.add(i, entityKey);
            idsToLoadFromDatabase.add(id);
            idsToLoadFromDatabaseResultIndexes.add(i);
        }
        if (idsToLoadFromDatabase == null) {
            return (List<E>)result;
        }
        final SelectStatement sqlAst = LoaderSelectBuilder.createSelectBySingleArrayParameter(this.getLoadable(), this.getIdentifierMapping(), session.getLoadQueryInfluencers(), lockOptions, this.jdbcParameter, this.getSessionFactory());
        final JdbcOperationQuerySelect jdbcSelectOperation = this.getSessionFactory().getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory().buildSelectTranslator(this.getSessionFactory(), sqlAst).translate(JdbcParameterBindings.NO_BINDINGS, QueryOptions.NONE);
        final JdbcParameterBindings jdbcParameterBindings = new JdbcParameterBindingsImpl(1);
        jdbcParameterBindings.addBinding(this.jdbcParameter, new JdbcParameterBindingImpl(this.arrayJdbcMapping, idsToLoadFromDatabase.toArray(this.createTypedArray(0))));
        final PersistenceContext persistenceContext = session.getPersistenceContext();
        final BatchFetchQueue batchFetchQueue = persistenceContext.getBatchFetchQueue();
        final SubselectFetch.RegistrationHandler subSelectFetchableKeysHandler = SubselectFetch.createRegistrationHandler(batchFetchQueue, sqlAst, JdbcParametersList.singleton(this.jdbcParameter), jdbcParameterBindings);
        session.getJdbcServices().getJdbcSelectExecutor().executeQuery(jdbcSelectOperation, jdbcParameterBindings, new ExecutionContextWithSubselectFetchHandler(session, subSelectFetchableKeysHandler), RowTransformerStandardImpl.instance(), null, idsToLoadFromDatabase.size(), (ResultsConsumer<Object, Object>)ManagedResultConsumer.INSTANCE);
        for (int j = 0; j < idsToLoadFromDatabaseResultIndexes.size(); ++j) {
            final Integer resultIndex = idsToLoadFromDatabaseResultIndexes.get(j);
            final EntityKey entityKey2 = result.get(resultIndex);
            BatchFetchQueueHelper.removeBatchLoadableEntityKey(entityKey2, session);
            Object entity = persistenceContext.getEntity(entityKey2);
            if (entity != null && !loadOptions.isReturnOfDeletedEntitiesEnabled()) {
                final EntityEntry entry = persistenceContext.getEntry(entity);
                if (entry.getStatus().isDeletedOrGone()) {
                    entity = null;
                }
            }
            result.set(resultIndex, entity);
        }
        return (List<E>)result;
    }
    
    @Override
    protected <K> List<E> performUnorderedMultiLoad(final K[] ids, final MultiIdLoadOptions loadOptions, final EventSource session) {
        if (MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.isTraceEnabled()) {
            MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.tracef("MultiIdEntityLoaderArrayParam#performUnorderedMultiLoad - %s", this.getLoadable().getEntityName());
        }
        final List<E> result = (List<E>)CollectionHelper.arrayList(ids.length);
        final LockOptions lockOptions = (loadOptions.getLockOptions() == null) ? new LockOptions(LockMode.NONE) : loadOptions.getLockOptions();
        final K[] idsToLoadFromDatabase = this.processResolvableEntities(ids, (index, entityKey, resolvedEntity) -> result.add(resolvedEntity), loadOptions, lockOptions, session);
        if (idsToLoadFromDatabase == null) {
            return result;
        }
        final SelectStatement sqlAst = LoaderSelectBuilder.createSelectBySingleArrayParameter(this.getLoadable(), this.getIdentifierMapping(), session.getLoadQueryInfluencers(), lockOptions, this.jdbcParameter, this.getSessionFactory());
        final JdbcOperationQuerySelect jdbcSelectOperation = this.getSessionFactory().getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory().buildSelectTranslator(this.getSessionFactory(), sqlAst).translate(JdbcParameterBindings.NO_BINDINGS, QueryOptions.NONE);
        final List<E> databaseResults = LoaderHelper.loadByArrayParameter(idsToLoadFromDatabase, sqlAst, jdbcSelectOperation, this.jdbcParameter, this.arrayJdbcMapping, null, null, null, lockOptions, session.isDefaultReadOnly(), session);
        result.addAll((Collection<? extends E>)databaseResults);
        for (int i = 0; i < idsToLoadFromDatabase.length; ++i) {
            final Object id = idsToLoadFromDatabase[i];
            if (id != null) {
                BatchFetchQueueHelper.removeBatchLoadableEntityKey(id, this.getLoadable(), session);
            }
        }
        return result;
    }
    
    protected final <R, K> K[] processResolvableEntities(final K[] ids, final ResolutionConsumer<R> resolutionConsumer, final MultiIdLoadOptions loadOptions, final LockOptions lockOptions, final EventSource session) {
        if (!loadOptions.isSessionCheckingEnabled() && !loadOptions.isSecondLevelCacheCheckingEnabled()) {
            return ids;
        }
        final boolean coerce = !this.getSessionFactory().getJpaMetamodel().getJpaCompliance().isLoadByIdComplianceEnabled();
        boolean foundAnyResolvedEntities = false;
        List<K> nonResolvedIds = null;
        for (int i = 0; i < ids.length; ++i) {
            Object id;
            if (coerce) {
                id = this.getLoadable().getIdentifierMapping().getJavaType().coerce(ids[i], session);
            }
            else {
                id = ids[i];
            }
            final EntityKey entityKey = new EntityKey(id, this.getLoadable().getEntityPersister());
            final LoadEvent loadEvent = new LoadEvent(id, this.getLoadable().getJavaType().getJavaTypeClass().getName(), lockOptions, session, LoaderHelper.getReadOnlyFromLoadQueryInfluencers(session));
            Object resolvedEntity = null;
            final CacheEntityLoaderHelper.PersistenceContextEntry persistenceContextEntry = CacheEntityLoaderHelper.loadFromSessionCacheStatic(loadEvent, entityKey, LoadEventListener.GET);
            if (loadOptions.isSessionCheckingEnabled()) {
                resolvedEntity = persistenceContextEntry.getEntity();
                if (resolvedEntity != null && !loadOptions.isReturnOfDeletedEntitiesEnabled() && !persistenceContextEntry.isManaged()) {
                    foundAnyResolvedEntities = true;
                    resolutionConsumer.consume(i, entityKey, null);
                    continue;
                }
            }
            if (resolvedEntity == null && loadOptions.isSecondLevelCacheCheckingEnabled()) {
                resolvedEntity = CacheEntityLoaderHelper.INSTANCE.loadFromSecondLevelCache(loadEvent, this.getLoadable().getEntityPersister(), entityKey);
            }
            if (resolvedEntity != null) {
                foundAnyResolvedEntities = true;
                resolutionConsumer.consume(i, entityKey, (R)resolvedEntity);
            }
            else {
                if (nonResolvedIds == null) {
                    nonResolvedIds = new ArrayList<K>();
                }
                nonResolvedIds.add((K)id);
            }
        }
        if (!foundAnyResolvedEntities) {
            return ids;
        }
        if (CollectionHelper.isEmpty(nonResolvedIds)) {
            return null;
        }
        return nonResolvedIds.toArray(this.createTypedArray(0));
    }
    
    private <X> X[] createTypedArray(final int length) {
        return (X[])Array.newInstance(this.getIdentifierMapping().getJavaType().getJavaTypeClass(), length);
    }
    
    public interface ResolutionConsumer<T>
    {
        void consume(final int p0, final EntityKey p1, final T p2);
    }
}
