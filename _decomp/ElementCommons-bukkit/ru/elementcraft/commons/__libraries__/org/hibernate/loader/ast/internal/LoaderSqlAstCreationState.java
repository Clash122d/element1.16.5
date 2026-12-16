// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AppliedGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import java.util.Collections;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.OrderByFragment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AssociationKey;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.SqlAstQueryPartProcessingStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstQueryPartProcessingState;

public class LoaderSqlAstCreationState implements SqlAstQueryPartProcessingState, SqlAstCreationState, DomainResultCreationState, QueryOptions
{
    private final SqlAliasBaseManager sqlAliasBaseManager;
    private final boolean forceIdentifierSelection;
    private final LoadQueryInfluencers loadQueryInfluencers;
    private final SqlAstCreationContext sf;
    private final SqlAstQueryPartProcessingStateImpl processingState;
    private final FromClauseAccess fromClauseAccess;
    private final LockOptions lockOptions;
    private final FetchProcessor fetchProcessor;
    private boolean resolvingCircularFetch;
    private ForeignKeyDescriptor.Nature currentlyResolvingForeignKeySide;
    private final Set<AssociationKey> visitedAssociationKeys;
    
    public LoaderSqlAstCreationState(final QueryPart queryPart, final SqlAliasBaseManager sqlAliasBaseManager, final FromClauseAccess fromClauseAccess, final LockOptions lockOptions, final FetchProcessor fetchProcessor, final boolean forceIdentifierSelection, final LoadQueryInfluencers loadQueryInfluencers, final SqlAstCreationContext sf) {
        this.visitedAssociationKeys = new HashSet<AssociationKey>();
        this.sqlAliasBaseManager = sqlAliasBaseManager;
        this.fromClauseAccess = fromClauseAccess;
        this.lockOptions = lockOptions;
        this.fetchProcessor = fetchProcessor;
        this.forceIdentifierSelection = forceIdentifierSelection;
        this.loadQueryInfluencers = loadQueryInfluencers;
        this.sf = sf;
        this.processingState = new SqlAstQueryPartProcessingStateImpl(queryPart, null, this, () -> Clause.IRRELEVANT, true);
    }
    
    @Override
    public void applyOrdering(final TableGroup tableGroup, final OrderByFragment orderByFragment) {
        final QuerySpec querySpec = this.getInflightQueryPart().getFirstQuerySpec();
        assert querySpec.isRoot() : "Illegal attempt to apply order-by fragment to a non-root query spec";
        orderByFragment.apply(querySpec, tableGroup, this);
    }
    
    @Override
    public SqlAstCreationContext getCreationContext() {
        return this.sf;
    }
    
    @Override
    public SqlAstProcessingState getCurrentProcessingState() {
        return this;
    }
    
    @Override
    public QueryPart getInflightQueryPart() {
        return this.processingState.getInflightQueryPart();
    }
    
    @Override
    public FromClause getFromClause() {
        return this.processingState.getFromClause();
    }
    
    @Override
    public void applyPredicate(final Predicate predicate) {
        this.processingState.applyPredicate(predicate);
    }
    
    @Override
    public void registerTreatedFrom(final SqmFrom<?, ?> sqmFrom) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void registerFromUsage(final SqmFrom<?, ?> sqmFrom, final boolean downgradeTreatUses) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Map<SqmFrom<?, ?>, Boolean> getFromRegistrations() {
        return Collections.emptyMap();
    }
    
    @Override
    public SqlExpressionResolver getSqlExpressionResolver() {
        return this.processingState;
    }
    
    @Override
    public FromClauseAccess getFromClauseAccess() {
        return this.fromClauseAccess;
    }
    
    @Override
    public SqlAliasBaseGenerator getSqlAliasBaseGenerator() {
        return this.sqlAliasBaseManager;
    }
    
    @Override
    public LoadQueryInfluencers getLoadQueryInfluencers() {
        return this.loadQueryInfluencers;
    }
    
    @Override
    public boolean applyOnlyLoadByKeyFilters() {
        return true;
    }
    
    @Override
    public void registerLockMode(final String identificationVariable, final LockMode explicitLockMode) {
        throw new UnsupportedOperationException("Registering lock modes should only be done for result set mappings");
    }
    
    @Override
    public ImmutableFetchList visitFetches(final FetchParent fetchParent) {
        return this.fetchProcessor.visitFetches(fetchParent, this);
    }
    
    @Override
    public <R> R withNestedFetchParent(final FetchParent fetchParent, final Function<FetchParent, R> action) {
        final FetchParent nestingFetchParent = this.processingState.getNestingFetchParent();
        this.processingState.setNestingFetchParent(fetchParent);
        final R result = action.apply(fetchParent);
        this.processingState.setNestingFetchParent(nestingFetchParent);
        return result;
    }
    
    @Override
    public boolean isResolvingCircularFetch() {
        return this.resolvingCircularFetch;
    }
    
    @Override
    public void setResolvingCircularFetch(final boolean resolvingCircularFetch) {
        this.resolvingCircularFetch = resolvingCircularFetch;
    }
    
    @Override
    public ForeignKeyDescriptor.Nature getCurrentlyResolvingForeignKeyPart() {
        return this.currentlyResolvingForeignKeySide;
    }
    
    @Override
    public void setCurrentlyResolvingForeignKeyPart(final ForeignKeyDescriptor.Nature currentlyResolvingForeignKeySide) {
        this.currentlyResolvingForeignKeySide = currentlyResolvingForeignKeySide;
    }
    
    @Override
    public boolean forceIdentifierSelection() {
        return this.forceIdentifierSelection;
    }
    
    @Override
    public SqlAstCreationState getSqlAstCreationState() {
        return this;
    }
    
    @Override
    public boolean registerVisitedAssociationKey(final AssociationKey associationKey) {
        return this.visitedAssociationKeys.add(associationKey);
    }
    
    @Override
    public void removeVisitedAssociationKey(final AssociationKey associationKey) {
        this.visitedAssociationKeys.remove(associationKey);
    }
    
    @Override
    public boolean isAssociationKeyVisited(final AssociationKey associationKey) {
        return this.visitedAssociationKeys.contains(associationKey);
    }
    
    @Override
    public boolean isRegisteringVisitedAssociationKeys() {
        return true;
    }
    
    @Override
    public ModelPart resolveModelPart(final NavigablePath navigablePath) {
        return this.fromClauseAccess.findTableGroup(navigablePath).getModelPart();
    }
    
    @Override
    public SqlAstProcessingState getParentState() {
        return null;
    }
    
    @Override
    public Integer getTimeout() {
        return null;
    }
    
    @Override
    public FlushMode getFlushMode() {
        return null;
    }
    
    @Override
    public Boolean isReadOnly() {
        return null;
    }
    
    @Override
    public AppliedGraph getAppliedGraph() {
        return null;
    }
    
    @Override
    public TupleTransformer<?> getTupleTransformer() {
        return null;
    }
    
    @Override
    public ResultListTransformer<?> getResultListTransformer() {
        return null;
    }
    
    @Override
    public Boolean isResultCachingEnabled() {
        return false;
    }
    
    @Override
    public Boolean getQueryPlanCachingEnabled() {
        return null;
    }
    
    @Override
    public CacheRetrieveMode getCacheRetrieveMode() {
        return CacheRetrieveMode.BYPASS;
    }
    
    @Override
    public CacheStoreMode getCacheStoreMode() {
        return CacheStoreMode.BYPASS;
    }
    
    @Override
    public String getResultCacheRegionName() {
        return null;
    }
    
    @Override
    public LockOptions getLockOptions() {
        return this.lockOptions;
    }
    
    @Override
    public String getComment() {
        return null;
    }
    
    @Override
    public List<String> getDatabaseHints() {
        return null;
    }
    
    @Override
    public Integer getFetchSize() {
        return null;
    }
    
    @Override
    public Limit getLimit() {
        return null;
    }
    
    @Override
    public Set<String> getEnabledFetchProfiles() {
        return null;
    }
    
    @Override
    public Set<String> getDisabledFetchProfiles() {
        return null;
    }
    
    public interface FetchProcessor
    {
        ImmutableFetchList visitFetches(final FetchParent p0, final LoaderSqlAstCreationState p1);
    }
}
