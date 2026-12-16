// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.CallbackImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.Callback;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.BaseExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerSingularReturnImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.SimpleQueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SimpleFromClauseAccessImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.NaturalIdLoadOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NaturalIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.NaturalIdLoader;

public abstract class AbstractNaturalIdLoader<T> implements NaturalIdLoader<T>
{
    private final NaturalIdMapping naturalIdMapping;
    private final EntityMappingType entityDescriptor;
    
    public AbstractNaturalIdLoader(final NaturalIdMapping naturalIdMapping, final EntityMappingType entityDescriptor) {
        this.naturalIdMapping = naturalIdMapping;
        this.entityDescriptor = entityDescriptor;
    }
    
    protected EntityMappingType entityDescriptor() {
        return this.entityDescriptor;
    }
    
    protected NaturalIdMapping naturalIdMapping() {
        return this.naturalIdMapping;
    }
    
    @Override
    public EntityMappingType getLoadable() {
        return this.entityDescriptor();
    }
    
    @Override
    public T load(final Object naturalIdValue, final NaturalIdLoadOptions options, final SharedSessionContractImplementor session) {
        final SessionFactoryImplementor sessionFactory = session.getFactory();
        final LockOptions lockOptions = (options.getLockOptions() == null) ? LockOptions.NONE : options.getLockOptions();
        final EntityMappingType loadable = this.getLoadable();
        final List<ModelPart> partsToSelect = null;
        final boolean forceIdentifierSelection = true;
        final List<ModelPart> emptyList = Collections.emptyList();
        final DomainResult<?> cachedDomainResult = null;
        final int numberOfKeysToLoad = 1;
        final LoadQueryInfluencers loadQueryInfluencers = session.getLoadQueryInfluencers();
        final LockOptions lockOptions2 = lockOptions;
        final JdbcParametersList.Builder builder = JdbcParametersList.newBuilder();
        Objects.requireNonNull(builder);
        final SelectStatement sqlSelect = LoaderSelectBuilder.createSelect(loadable, partsToSelect, forceIdentifierSelection, emptyList, cachedDomainResult, numberOfKeysToLoad, loadQueryInfluencers, lockOptions2, builder::add, sessionFactory);
        final JdbcParameterBindings jdbcParamBindings = new JdbcParameterBindingsImpl(this.naturalIdMapping.getJdbcTypeCount());
        final Object normalizeInput = this.naturalIdMapping().normalizeInput(naturalIdValue);
        final TableGroup tableGroup = sqlSelect.getQuerySpec().getFromClause().getRoots().get(0);
        final QuerySpec querySpec = sqlSelect.getQuerySpec();
        Objects.requireNonNull(querySpec);
        final Consumer<Predicate> consumer = querySpec::applyPredicate;
        final JdbcParameterBindings obj = jdbcParamBindings;
        Objects.requireNonNull(obj);
        this.applyNaturalIdRestriction(normalizeInput, tableGroup, consumer, obj::addBinding, new LoaderSqlAstCreationState(sqlSelect.getQuerySpec(), new SqlAliasBaseManager(), new SimpleFromClauseAccessImpl(), lockOptions, (fetchParent, creationState) -> ImmutableFetchList.EMPTY, true, new LoadQueryInfluencers(sessionFactory), sessionFactory), session);
        final QueryOptions queryOptions = new SimpleQueryOptions(lockOptions, false);
        final JdbcOperationQuerySelect jdbcSelect = sessionFactory.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory().buildSelectTranslator(sessionFactory, sqlSelect).translate(jdbcParamBindings, queryOptions);
        final long startToken = sessionFactory.getStatistics().isStatisticsEnabled() ? System.nanoTime() : -1L;
        final List<T> results = session.getFactory().getJdbcServices().getJdbcSelectExecutor().list(jdbcSelect, jdbcParamBindings, new NaturalIdLoaderWithOptionsExecutionContext(session, queryOptions), RowTransformerSingularReturnImpl.instance(), null, ListResultsConsumer.UniqueSemantic.FILTER, 1);
        if (results.size() > 1) {
            throw new HibernateException(String.format("Loading by natural-id returned more that one row : %s", this.entityDescriptor.getEntityName()));
        }
        final T result = results.isEmpty() ? null : results.get(0);
        if (startToken > 0L) {
            session.getFactory().getStatistics().naturalIdQueryExecuted(this.entityDescriptor().getEntityPersister().getRootEntityName(), System.nanoTime() - startToken);
        }
        return result;
    }
    
    protected <L> L selectByNaturalId(final Object bindValue, final NaturalIdLoadOptions options, final BiFunction<TableGroup, LoaderSqlAstCreationState, DomainResult<?>> domainResultProducer, final LoaderSqlAstCreationState.FetchProcessor fetchProcessor, final Function<Boolean, Long> statementStartHandler, final BiConsumer<Object, Long> statementCompletionHandler, final SharedSessionContractImplementor session) {
        final SessionFactoryImplementor sessionFactory = session.getFactory();
        final LockOptions lockOptions = (options.getLockOptions() != null) ? options.getLockOptions() : LockOptions.NONE;
        final NavigablePath entityPath = new NavigablePath(this.entityDescriptor.getRootPathName());
        final QuerySpec rootQuerySpec = new QuerySpec(true);
        final LoaderSqlAstCreationState sqlAstCreationState = new LoaderSqlAstCreationState(rootQuerySpec, new SqlAliasBaseManager(), new SimpleFromClauseAccessImpl(), lockOptions, fetchProcessor, true, new LoadQueryInfluencers(sessionFactory), sessionFactory);
        final TableGroup rootTableGroup = this.entityDescriptor.createRootTableGroup(true, entityPath, null, null, () -> {
            Objects.requireNonNull(rootQuerySpec);
            return rootQuerySpec::applyPredicate;
        }, sqlAstCreationState);
        rootQuerySpec.getFromClause().addRoot(rootTableGroup);
        sqlAstCreationState.getFromClauseAccess().registerTableGroup(entityPath, rootTableGroup);
        final DomainResult<?> domainResult = domainResultProducer.apply(rootTableGroup, sqlAstCreationState);
        final SelectStatement sqlSelect = new SelectStatement(rootQuerySpec, Collections.singletonList(domainResult));
        final JdbcParameterBindings jdbcParamBindings = new JdbcParameterBindingsImpl(this.naturalIdMapping.getJdbcTypeCount());
        final TableGroup tableGroup = rootTableGroup;
        final QuerySpec obj = rootQuerySpec;
        Objects.requireNonNull(obj);
        final Consumer<Predicate> consumer = obj::applyPredicate;
        final JdbcParameterBindings obj2 = jdbcParamBindings;
        Objects.requireNonNull(obj2);
        this.applyNaturalIdRestriction(bindValue, tableGroup, consumer, obj2::addBinding, sqlAstCreationState, session);
        final QueryOptions queryOptions = new SimpleQueryOptions(lockOptions, false);
        final JdbcOperationQuerySelect jdbcSelect = sessionFactory.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory().buildSelectTranslator(sessionFactory, sqlSelect).translate(jdbcParamBindings, queryOptions);
        final Long startToken = statementStartHandler.apply(sessionFactory.getStatistics().isStatisticsEnabled());
        final List<L> results = session.getFactory().getJdbcServices().getJdbcSelectExecutor().list(jdbcSelect, jdbcParamBindings, new NaturalIdLoaderWithOptionsExecutionContext(session, queryOptions), RowTransformerSingularReturnImpl.instance(), null, ListResultsConsumer.UniqueSemantic.FILTER, 1);
        if (results.size() > 1) {
            throw new HibernateException(String.format("Loading by natural-id returned more that one row : %s", this.entityDescriptor.getEntityName()));
        }
        final L result = results.isEmpty() ? null : results.get(0);
        statementCompletionHandler.accept(result, startToken);
        return result;
    }
    
    protected abstract void applyNaturalIdRestriction(final Object p0, final TableGroup p1, final Consumer<Predicate> p2, final BiConsumer<JdbcParameter, JdbcParameterBinding> p3, final LoaderSqlAstCreationState p4, final SharedSessionContractImplementor p5);
    
    protected Expression resolveColumnReference(final TableGroup rootTableGroup, final SelectableMapping selectableMapping, final SqlExpressionResolver sqlExpressionResolver, final SessionFactoryImplementor sessionFactory) {
        final TableReference tableReference = rootTableGroup.getTableReference(rootTableGroup.getNavigablePath(), selectableMapping.getContainingTableExpression());
        if (tableReference == null) {
            throw new IllegalStateException(String.format(Locale.ROOT, "Unable to locate TableReference for `%s` : %s", selectableMapping.getContainingTableExpression(), rootTableGroup));
        }
        return sqlExpressionResolver.resolveSqlExpression(tableReference, selectableMapping);
    }
    
    @Override
    public Object resolveNaturalIdToId(final Object naturalIdValue, final SharedSessionContractImplementor session) {
        return this.selectByNaturalId(this.naturalIdMapping().normalizeInput(naturalIdValue), NaturalIdLoadOptions.NONE, (tableGroup, creationState) -> this.entityDescriptor.getIdentifierMapping().createDomainResult(tableGroup.getNavigablePath().append("{id}"), tableGroup, null, creationState), (fetchParent, creationState) -> ImmutableFetchList.EMPTY, statsEnabled -> statsEnabled ? System.nanoTime() : -1L, (result, startToken) -> {
            if (startToken > 0L) {
                session.getFactory().getStatistics().naturalIdQueryExecuted(this.entityDescriptor().getEntityPersister().getRootEntityName(), System.nanoTime() - startToken);
            }
        }, session);
    }
    
    @Override
    public Object resolveIdToNaturalId(final Object id, final SharedSessionContractImplementor session) {
        final SessionFactoryImplementor sessionFactory = session.getFactory();
        final JdbcParametersList.Builder jdbcParametersBuilder = JdbcParametersList.newBuilder();
        final EntityMappingType entityDescriptor = this.entityDescriptor();
        final List<NaturalIdMapping> singletonList = Collections.singletonList(this.naturalIdMapping());
        final EntityIdentifierMapping identifierMapping = this.entityDescriptor().getIdentifierMapping();
        final DomainResult<?> cachedDomainResult = null;
        final int numberOfKeysToLoad = 1;
        final LoadQueryInfluencers loadQueryInfluencers = session.getLoadQueryInfluencers();
        final LockOptions none = LockOptions.NONE;
        final JdbcParametersList.Builder obj = jdbcParametersBuilder;
        Objects.requireNonNull(obj);
        final SelectStatement sqlSelect = LoaderSelectBuilder.createSelect(entityDescriptor, singletonList, identifierMapping, cachedDomainResult, numberOfKeysToLoad, loadQueryInfluencers, none, obj::add, sessionFactory);
        final JdbcParametersList jdbcParameters = jdbcParametersBuilder.build();
        final JdbcServices jdbcServices = sessionFactory.getJdbcServices();
        final JdbcEnvironment jdbcEnvironment = jdbcServices.getJdbcEnvironment();
        final SqlAstTranslatorFactory sqlAstTranslatorFactory = jdbcEnvironment.getSqlAstTranslatorFactory();
        final JdbcParameterBindings jdbcParamBindings = new JdbcParameterBindingsImpl(jdbcParameters.size());
        final int offset = jdbcParamBindings.registerParametersForEachJdbcValue(id, this.entityDescriptor().getIdentifierMapping(), jdbcParameters, session);
        assert offset == jdbcParameters.size();
        final JdbcOperationQuerySelect jdbcSelect = sqlAstTranslatorFactory.buildSelectTranslator(sessionFactory, sqlSelect).translate(jdbcParamBindings, QueryOptions.NONE);
        final List<Object> results = session.getFactory().getJdbcServices().getJdbcSelectExecutor().list(jdbcSelect, jdbcParamBindings, new NoCallbackExecutionContext(session), RowTransformerSingularReturnImpl.instance(), null, ListResultsConsumer.UniqueSemantic.FILTER, 1);
        switch (results.size()) {
            case 0: {
                return null;
            }
            case 1: {
                return results.get(0);
            }
            default: {
                throw new HibernateException(String.format("Resolving id to natural-id returned more that one row : %s #%s", this.entityDescriptor().getEntityName(), id));
            }
        }
    }
    
    private static class NaturalIdLoaderWithOptionsExecutionContext extends BaseExecutionContext
    {
        private final Callback callback;
        private final QueryOptions queryOptions;
        
        public NaturalIdLoaderWithOptionsExecutionContext(final SharedSessionContractImplementor session, final QueryOptions queryOptions) {
            super(session);
            this.queryOptions = queryOptions;
            this.callback = new CallbackImpl();
        }
        
        @Override
        public QueryOptions getQueryOptions() {
            return this.queryOptions;
        }
        
        @Override
        public Callback getCallback() {
            return this.callback;
        }
    }
}
