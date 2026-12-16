// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import java.util.Collection;
import java.util.Arrays;
import java.lang.reflect.Array;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SubselectFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LoadEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LoadEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiIdLoadOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class MultiIdEntityLoaderStandard<T> extends AbstractMultiIdEntityLoader<T>
{
    private static final Logger log;
    private final int idJdbcTypeCount;
    
    public MultiIdEntityLoaderStandard(final EntityPersister entityDescriptor, final int idColumnSpan, final SessionFactoryImplementor sessionFactory) {
        super(entityDescriptor, sessionFactory);
        this.idJdbcTypeCount = idColumnSpan;
        assert this.idJdbcTypeCount > 0;
    }
    
    @Override
    protected List<T> performOrderedMultiLoad(final Object[] ids, final MultiIdLoadOptions loadOptions, final EventSource session) {
        if (MultiIdEntityLoaderStandard.log.isTraceEnabled()) {
            MultiIdEntityLoaderStandard.log.tracef("#performOrderedMultiLoad(`%s`, ..)", this.getLoadable().getEntityName());
        }
        assert loadOptions.isOrderReturnEnabled();
        final JdbcEnvironment jdbcEnvironment = this.getSessionFactory().getJdbcServices().getJdbcEnvironment();
        final Dialect dialect = jdbcEnvironment.getDialect();
        final List<Object> result = CollectionHelper.arrayList(ids.length);
        final LockOptions lockOptions = (loadOptions.getLockOptions() == null) ? new LockOptions(LockMode.NONE) : loadOptions.getLockOptions();
        int maxBatchSize;
        if (loadOptions.getBatchSize() != null && loadOptions.getBatchSize() > 0) {
            maxBatchSize = loadOptions.getBatchSize();
        }
        else {
            maxBatchSize = dialect.getBatchLoadSizingStrategy().determineOptimalBatchLoadSize(this.idJdbcTypeCount, ids.length, this.getSessionFactory().getSessionFactoryOptions().inClauseParameterPaddingEnabled());
        }
        final List<Object> idsInBatch = new ArrayList<Object>();
        final List<Integer> elementPositionsLoadedByBatch = new ArrayList<Integer>();
        final boolean coerce = !this.getSessionFactory().getJpaMetamodel().getJpaCompliance().isLoadByIdComplianceEnabled();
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
                    final CacheEntityLoaderHelper.PersistenceContextEntry persistenceContextEntry = CacheEntityLoaderHelper.INSTANCE.loadFromSessionCache(loadEvent, entityKey, LoadEventListener.GET);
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
            idsInBatch.add(id);
            if (idsInBatch.size() >= maxBatchSize) {
                this.loadEntitiesById(idsInBatch, lockOptions, session);
                idsInBatch.clear();
            }
            result.add(i, entityKey);
            elementPositionsLoadedByBatch.add(i);
        }
        if (!idsInBatch.isEmpty()) {
            this.loadEntitiesById(idsInBatch, lockOptions, session);
        }
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        for (final Integer position : elementPositionsLoadedByBatch) {
            final EntityKey entityKey2 = result.get(position);
            Object entity = persistenceContext.getEntity(entityKey2);
            if (entity != null && !loadOptions.isReturnOfDeletedEntitiesEnabled()) {
                final EntityEntry entry = persistenceContext.getEntry(entity);
                if (entry.getStatus().isDeletedOrGone()) {
                    entity = null;
                }
            }
            result.set(position, entity);
        }
        return (List<T>)result;
    }
    
    private List<T> loadEntitiesById(final List<Object> idsInBatch, final LockOptions lockOptions, final SharedSessionContractImplementor session) {
        assert idsInBatch != null;
        assert !idsInBatch.isEmpty();
        final int numberOfIdsInBatch = idsInBatch.size();
        if (numberOfIdsInBatch == 1) {
            return this.performSingleMultiLoad(idsInBatch.get(0), lockOptions, session);
        }
        if (MultiIdEntityLoaderStandard.log.isTraceEnabled()) {
            MultiIdEntityLoaderStandard.log.tracef("#loadEntitiesById(`%s`, `%s`, ..)", this.getLoadable().getEntityName(), numberOfIdsInBatch);
        }
        final JdbcParametersList.Builder jdbcParametersBuilder = JdbcParametersList.newBuilder(numberOfIdsInBatch * this.idJdbcTypeCount);
        final EntityMappingType loadable = this.getLoadable();
        final List<? extends ModelPart> partsToSelect = null;
        final EntityIdentifierMapping identifierMapping = this.getLoadable().getIdentifierMapping();
        final DomainResult<?> cachedDomainResult = null;
        final int numberOfKeysToLoad = numberOfIdsInBatch;
        final LoadQueryInfluencers loadQueryInfluencers = session.getLoadQueryInfluencers();
        final JdbcParametersList.Builder obj = jdbcParametersBuilder;
        Objects.requireNonNull(obj);
        final SelectStatement sqlAst = LoaderSelectBuilder.createSelect(loadable, partsToSelect, identifierMapping, cachedDomainResult, numberOfKeysToLoad, loadQueryInfluencers, lockOptions, obj::add, this.getSessionFactory());
        final JdbcParametersList jdbcParameters = jdbcParametersBuilder.build();
        final SqlAstTranslatorFactory sqlAstTranslatorFactory = this.getSessionFactory().getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory();
        final JdbcParameterBindings jdbcParameterBindings = new JdbcParameterBindingsImpl(jdbcParameters.size());
        int offset = 0;
        for (int i = 0; i < numberOfIdsInBatch; ++i) {
            final Object id = idsInBatch.get(i);
            offset += jdbcParameterBindings.registerParametersForEachJdbcValue(id, offset, this.getLoadable().getIdentifierMapping(), jdbcParameters, session);
        }
        assert offset == jdbcParameters.size();
        final JdbcOperationQuerySelect jdbcSelect = sqlAstTranslatorFactory.buildSelectTranslator(this.getSessionFactory(), sqlAst).translate(jdbcParameterBindings, QueryOptions.NONE);
        SubselectFetch.RegistrationHandler subSelectFetchableKeysHandler;
        if (session.getLoadQueryInfluencers().hasSubselectLoadableCollections(this.getLoadable().getEntityPersister())) {
            subSelectFetchableKeysHandler = SubselectFetch.createRegistrationHandler(session.getPersistenceContext().getBatchFetchQueue(), sqlAst, jdbcParameters, jdbcParameterBindings);
        }
        else {
            subSelectFetchableKeysHandler = null;
        }
        return session.getJdbcServices().getJdbcSelectExecutor().list(jdbcSelect, jdbcParameterBindings, new ExecutionContextWithSubselectFetchHandler(session, subSelectFetchableKeysHandler), RowTransformerStandardImpl.instance(), null, ListResultsConsumer.UniqueSemantic.FILTER, idsInBatch.size());
    }
    
    private List<T> performSingleMultiLoad(final Object id, final LockOptions lockOptions, final SharedSessionContractImplementor session) {
        final T loaded = (T)this.getLoadable().getEntityPersister().load(id, null, lockOptions, session);
        return Collections.singletonList(loaded);
    }
    
    @Override
    protected List<T> performUnorderedMultiLoad(Object[] ids, final MultiIdLoadOptions loadOptions, final EventSource session) {
        assert !loadOptions.isOrderReturnEnabled();
        assert ids != null;
        if (MultiIdEntityLoaderStandard.log.isTraceEnabled()) {
            MultiIdEntityLoaderStandard.log.tracef("#performUnorderedMultiLoad(`%s`, ..)", this.getLoadable().getEntityName());
        }
        final List<T> result = (List<T>)CollectionHelper.arrayList(ids.length);
        final LockOptions lockOptions = (loadOptions.getLockOptions() == null) ? new LockOptions(LockMode.NONE) : loadOptions.getLockOptions();
        if (loadOptions.isSessionCheckingEnabled() || loadOptions.isSecondLevelCacheCheckingEnabled()) {
            boolean foundAnyManagedEntities = false;
            final List<Object> nonManagedIds = new ArrayList<Object>();
            final boolean coerce = !this.getSessionFactory().getJpaMetamodel().getJpaCompliance().isLoadByIdComplianceEnabled();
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
                Object managedEntity = null;
                final CacheEntityLoaderHelper.PersistenceContextEntry persistenceContextEntry = CacheEntityLoaderHelper.INSTANCE.loadFromSessionCache(loadEvent, entityKey, LoadEventListener.GET);
                if (loadOptions.isSessionCheckingEnabled()) {
                    managedEntity = persistenceContextEntry.getEntity();
                    if (managedEntity != null && !loadOptions.isReturnOfDeletedEntitiesEnabled() && !persistenceContextEntry.isManaged()) {
                        foundAnyManagedEntities = true;
                        result.add(null);
                        continue;
                    }
                }
                if (managedEntity == null && loadOptions.isSecondLevelCacheCheckingEnabled()) {
                    managedEntity = CacheEntityLoaderHelper.INSTANCE.loadFromSecondLevelCache(loadEvent, this.getLoadable().getEntityPersister(), entityKey);
                }
                if (managedEntity != null) {
                    foundAnyManagedEntities = true;
                    result.add((T)managedEntity);
                }
                else {
                    nonManagedIds.add(id);
                }
            }
            if (foundAnyManagedEntities) {
                if (nonManagedIds.isEmpty()) {
                    return result;
                }
                ids = nonManagedIds.toArray((Object[])Array.newInstance(ids.getClass().getComponentType(), nonManagedIds.size()));
            }
        }
        int numberOfIdsLeft = ids.length;
        int maxBatchSize;
        if (loadOptions.getBatchSize() != null && loadOptions.getBatchSize() > 0) {
            maxBatchSize = loadOptions.getBatchSize();
        }
        else {
            maxBatchSize = session.getJdbcServices().getJdbcEnvironment().getDialect().getBatchLoadSizingStrategy().determineOptimalBatchLoadSize(this.getIdentifierMapping().getJdbcTypeCount(), numberOfIdsLeft, this.getSessionFactory().getSessionFactoryOptions().inClauseParameterPaddingEnabled());
        }
        int batchSize;
        for (int idPosition = 0; numberOfIdsLeft > 0; numberOfIdsLeft -= batchSize, idPosition += batchSize) {
            batchSize = Math.min(numberOfIdsLeft, maxBatchSize);
            final Object[] idsInBatch = new Object[batchSize];
            System.arraycopy(ids, idPosition, idsInBatch, 0, batchSize);
            result.addAll((Collection<? extends T>)this.loadEntitiesById(Arrays.asList(idsInBatch), lockOptions, session));
        }
        return result;
    }
    
    static {
        log = Logger.getLogger(MultiIdEntityLoaderStandard.class);
    }
}
