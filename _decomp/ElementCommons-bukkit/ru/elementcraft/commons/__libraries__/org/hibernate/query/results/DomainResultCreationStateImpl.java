// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.BasicValuedCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.SingleAttributeIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Association;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import java.util.AbstractMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CompositeIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.EntityIdentifierNavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonAggregatedIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.CaseStatementDiscriminatorMappingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AssociationKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.ResultsLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.LegacyFetchResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.StandardStack;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseManager;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;

@Internal
public class DomainResultCreationStateImpl implements DomainResultCreationState, SqlAstCreationState, SqlAstProcessingState, SqlExpressionResolver
{
    private static final String DISCRIMINATOR_ALIAS = "clazz_";
    private final String stateIdentifier;
    private final FromClauseAccessImpl fromClauseAccess;
    private final JdbcValuesMetadata jdbcResultsMetadata;
    private final Consumer<SqlSelection> sqlSelectionConsumer;
    private final LoadQueryInfluencers loadQueryInfluencers;
    private final Map<ColumnReferenceKey, ResultSetMappingSqlSelection> sqlSelectionMap;
    private boolean allowPositionalSelections;
    private final SqlAliasBaseManager sqlAliasBaseManager;
    private final LegacyFetchResolverImpl legacyFetchResolver;
    private final SessionFactoryImplementor sessionFactory;
    private final Stack<Function> fetchBuilderResolverStack;
    private final Stack<Map.Entry> relativePathStack;
    private Map<String, LockMode> registeredLockModes;
    private boolean processingKeyFetches;
    private boolean resolvingCircularFetch;
    private ForeignKeyDescriptor.Nature currentlyResolvingForeignKeySide;
    private FetchParent nestingFetchParent;
    
    public DomainResultCreationStateImpl(final String stateIdentifier, final JdbcValuesMetadata jdbcResultsMetadata, final Map<String, Map<String, DynamicFetchBuilderLegacy>> legacyFetchBuilders, final Consumer<SqlSelection> sqlSelectionConsumer, final LoadQueryInfluencers loadQueryInfluencers, final SessionFactoryImplementor sessionFactory) {
        this.sqlSelectionMap = new HashMap<ColumnReferenceKey, ResultSetMappingSqlSelection>();
        this.allowPositionalSelections = true;
        this.fetchBuilderResolverStack = new StandardStack<Function>(Function.class, fetchableName -> null);
        this.relativePathStack = new StandardStack<Map.Entry>(Map.Entry.class);
        this.processingKeyFetches = false;
        this.stateIdentifier = stateIdentifier;
        this.jdbcResultsMetadata = jdbcResultsMetadata;
        this.sqlSelectionConsumer = sqlSelectionConsumer;
        this.loadQueryInfluencers = loadQueryInfluencers;
        this.fromClauseAccess = new FromClauseAccessImpl();
        this.sqlAliasBaseManager = new SqlAliasBaseManager();
        this.legacyFetchResolver = new LegacyFetchResolverImpl(legacyFetchBuilders);
        this.sessionFactory = sessionFactory;
    }
    
    public LegacyFetchResolver getLegacyFetchResolver() {
        return this.legacyFetchResolver;
    }
    
    public SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
    
    public int getNumberOfProcessedSelections() {
        return this.sqlSelectionMap.size();
    }
    
    public boolean arePositionalSelectionsAllowed() {
        return this.allowPositionalSelections;
    }
    
    public void disallowPositionalSelections() {
        ResultsLogger.RESULTS_LOGGER.debugf("Disallowing positional selections : %s", this.stateIdentifier);
        this.allowPositionalSelections = false;
    }
    
    public JdbcValuesMetadata getJdbcResultsMetadata() {
        return this.jdbcResultsMetadata;
    }
    
    public Map.Entry<String, NavigablePath> getCurrentRelativePath() {
        return this.relativePathStack.getCurrent();
    }
    
    public void pushExplicitFetchMementoResolver(final Function<String, FetchBuilder> resolver) {
        this.fetchBuilderResolverStack.push(resolver);
    }
    
    public Function<String, FetchBuilder> getCurrentExplicitFetchMementoResolver() {
        return this.fetchBuilderResolverStack.getCurrent();
    }
    
    public Function<String, FetchBuilder> popExplicitFetchMementoResolver() {
        return this.fetchBuilderResolverStack.pop();
    }
    
    public void withExplicitFetchMementoResolver(final Function<String, FetchBuilder> resolver, final Runnable runnable) {
        this.pushExplicitFetchMementoResolver(resolver);
        try {
            runnable.run();
        }
        finally {
            final Function<String, FetchBuilder> popped = this.popExplicitFetchMementoResolver();
            assert popped == resolver;
        }
    }
    
    @Override
    public FromClauseAccessImpl getFromClauseAccess() {
        return this.fromClauseAccess;
    }
    
    @Override
    public DomainResultCreationStateImpl getSqlAstCreationState() {
        return this;
    }
    
    @Override
    public SqlAliasBaseManager getSqlAliasBaseManager() {
        return this.sqlAliasBaseManager;
    }
    
    @Override
    public boolean forceIdentifierSelection() {
        return true;
    }
    
    @Override
    public boolean registerVisitedAssociationKey(final AssociationKey associationKey) {
        return false;
    }
    
    @Override
    public boolean isAssociationKeyVisited(final AssociationKey associationKey) {
        return false;
    }
    
    @Override
    public ModelPart resolveModelPart(final NavigablePath navigablePath) {
        final TableGroup tableGroup = this.fromClauseAccess.findTableGroup(navigablePath);
        if (tableGroup != null) {
            return tableGroup.getModelPart();
        }
        if (navigablePath.getParent() != null) {
            final TableGroup parentTableGroup = this.fromClauseAccess.findTableGroup(navigablePath.getParent());
            if (parentTableGroup != null) {
                return parentTableGroup.getModelPart().findSubPart(navigablePath.getLocalName(), null);
            }
        }
        return null;
    }
    
    @Override
    public DomainResultCreationStateImpl getSqlExpressionResolver() {
        return this.getCurrentProcessingState();
    }
    
    @Override
    public void registerLockMode(final String identificationVariable, final LockMode explicitLockMode) {
        if (this.registeredLockModes == null) {
            this.registeredLockModes = new HashMap<String, LockMode>();
        }
        this.registeredLockModes.put(identificationVariable, explicitLockMode);
    }
    
    public Map<String, LockMode> getRegisteredLockModes() {
        return this.registeredLockModes;
    }
    
    @Override
    public DomainResultCreationStateImpl getCurrentProcessingState() {
        return this;
    }
    
    @Override
    public SqlAstCreationContext getCreationContext() {
        return this.getSessionFactory();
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
    public SqlAstProcessingState getParentState() {
        return null;
    }
    
    @Override
    public Expression resolveSqlExpression(final ColumnReferenceKey key, final Function<SqlAstProcessingState, Expression> creator) {
        final ResultSetMappingSqlSelection existing = this.sqlSelectionMap.get(key);
        if (existing != null) {
            return existing;
        }
        final Expression created = creator.apply(this);
        if (created instanceof ResultSetMappingSqlSelection) {
            this.sqlSelectionMap.put(key, (ResultSetMappingSqlSelection)created);
            this.sqlSelectionConsumer.accept((ResultSetMappingSqlSelection)created);
        }
        else {
            if (created instanceof ColumnReference) {
                final ColumnReference columnReference = (ColumnReference)created;
                final String selectableName = columnReference.getSelectableName();
                int valuesArrayPosition;
                if (this.nestingFetchParent != null) {
                    valuesArrayPosition = this.nestingFetchParent.getReferencedMappingType().getSelectableIndex(selectableName);
                }
                else {
                    final int jdbcPosition = this.jdbcResultsMetadata.resolveColumnPosition(selectableName);
                    valuesArrayPosition = ResultsHelper.jdbcPositionToValuesArrayPosition(jdbcPosition);
                }
                final ResultSetMappingSqlSelection sqlSelection = new ResultSetMappingSqlSelection(valuesArrayPosition, columnReference.getJdbcMapping());
                this.sqlSelectionMap.put(key, sqlSelection);
                this.sqlSelectionConsumer.accept(sqlSelection);
                return sqlSelection;
            }
            if (created instanceof CaseStatementDiscriminatorMappingImpl.CaseStatementDiscriminatorExpression) {
                int valuesArrayPosition2;
                if (this.nestingFetchParent != null) {
                    valuesArrayPosition2 = this.nestingFetchParent.getReferencedMappingType().getSelectableIndex("clazz_");
                }
                else {
                    final int jdbcPosition2 = this.jdbcResultsMetadata.resolveColumnPosition("clazz_");
                    valuesArrayPosition2 = ResultsHelper.jdbcPositionToValuesArrayPosition(jdbcPosition2);
                }
                final ResultSetMappingSqlSelection sqlSelection2 = new ResultSetMappingSqlSelection(valuesArrayPosition2, created.getExpressionType().getSingleJdbcMapping());
                this.sqlSelectionMap.put(key, sqlSelection2);
                this.sqlSelectionConsumer.accept(sqlSelection2);
                return sqlSelection2;
            }
        }
        return created;
    }
    
    @Override
    public SqlSelection resolveSqlSelection(final Expression expression, final JavaType<?> javaType, final FetchParent fetchParent, final TypeConfiguration typeConfiguration) {
        if (expression == null) {
            throw new IllegalArgumentException("Expression cannot be null");
        }
        assert expression instanceof ResultSetMappingSqlSelection;
        return (SqlSelection)expression;
    }
    
    @Override
    public <R> R withNestedFetchParent(final FetchParent fetchParent, final Function<FetchParent, R> action) {
        final FetchParent oldNestingFetchParent = this.nestingFetchParent;
        this.nestingFetchParent = fetchParent;
        final R result = action.apply(fetchParent);
        this.nestingFetchParent = oldNestingFetchParent;
        return result;
    }
    
    @Override
    public Fetch visitIdentifierFetch(final EntityResultGraphNode fetchParent) {
        final EntityValuedModelPart parentModelPart = fetchParent.getEntityValuedModelPart();
        final EntityIdentifierMapping identifierMapping = parentModelPart.getEntityMappingType().getIdentifierMapping();
        final String identifierAttributeName = ResultsHelper.attributeName(identifierMapping);
        final Map.Entry<String, NavigablePath> oldEntry = this.relativePathStack.getCurrent();
        String fullPath;
        if (identifierMapping instanceof NonAggregatedIdentifierMapping) {
            fullPath = ((oldEntry == null) ? "" : oldEntry.getKey());
        }
        else {
            fullPath = ((oldEntry == null) ? identifierAttributeName : ((String)oldEntry.getKey() + "." + identifierAttributeName));
        }
        final Fetchable identifierFetchable = (Fetchable)identifierMapping;
        final FetchBuilder explicitFetchBuilder = this.fetchBuilderResolverStack.getCurrent().apply(fullPath);
        DynamicFetchBuilderLegacy fetchBuilderLegacy;
        if (explicitFetchBuilder == null) {
            fetchBuilderLegacy = this.legacyFetchResolver.resolve(this.fromClauseAccess.findTableGroup(fetchParent.getNavigablePath()).getPrimaryTableReference().getIdentificationVariable(), identifierAttributeName);
        }
        else {
            fetchBuilderLegacy = null;
        }
        final EntityIdentifierNavigablePath fetchPath = new EntityIdentifierNavigablePath(fetchParent.getNavigablePath(), identifierAttributeName);
        final boolean processingKeyFetches = this.processingKeyFetches;
        this.processingKeyFetches = true;
        if (identifierMapping instanceof CompositeIdentifierMapping) {
            this.relativePathStack.push(new AbstractMap.SimpleEntry(fullPath, fetchPath));
        }
        try {
            FetchBuilder fetchBuilder;
            if (explicitFetchBuilder != null) {
                fetchBuilder = explicitFetchBuilder;
            }
            else if (fetchBuilderLegacy == null) {
                fetchBuilder = Builders.implicitFetchBuilder(fetchPath, identifierFetchable, this);
            }
            else {
                fetchBuilder = fetchBuilderLegacy;
            }
            return fetchBuilder.buildFetch(fetchParent, fetchPath, this.jdbcResultsMetadata, (s, s2) -> {
                throw new UnsupportedOperationException();
            }, this);
        }
        finally {
            this.processingKeyFetches = processingKeyFetches;
            if (identifierMapping instanceof CompositeIdentifierMapping) {
                this.relativePathStack.pop();
            }
        }
    }
    
    @Override
    public ImmutableFetchList visitFetches(final FetchParent fetchParent) {
        final FetchableContainer fetchableContainer = fetchParent.getReferencedMappingContainer();
        final ImmutableFetchList.Builder fetches = new ImmutableFetchList.Builder(fetchableContainer);
        final Consumer<Fetchable> fetchableConsumer = this.createFetchableConsumer(fetchParent, fetches);
        fetchableContainer.visitKeyFetchables(fetchableConsumer, null);
        fetchableContainer.visitFetchables(fetchableConsumer, null);
        return fetches.build();
    }
    
    private Consumer<Fetchable> createFetchableConsumer(final FetchParent fetchParent, final ImmutableFetchList.Builder fetches) {
        return fetchable -> {
            if (!(!fetchable.isSelectable())) {
                final String fetchableName = fetchable.getFetchableName();
                AbstractMap.SimpleEntry<String, NavigablePath> currentEntry;
                if (this.relativePathStack.isEmpty()) {
                    new AbstractMap.SimpleEntry(this.getRelativePath("", fetchable), new NavigablePath(fetchableName));
                    final AbstractMap.SimpleEntry simpleEntry;
                    currentEntry = simpleEntry;
                }
                else {
                    final Map.Entry<String, NavigablePath> oldEntry = this.relativePathStack.getCurrent();
                    final String key = oldEntry.getKey();
                    currentEntry = new AbstractMap.SimpleEntry<String, NavigablePath>(this.getRelativePath(key, fetchable), oldEntry.getValue().append(fetchableName));
                }
                final String fullPath = currentEntry.getKey();
                FetchBuilder explicitFetchBuilder = this.fetchBuilderResolverStack.getCurrent().apply(fullPath);
                DynamicFetchBuilderLegacy fetchBuilderLegacy;
                if (explicitFetchBuilder == null) {
                    fetchBuilderLegacy = this.legacyFetchResolver.resolve(this.fromClauseAccess.findTableGroup(fetchParent.getNavigablePath()).getPrimaryTableReference().getIdentificationVariable(), fetchableName);
                }
                else {
                    fetchBuilderLegacy = null;
                }
                if (fetchable instanceof Association && fetchable.getMappedFetchOptions().getTiming() == FetchTiming.DELAYED) {
                    final Association association = (Association)fetchable;
                    final ForeignKeyDescriptor foreignKeyDescriptor = association.getForeignKeyDescriptor();
                    final String partName = ResultsHelper.attributeName(foreignKeyDescriptor.getSide(association.getSideNature().inverse()).getModelPart());
                    if (explicitFetchBuilder == null && fetchBuilderLegacy == null && partName != null) {
                        currentEntry = new AbstractMap.SimpleEntry<String, NavigablePath>((String)currentEntry.getKey() + "." + partName, (Object)currentEntry.getValue().append(partName));
                        explicitFetchBuilder = this.fetchBuilderResolverStack.getCurrent().apply(currentEntry.getKey());
                        if (explicitFetchBuilder == null) {
                            fetchBuilderLegacy = this.legacyFetchResolver.resolve(this.fromClauseAccess.findTableGroup(fetchParent.getNavigablePath()).getPrimaryTableReference().getIdentificationVariable(), fetchableName);
                        }
                    }
                }
                this.relativePathStack.push(currentEntry);
                try {
                    final NavigablePath fetchPath = fetchParent.resolveNavigablePath(fetchable);
                    FetchBuilder fetchBuilder;
                    if (explicitFetchBuilder != null) {
                        fetchBuilder = explicitFetchBuilder;
                    }
                    else if (fetchBuilderLegacy == null) {
                        fetchBuilder = Builders.implicitFetchBuilder(fetchPath, fetchable, this);
                    }
                    else {
                        fetchBuilder = fetchBuilderLegacy;
                    }
                    final Fetch fetch = fetchBuilder.buildFetch(fetchParent, fetchPath, this.jdbcResultsMetadata, (s, s2) -> {
                        throw new UnsupportedOperationException();
                    }, this);
                    fetches.add(fetch);
                }
                finally {
                    this.relativePathStack.pop();
                }
            }
        };
    }
    
    private String getRelativePath(final String oldEntry, final Fetchable fetchable) {
        if (!(fetchable instanceof AttributeMapping) && !(fetchable instanceof SingleAttributeIdentifierMapping) && !(fetchable instanceof BasicValuedCollectionPart)) {
            return oldEntry;
        }
        if (!oldEntry.equals("")) {
            return oldEntry + "." + fetchable.getFetchableName();
        }
        return fetchable.getFetchableName();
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
    
    private static class LegacyFetchResolverImpl implements LegacyFetchResolver
    {
        private final Map<String, Map<String, DynamicFetchBuilderLegacy>> legacyFetchBuilders;
        
        public LegacyFetchResolverImpl(final Map<String, Map<String, DynamicFetchBuilderLegacy>> legacyFetchBuilders) {
            this.legacyFetchBuilders = legacyFetchBuilders;
        }
        
        @Override
        public DynamicFetchBuilderLegacy resolve(final String ownerTableAlias, final String fetchedPartPath) {
            if (this.legacyFetchBuilders == null) {
                return null;
            }
            final Map<String, DynamicFetchBuilderLegacy> fetchBuilders = this.legacyFetchBuilders.get(ownerTableAlias);
            if (fetchBuilders == null) {
                return null;
            }
            return fetchBuilders.get(fetchedPartPath);
        }
    }
}
