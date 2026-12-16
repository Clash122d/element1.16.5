// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.BatchFetchQueue;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SubselectFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.SqlArrayMultiKeyLoader;

public class CollectionBatchLoaderInPredicate extends AbstractCollectionBatchLoader implements SqlArrayMultiKeyLoader
{
    private final int keyColumnCount;
    private final int sqlBatchSize;
    private final JdbcParametersList jdbcParameters;
    private final SelectStatement sqlAst;
    private final JdbcOperationQuerySelect jdbcSelect;
    
    public CollectionBatchLoaderInPredicate(final int domainBatchSize, final LoadQueryInfluencers influencers, final PluralAttributeMapping attributeMapping, final SessionFactoryImplementor sessionFactory) {
        super(domainBatchSize, influencers, attributeMapping, sessionFactory);
        this.keyColumnCount = attributeMapping.getKeyDescriptor().getJdbcTypeCount();
        this.sqlBatchSize = sessionFactory.getJdbcServices().getDialect().getBatchLoadSizingStrategy().determineOptimalBatchLoadSize(this.keyColumnCount, domainBatchSize, false);
        if (MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.isDebugEnabled()) {
            MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.debugf("Using IN-predicate batch fetching strategy for collection `%s` : %s (%s)", attributeMapping.getNavigableRole().getFullPath(), this.sqlBatchSize, domainBatchSize);
        }
        final JdbcParametersList.Builder jdbcParametersBuilder = JdbcParametersList.newBuilder();
        final List<? extends ModelPart> partsToSelect = null;
        final ForeignKeyDescriptor keyDescriptor = attributeMapping.getKeyDescriptor();
        final DomainResult<?> cachedDomainResult = null;
        final int sqlBatchSize = this.sqlBatchSize;
        final LockOptions none = LockOptions.NONE;
        final JdbcParametersList.Builder obj = jdbcParametersBuilder;
        Objects.requireNonNull(obj);
        this.sqlAst = LoaderSelectBuilder.createSelect(attributeMapping, partsToSelect, keyDescriptor, cachedDomainResult, sqlBatchSize, influencers, none, obj::add, sessionFactory);
        final QuerySpec querySpec = this.sqlAst.getQueryPart().getFirstQuerySpec();
        final TableGroup tableGroup2;
        final TableGroup tableGroup = tableGroup2 = querySpec.getFromClause().getRoots().get(0);
        final QuerySpec obj2 = querySpec;
        Objects.requireNonNull(obj2);
        attributeMapping.applySoftDeleteRestrictions(tableGroup2, obj2::applyPredicate);
        this.jdbcParameters = jdbcParametersBuilder.build();
        assert this.jdbcParameters.size() == this.sqlBatchSize * this.keyColumnCount;
        this.jdbcSelect = sessionFactory.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory().buildSelectTranslator(sessionFactory, this.sqlAst).translate(JdbcParameterBindings.NO_BINDINGS, QueryOptions.NONE);
    }
    
    @Override
    void initializeKeys(final Object key, final Object[] keysToInitialize, final SharedSessionContractImplementor session) {
        final boolean loggerDebugEnabled = MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.isDebugEnabled();
        if (loggerDebugEnabled) {
            MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.debugf("Collection keys to batch-fetch initialize (`%s#%s`) %s", this.getLoadable().getNavigableRole().getFullPath(), key, keysToInitialize);
        }
        final MultiKeyLoadChunker<Object> chunker = new MultiKeyLoadChunker<Object>(this.sqlBatchSize, this.keyColumnCount, this.getLoadable().getKeyDescriptor(), this.jdbcParameters, this.sqlAst, this.jdbcSelect);
        final BatchFetchQueue batchFetchQueue = session.getPersistenceContextInternal().getBatchFetchQueue();
        chunker.processChunks(keysToInitialize, MultiKeyLoadHelper.countIds(keysToInitialize), (jdbcParameterBindings, session1) -> {
            final SubselectFetch.RegistrationHandler registrationHandler = SubselectFetch.createRegistrationHandler(batchFetchQueue, this.sqlAst, this.jdbcParameters, jdbcParameterBindings);
            return new ExecutionContextWithSubselectFetchHandler(session, registrationHandler);
        }, (key1, relativePosition, absolutePosition) -> {}, startIndex -> {
            if (loggerDebugEnabled) {
                MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.debugf("Processing collection batch-fetch chunk (`%s#%s`) %s - %s", this.getLoadable().getNavigableRole().getFullPath(), key, startIndex, startIndex + (this.sqlBatchSize - 1));
            }
        }, (startIndex, nonNullElementCount) -> {
            if (loggerDebugEnabled) {
                MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.debugf("Finishing collection batch-fetch chunk (`%s#%s`) %s - %s (%s)", this.getLoadable().getNavigableRole().getFullPath(), key, startIndex, startIndex + (this.sqlBatchSize - 1), nonNullElementCount);
            }
            for (int i = 0; i < nonNullElementCount; ++i) {
                final int keyPosition = i + startIndex;
                if (keyPosition < keysToInitialize.length) {
                    this.finishInitializingKey(keysToInitialize[keyPosition], session);
                }
            }
        }, session);
    }
    
    @Override
    void finishInitializingKeys(final Object[] key, final SharedSessionContractImplementor session) {
    }
}
