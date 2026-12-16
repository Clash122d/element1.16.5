// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.BatchFetchQueue;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SubselectFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.SqlInPredicateMultiKeyLoader;

public class EntityBatchLoaderInPredicate<T> extends AbstractEntityBatchLoader<T> implements SqlInPredicateMultiKeyLoader
{
    private final int domainBatchSize;
    private final int sqlBatchSize;
    private final LoadQueryInfluencers loadQueryInfluencers;
    private final JdbcParametersList jdbcParameters;
    private final SelectStatement sqlAst;
    private final JdbcOperationQuerySelect jdbcSelectOperation;
    
    public EntityBatchLoaderInPredicate(final int domainBatchSize, final EntityMappingType entityDescriptor, final LoadQueryInfluencers loadQueryInfluencers) {
        super(entityDescriptor, loadQueryInfluencers);
        this.loadQueryInfluencers = loadQueryInfluencers;
        this.domainBatchSize = domainBatchSize;
        final int idColumnCount = entityDescriptor.getEntityPersister().getIdentifierType().getColumnSpan(this.sessionFactory);
        this.sqlBatchSize = this.sessionFactory.getJdbcServices().getDialect().getBatchLoadSizingStrategy().determineOptimalBatchLoadSize(idColumnCount, domainBatchSize, false);
        if (MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.isDebugEnabled()) {
            MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.debugf("Batch fetching `%s` entity using padded IN-list : %s (%s)", entityDescriptor.getEntityName(), domainBatchSize, this.sqlBatchSize);
        }
        final EntityIdentifierMapping identifierMapping = this.getLoadable().getIdentifierMapping();
        final int expectedNumberOfParameters = identifierMapping.getJdbcTypeCount() * this.sqlBatchSize;
        final JdbcParametersList.Builder jdbcParametersBuilder = JdbcParametersList.newBuilder(expectedNumberOfParameters);
        final EntityMappingType loadable = this.getLoadable();
        final List<? extends ModelPart> partsToSelect = null;
        final EntityIdentifierMapping restrictedPart = identifierMapping;
        final DomainResult<?> cachedDomainResult = null;
        final int sqlBatchSize = this.sqlBatchSize;
        final LockOptions none = LockOptions.NONE;
        final JdbcParametersList.Builder obj = jdbcParametersBuilder;
        Objects.requireNonNull(obj);
        this.sqlAst = LoaderSelectBuilder.createSelect(loadable, partsToSelect, restrictedPart, cachedDomainResult, sqlBatchSize, loadQueryInfluencers, none, obj::add, this.sessionFactory);
        this.jdbcParameters = jdbcParametersBuilder.build();
        assert this.jdbcParameters.size() == expectedNumberOfParameters;
        this.jdbcSelectOperation = this.sessionFactory.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory().buildSelectTranslator(this.sessionFactory, this.sqlAst).translate(JdbcParameterBindings.NO_BINDINGS, QueryOptions.NONE);
    }
    
    @Override
    public int getDomainBatchSize() {
        return this.domainBatchSize;
    }
    
    public int getSqlBatchSize() {
        return this.sqlBatchSize;
    }
    
    @Override
    public final T load(final Object pkValue, final LockOptions lockOptions, final Boolean readOnly, final SharedSessionContractImplementor session) {
        return this.load(pkValue, null, lockOptions, readOnly, session);
    }
    
    @Override
    protected Object[] resolveIdsToInitialize(final Object id, final SharedSessionContractImplementor session) {
        return session.getPersistenceContextInternal().getBatchFetchQueue().getBatchLoadableEntityIds(this.getLoadable(), id, this.domainBatchSize);
    }
    
    @Override
    protected void initializeEntities(final Object[] idsToInitialize, final Object pkValue, final Object entityInstance, final LockOptions lockOptions, final Boolean readOnly, final SharedSessionContractImplementor session) {
        if (MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.isDebugEnabled()) {
            MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.debugf("Ids to batch-fetch initialize (`%s#%s`) %s", this.getLoadable().getEntityName(), pkValue, Arrays.toString(idsToInitialize));
        }
        final MultiKeyLoadChunker<Object> chunker = new MultiKeyLoadChunker<Object>(this.sqlBatchSize, this.getLoadable().getIdentifierMapping().getJdbcTypeCount(), this.getLoadable().getIdentifierMapping(), this.jdbcParameters, this.sqlAst, this.jdbcSelectOperation);
        final BatchFetchQueue batchFetchQueue = session.getPersistenceContextInternal().getBatchFetchQueue();
        chunker.processChunks(idsToInitialize, this.sqlBatchSize, (jdbcParameterBindings, session1) -> {
            final SubselectFetch.RegistrationHandler registrationHandler = SubselectFetch.createRegistrationHandler(batchFetchQueue, this.sqlAst, this.jdbcParameters, jdbcParameterBindings);
            return new SingleIdExecutionContext(pkValue, entityInstance, this.getLoadable().getRootEntityDescriptor(), readOnly, lockOptions, registrationHandler, session);
        }, (key, relativePosition, absolutePosition) -> {
            if (key != null) {
                final EntityKey entityKey = session.generateEntityKey(key, this.getLoadable().getEntityPersister());
                batchFetchQueue.removeBatchLoadableEntityKey(entityKey);
            }
        }, startIndex -> {
            if (MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.isDebugEnabled()) {
                MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.debugf("Processing entity batch-fetch chunk (`%s#%s`) %s - %s", this.getLoadable().getEntityName(), pkValue, startIndex, startIndex + (this.sqlBatchSize - 1));
            }
        }, (startIndex, nonNullElementCount) -> {}, session);
    }
    
    @Override
    public String toString() {
        return String.format(Locale.ROOT, "EntityBatchLoaderInPredicate(%s [%s (%s)])", this.getLoadable().getEntityName(), this.domainBatchSize, this.sqlBatchSize);
    }
}
