// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.BaseExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SubselectFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.CollectionLoader;

public class CollectionLoaderSingleKey implements CollectionLoader
{
    private final PluralAttributeMapping attributeMapping;
    private final int keyJdbcCount;
    private final SelectStatement sqlAst;
    private final JdbcOperationQuerySelect jdbcSelect;
    private final JdbcParametersList jdbcParameters;
    
    public CollectionLoaderSingleKey(final PluralAttributeMapping attributeMapping, final LoadQueryInfluencers influencers, final SessionFactoryImplementor sessionFactory) {
        this.attributeMapping = attributeMapping;
        this.keyJdbcCount = attributeMapping.getKeyDescriptor().getJdbcTypeCount();
        final JdbcParametersList.Builder jdbcParametersBuilder = JdbcParametersList.newBuilder();
        final List<? extends ModelPart> partsToSelect = null;
        final ForeignKeyDescriptor keyDescriptor = attributeMapping.getKeyDescriptor();
        final DomainResult<?> cachedDomainResult = null;
        final int numberOfKeysToLoad = 1;
        final LockOptions none = LockOptions.NONE;
        final JdbcParametersList.Builder obj = jdbcParametersBuilder;
        Objects.requireNonNull(obj);
        this.sqlAst = LoaderSelectBuilder.createSelect(attributeMapping, partsToSelect, keyDescriptor, cachedDomainResult, numberOfKeysToLoad, influencers, none, obj::add, sessionFactory);
        final QuerySpec querySpec = this.sqlAst.getQueryPart().getFirstQuerySpec();
        final FromClause fromClause = querySpec.getFromClause();
        final TableGroup tableGroup2;
        final TableGroup tableGroup = tableGroup2 = fromClause.getRoots().get(0);
        final QuerySpec obj2 = querySpec;
        Objects.requireNonNull(obj2);
        attributeMapping.applySoftDeleteRestrictions(tableGroup2, obj2::applyPredicate);
        this.jdbcParameters = jdbcParametersBuilder.build();
        this.jdbcSelect = sessionFactory.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory().buildSelectTranslator(sessionFactory, this.sqlAst).translate(JdbcParameterBindings.NO_BINDINGS, QueryOptions.NONE);
    }
    
    @Override
    public PluralAttributeMapping getLoadable() {
        return this.getAttributeMapping();
    }
    
    public PluralAttributeMapping getAttributeMapping() {
        return this.attributeMapping;
    }
    
    public SelectStatement getSqlAst() {
        return this.sqlAst;
    }
    
    public JdbcParametersList getJdbcParameters() {
        return this.jdbcParameters;
    }
    
    @Override
    public PersistentCollection<?> load(final Object key, final SharedSessionContractImplementor session) {
        final CollectionKey collectionKey = new CollectionKey(this.attributeMapping.getCollectionDescriptor(), key);
        final JdbcServices jdbcServices = session.getFactory().getJdbcServices();
        final JdbcParameterBindings jdbcParameterBindings = new JdbcParameterBindingsImpl(this.keyJdbcCount);
        final int offset = jdbcParameterBindings.registerParametersForEachJdbcValue(key, this.attributeMapping.getKeyDescriptor(), this.jdbcParameters, session);
        assert offset == this.jdbcParameters.size();
        final SubselectFetch.RegistrationHandler subSelectFetchableKeysHandler = SubselectFetch.createRegistrationHandler(session.getPersistenceContext().getBatchFetchQueue(), this.sqlAst, this.jdbcParameters, jdbcParameterBindings);
        jdbcServices.getJdbcSelectExecutor().list(this.jdbcSelect, jdbcParameterBindings, new CollectionLoaderSingleKeyExecutionContext(session, collectionKey, subSelectFetchableKeysHandler), RowTransformerStandardImpl.instance(), ListResultsConsumer.UniqueSemantic.FILTER);
        return session.getPersistenceContext().getCollection(collectionKey);
    }
    
    private static class CollectionLoaderSingleKeyExecutionContext extends BaseExecutionContext
    {
        private final CollectionKey collectionKey;
        private final SubselectFetch.RegistrationHandler subSelectFetchableKeysHandler;
        
        CollectionLoaderSingleKeyExecutionContext(final SharedSessionContractImplementor session, final CollectionKey collectionKey, final SubselectFetch.RegistrationHandler subSelectFetchableKeysHandler) {
            super(session);
            this.collectionKey = collectionKey;
            this.subSelectFetchableKeysHandler = subSelectFetchableKeysHandler;
        }
        
        @Override
        public CollectionKey getCollectionKey() {
            return this.collectionKey;
        }
        
        @Override
        public void registerLoadingEntityHolder(final EntityHolder holder) {
            this.subSelectFetchableKeysHandler.addKey(holder);
        }
    }
}
