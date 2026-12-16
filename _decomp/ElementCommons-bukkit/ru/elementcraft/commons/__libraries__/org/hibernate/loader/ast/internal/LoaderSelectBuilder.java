// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.PluralTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InSubQueryPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.SimpleForeignKeyDescriptor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal.CollectionDomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.AliasCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile.FetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EmbeddedAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.EntityIdentifierNavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityValuedFetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.BiDirectionalFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.OrderByFragment;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InListPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SimpleFromClauseAccessImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoinProducer;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EffectiveEntityGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.JpaMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.StandardEntityGraphTraversalStateImpl;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonAggregatedIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SubselectFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InArrayPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.PredicateContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Restrictable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.EntityGraphTraversalState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class LoaderSelectBuilder
{
    private static final Logger log;
    private final SqlAstCreationContext creationContext;
    private final Loadable loadable;
    private final List<? extends ModelPart> partsToSelect;
    private final List<ModelPart> restrictedParts;
    private final DomainResult<?> cachedDomainResult;
    private final int numberOfKeysToLoad;
    private final boolean forceIdentifierSelection;
    private final LoadQueryInfluencers loadQueryInfluencers;
    private final LockOptions lockOptions;
    private final Consumer<JdbcParameter> jdbcParameterConsumer;
    private final EntityGraphTraversalState entityGraphTraversalState;
    private int fetchDepth;
    private RowCardinality rowCardinality;
    
    public static SelectStatement createSelectByUniqueKey(final Loadable loadable, final List<? extends ModelPart> partsToSelect, final ModelPart restrictedPart, final DomainResult<?> cachedDomainResult, final LoadQueryInfluencers loadQueryInfluencers, final LockOptions lockOptions, final Consumer<JdbcParameter> jdbcParameterConsumer, final SessionFactoryImplementor sessionFactory) {
        final LoaderSelectBuilder process = new LoaderSelectBuilder(sessionFactory, loadable, partsToSelect, Collections.singletonList(restrictedPart), cachedDomainResult, 1, loadQueryInfluencers, lockOptions, determineGraphTraversalState(loadQueryInfluencers, sessionFactory), true, jdbcParameterConsumer);
        return process.generateSelect();
    }
    
    public static SelectStatement createSelectBySingleArrayParameter(final Loadable loadable, final ValuedModelPart restrictedPart, final LoadQueryInfluencers influencers, final LockOptions lockOptions, final JdbcParameter jdbcArrayParameter, final SessionFactoryImplementor sessionFactory) {
        final LoaderSelectBuilder builder = new LoaderSelectBuilder(sessionFactory, loadable, null, (List<ModelPart>)Collections.singletonList(restrictedPart), null, -1, influencers, lockOptions, determineGraphTraversalState(influencers, sessionFactory), true, null);
        final QuerySpec rootQuerySpec = new QuerySpec(true);
        final LoaderSqlAstCreationState sqlAstCreationState = builder.createSqlAstCreationState(rootQuerySpec);
        final NavigablePath rootNavigablePath = new NavigablePath(loadable.getRootPathName());
        final TableGroup rootTableGroup = builder.buildRootTableGroup(rootNavigablePath, rootQuerySpec, sqlAstCreationState);
        final DomainResult<?> domainResult = loadable.createDomainResult(rootNavigablePath, rootTableGroup, null, sqlAstCreationState);
        final List<DomainResult<?>> domainResults = Collections.singletonList(domainResult);
        applyArrayParamRestriction(rootQuerySpec, rootNavigablePath, rootTableGroup, restrictedPart, jdbcArrayParameter, sqlAstCreationState);
        if (loadable instanceof PluralAttributeMapping) {
            final PluralAttributeMapping pluralAttributeMapping = (PluralAttributeMapping)loadable;
            builder.applyFiltering(rootQuerySpec, rootTableGroup, pluralAttributeMapping, sqlAstCreationState);
            builder.applyOrdering(rootQuerySpec, rootTableGroup, pluralAttributeMapping, sqlAstCreationState);
        }
        else {
            builder.applyFiltering(rootQuerySpec, rootTableGroup, (Restrictable)loadable, sqlAstCreationState);
        }
        return new SelectStatement(rootQuerySpec, domainResults);
    }
    
    private static void applyArrayParamRestriction(final QuerySpec rootQuerySpec, final NavigablePath rootNavigablePath, final TableGroup rootTableGroup, final ValuedModelPart restrictedPart, final JdbcParameter jdbcArrayParameter, final LoaderSqlAstCreationState sqlAstCreationState) {
        assert restrictedPart.getJdbcTypeCount() == 1;
        final SqlExpressionResolver sqlExpressionResolver = sqlAstCreationState.getSqlExpressionResolver();
        final SelectableMapping restrictedPartMapping = restrictedPart.getSelectable(0);
        final NavigablePath restrictionPath = rootNavigablePath.append(restrictedPart.getNavigableRole().getNavigableName());
        final TableReference tableReference = rootTableGroup.resolveTableReference(restrictionPath, restrictedPartMapping.getContainingTableExpression());
        final ColumnReference columnRef = (ColumnReference)sqlExpressionResolver.resolveSqlExpression(tableReference, restrictedPartMapping);
        rootQuerySpec.applyPredicate(new InArrayPredicate(columnRef, jdbcArrayParameter));
    }
    
    public static SelectStatement createSelect(final Loadable loadable, final List<? extends ModelPart> partsToSelect, final ModelPart restrictedPart, final DomainResult<?> cachedDomainResult, final int numberOfKeysToLoad, final LoadQueryInfluencers loadQueryInfluencers, final LockOptions lockOptions, final Consumer<JdbcParameter> jdbcParameterConsumer, final SessionFactoryImplementor sessionFactory) {
        final LoaderSelectBuilder process = new LoaderSelectBuilder(sessionFactory, loadable, partsToSelect, restrictedPart, cachedDomainResult, numberOfKeysToLoad, loadQueryInfluencers, lockOptions, jdbcParameterConsumer);
        return process.generateSelect();
    }
    
    public static SelectStatement createSelect(final Loadable loadable, final List<? extends ModelPart> partsToSelect, final List<ModelPart> restrictedParts, final DomainResult<?> cachedDomainResult, final int numberOfKeysToLoad, final LoadQueryInfluencers loadQueryInfluencers, final LockOptions lockOptions, final Consumer<JdbcParameter> jdbcParameterConsumer, final SessionFactoryImplementor sessionFactory) {
        final LoaderSelectBuilder process = new LoaderSelectBuilder(sessionFactory, loadable, partsToSelect, restrictedParts, cachedDomainResult, numberOfKeysToLoad, loadQueryInfluencers, lockOptions, jdbcParameterConsumer);
        return process.generateSelect();
    }
    
    static SelectStatement createSelect(final Loadable loadable, final List<ModelPart> partsToSelect, final boolean forceIdentifierSelection, final List<ModelPart> restrictedParts, final DomainResult<?> cachedDomainResult, final int numberOfKeysToLoad, final LoadQueryInfluencers loadQueryInfluencers, final LockOptions lockOptions, final Consumer<JdbcParameter> jdbcParameterConsumer, final SessionFactoryImplementor sessionFactory) {
        final LoaderSelectBuilder process = new LoaderSelectBuilder(sessionFactory, loadable, partsToSelect, restrictedParts, cachedDomainResult, numberOfKeysToLoad, loadQueryInfluencers, lockOptions, determineGraphTraversalState(loadQueryInfluencers, sessionFactory), forceIdentifierSelection, jdbcParameterConsumer);
        return process.generateSelect();
    }
    
    public static SelectStatement createSubSelectFetchSelect(final PluralAttributeMapping attributeMapping, final SubselectFetch subselect, final DomainResult<?> cachedDomainResult, final LoadQueryInfluencers loadQueryInfluencers, final LockOptions lockOptions, final Consumer<JdbcParameter> jdbcParameterConsumer, final SessionFactoryImplementor sessionFactory) {
        final LoaderSelectBuilder process = new LoaderSelectBuilder(sessionFactory, attributeMapping, null, attributeMapping.getKeyDescriptor(), cachedDomainResult, -1, loadQueryInfluencers, lockOptions, jdbcParameterConsumer);
        return process.generateSelect(subselect);
    }
    
    private LoaderSelectBuilder(final SqlAstCreationContext creationContext, final Loadable loadable, final List<? extends ModelPart> partsToSelect, final List<ModelPart> restrictedParts, final DomainResult<?> cachedDomainResult, final int numberOfKeysToLoad, final LoadQueryInfluencers loadQueryInfluencers, final LockOptions lockOptions, final EntityGraphTraversalState entityGraphTraversalState, final boolean forceIdentifierSelection, final Consumer<JdbcParameter> jdbcParameterConsumer) {
        this.rowCardinality = RowCardinality.SINGLE;
        this.creationContext = creationContext;
        this.loadable = loadable;
        this.partsToSelect = partsToSelect;
        this.restrictedParts = restrictedParts;
        this.cachedDomainResult = cachedDomainResult;
        this.numberOfKeysToLoad = numberOfKeysToLoad;
        this.loadQueryInfluencers = loadQueryInfluencers;
        this.lockOptions = lockOptions;
        this.entityGraphTraversalState = entityGraphTraversalState;
        this.forceIdentifierSelection = forceIdentifierSelection;
        this.jdbcParameterConsumer = jdbcParameterConsumer;
        if (loadable instanceof PluralAttributeMapping) {
            final PluralAttributeMapping pluralAttributeMapping = (PluralAttributeMapping)loadable;
            if (pluralAttributeMapping.getMappedType().getCollectionSemantics().getCollectionClassification() == CollectionClassification.BAG) {
                this.rowCardinality = RowCardinality.BAG;
            }
        }
    }
    
    private LoaderSelectBuilder(final SqlAstCreationContext creationContext, final Loadable loadable, final List<? extends ModelPart> partsToSelect, final List<ModelPart> restrictedParts, final DomainResult<?> cachedDomainResult, final int numberOfKeysToLoad, final LoadQueryInfluencers loadQueryInfluencers, final LockOptions lockOptions, final Consumer<JdbcParameter> jdbcParameterConsumer) {
        this(creationContext, loadable, partsToSelect, restrictedParts, cachedDomainResult, numberOfKeysToLoad, loadQueryInfluencers, (lockOptions != null) ? lockOptions : LockOptions.NONE, determineGraphTraversalState(loadQueryInfluencers, creationContext.getSessionFactory()), determineWhetherToForceIdSelection(numberOfKeysToLoad, restrictedParts), jdbcParameterConsumer);
    }
    
    private LoaderSelectBuilder(final SqlAstCreationContext creationContext, final Loadable loadable, final List<? extends ModelPart> partsToSelect, final ModelPart restrictedPart, final DomainResult<?> cachedDomainResult, final int numberOfKeysToLoad, final LoadQueryInfluencers loadQueryInfluencers, final LockOptions lockOptions, final Consumer<JdbcParameter> jdbcParameterConsumer) {
        this(creationContext, loadable, partsToSelect, Collections.singletonList(restrictedPart), cachedDomainResult, numberOfKeysToLoad, loadQueryInfluencers, lockOptions, jdbcParameterConsumer);
    }
    
    private static boolean determineWhetherToForceIdSelection(final int numberOfKeysToLoad, final List<ModelPart> restrictedParts) {
        if (numberOfKeysToLoad > 1) {
            return true;
        }
        if (restrictedParts.size() == 1) {
            final ModelPart restrictedPart = restrictedParts.get(0);
            if (Objects.equals(restrictedPart.getPartName(), "{natural-id}")) {
                return true;
            }
        }
        for (final ModelPart restrictedPart2 : restrictedParts) {
            if (restrictedPart2 instanceof ForeignKeyDescriptor || restrictedPart2 instanceof NonAggregatedIdentifierMapping) {
                return true;
            }
        }
        return false;
    }
    
    private static EntityGraphTraversalState determineGraphTraversalState(final LoadQueryInfluencers loadQueryInfluencers, final SessionFactoryImplementor sessionFactory) {
        if (loadQueryInfluencers != null) {
            final EffectiveEntityGraph effectiveEntityGraph = loadQueryInfluencers.getEffectiveEntityGraph();
            if (effectiveEntityGraph != null) {
                final GraphSemantic graphSemantic = effectiveEntityGraph.getSemantic();
                final RootGraphImplementor<?> rootGraphImplementor = effectiveEntityGraph.getGraph();
                if (graphSemantic != null && rootGraphImplementor != null) {
                    return new StandardEntityGraphTraversalStateImpl(graphSemantic, rootGraphImplementor, sessionFactory.getJpaMetamodel());
                }
            }
        }
        return null;
    }
    
    private SelectStatement generateSelect() {
        final NavigablePath rootNavigablePath = new NavigablePath(this.loadable.getRootPathName());
        final QuerySpec rootQuerySpec = new QuerySpec(true);
        final LoaderSqlAstCreationState sqlAstCreationState = this.createSqlAstCreationState(rootQuerySpec);
        final TableGroup rootTableGroup = this.buildRootTableGroup(rootNavigablePath, rootQuerySpec, sqlAstCreationState);
        List<DomainResult<?>> domainResults;
        if (this.partsToSelect != null && !this.partsToSelect.isEmpty()) {
            domainResults = this.buildRequestedDomainResults(rootNavigablePath, sqlAstCreationState, rootTableGroup);
        }
        else if (this.cachedDomainResult != null) {
            domainResults = Collections.singletonList(this.cachedDomainResult);
        }
        else {
            final DomainResult<?> domainResult = this.loadable.createDomainResult(rootNavigablePath, rootTableGroup, null, sqlAstCreationState);
            domainResults = Collections.singletonList(domainResult);
        }
        for (final ModelPart restrictedPart : this.restrictedParts) {
            final int numberOfRestrictionColumns = restrictedPart.getJdbcTypeCount();
            this.applyRestriction(rootQuerySpec, rootNavigablePath, rootTableGroup, restrictedPart, numberOfRestrictionColumns, this.jdbcParameterConsumer, sqlAstCreationState);
        }
        if (this.loadable instanceof PluralAttributeMapping) {
            final PluralAttributeMapping pluralAttributeMapping = (PluralAttributeMapping)this.loadable;
            this.applyFiltering(rootQuerySpec, rootTableGroup, pluralAttributeMapping, sqlAstCreationState);
            this.applyOrdering(rootQuerySpec, rootTableGroup, pluralAttributeMapping, sqlAstCreationState);
        }
        else {
            this.applyFiltering(rootQuerySpec, rootTableGroup, (Restrictable)this.loadable, sqlAstCreationState);
        }
        return new SelectStatement(rootQuerySpec, domainResults);
    }
    
    private List<DomainResult<?>> buildRequestedDomainResults(final NavigablePath rootNavigablePath, final LoaderSqlAstCreationState sqlAstCreationState, final TableGroup rootTableGroup) {
        final List<DomainResult<?>> domainResults = new ArrayList<DomainResult<?>>(this.partsToSelect.size());
        for (final ModelPart part : this.partsToSelect) {
            final NavigablePath navigablePath = rootNavigablePath.append(part.getPartName());
            TableGroup tableGroup;
            if (part instanceof TableGroupJoinProducer) {
                final TableGroupJoinProducer tableGroupJoinProducer = (TableGroupJoinProducer)part;
                final TableGroupJoin tableGroupJoin = tableGroupJoinProducer.createTableGroupJoin(navigablePath, rootTableGroup, null, null, SqlAstJoinType.LEFT, true, false, sqlAstCreationState);
                rootTableGroup.addTableGroupJoin(tableGroupJoin);
                tableGroup = tableGroupJoin.getJoinedGroup();
                sqlAstCreationState.getFromClauseAccess().registerTableGroup(navigablePath, tableGroup);
                this.registerPluralTableGroupParts(sqlAstCreationState.getFromClauseAccess(), tableGroup);
            }
            else {
                tableGroup = rootTableGroup;
            }
            domainResults.add(part.createDomainResult(navigablePath, tableGroup, null, sqlAstCreationState));
        }
        return domainResults;
    }
    
    private TableGroup buildRootTableGroup(final NavigablePath rootNavigablePath, final QuerySpec rootQuerySpec, final LoaderSqlAstCreationState sqlAstCreationState) {
        final TableGroup rootTableGroup = this.loadable.createRootTableGroup(true, rootNavigablePath, null, null, () -> {
            Objects.requireNonNull(rootQuerySpec);
            return rootQuerySpec::applyPredicate;
        }, sqlAstCreationState);
        rootQuerySpec.getFromClause().addRoot(rootTableGroup);
        sqlAstCreationState.getFromClauseAccess().registerTableGroup(rootNavigablePath, rootTableGroup);
        this.registerPluralTableGroupParts(sqlAstCreationState.getFromClauseAccess(), rootTableGroup);
        return rootTableGroup;
    }
    
    private LoaderSqlAstCreationState createSqlAstCreationState(final QuerySpec rootQuerySpec) {
        return new LoaderSqlAstCreationState(rootQuerySpec, new SqlAliasBaseManager(), new SimpleFromClauseAccessImpl(), this.lockOptions, this::visitFetches, this.forceIdentifierSelection, this.loadQueryInfluencers, this.creationContext);
    }
    
    private void applyRestriction(final QuerySpec rootQuerySpec, final NavigablePath rootNavigablePath, final TableGroup rootTableGroup, final ModelPart restrictedPart, final int numberColumns, final Consumer<JdbcParameter> jdbcParameterConsumer, final LoaderSqlAstCreationState sqlAstCreationState) {
        final SqlExpressionResolver sqlExpressionResolver = sqlAstCreationState.getSqlExpressionResolver();
        final NavigablePath navigablePath = rootNavigablePath.append(restrictedPart.getNavigableRole().getNavigableName());
        if (numberColumns == 1) {
            restrictedPart.forEachSelectable((columnIndex, selection) -> {
                final TableReference tableReference = rootTableGroup.resolveTableReference(navigablePath, selection.getContainingTableExpression());
                final ColumnReference columnRef = (ColumnReference)sqlExpressionResolver.resolveSqlExpression(tableReference, selection);
                if (this.numberOfKeysToLoad == 1) {
                    final JdbcParameter jdbcParameter2 = new JdbcParameterImpl(selection.getJdbcMapping());
                    jdbcParameterConsumer.accept(jdbcParameter2);
                    rootQuerySpec.applyPredicate(new ComparisonPredicate(columnRef, ComparisonOperator.EQUAL, jdbcParameter2));
                }
                else {
                    final InListPredicate predicate2 = new InListPredicate(columnRef);
                    for (int k = 0; k < this.numberOfKeysToLoad; ++k) {
                        for (int l = 0; l < numberColumns; ++l) {
                            final JdbcParameter jdbcParameter3 = new JdbcParameterImpl(columnRef.getJdbcMapping());
                            jdbcParameterConsumer.accept(jdbcParameter3);
                            predicate2.addExpression(jdbcParameter3);
                        }
                    }
                    rootQuerySpec.applyPredicate(predicate2);
                }
            });
        }
        else {
            final List<ColumnReference> columnReferences = new ArrayList<ColumnReference>(numberColumns);
            restrictedPart.forEachSelectable((columnIndex, selection) -> {
                final TableReference tableReference2 = rootTableGroup.resolveTableReference(navigablePath, selection.getContainingTableExpression());
                columnReferences.add(sqlExpressionResolver.resolveSqlExpression(tableReference2, selection));
                return;
            });
            final SqlTuple tuple = new SqlTuple(columnReferences, restrictedPart);
            final InListPredicate predicate = new InListPredicate(tuple);
            for (int i = 0; i < this.numberOfKeysToLoad; ++i) {
                final List<JdbcParameter> tupleParams = new ArrayList<JdbcParameter>(numberColumns);
                for (int j = 0; j < numberColumns; ++j) {
                    final ColumnReference columnReference = columnReferences.get(j);
                    final JdbcParameter jdbcParameter = new JdbcParameterImpl(columnReference.getJdbcMapping());
                    jdbcParameterConsumer.accept(jdbcParameter);
                    tupleParams.add(jdbcParameter);
                }
                final SqlTuple paramTuple = new SqlTuple(tupleParams, restrictedPart);
                predicate.addExpression(paramTuple);
            }
            rootQuerySpec.applyPredicate(predicate);
        }
    }
    
    private void applyFiltering(final QuerySpec querySpec, final TableGroup tableGroup, final PluralAttributeMapping pluralAttributeMapping, final SqlAstCreationState astCreationState) {
        assert tableGroup.getNavigablePath().getParent() == null;
        Objects.requireNonNull(querySpec);
        pluralAttributeMapping.applyBaseRestrictions(querySpec::applyPredicate, tableGroup, true, this.loadQueryInfluencers.getEnabledFilters(), false, null, astCreationState);
        Objects.requireNonNull(querySpec);
        pluralAttributeMapping.applyBaseManyToManyRestrictions(querySpec::applyPredicate, tableGroup, true, this.loadQueryInfluencers.getEnabledFilters(), null, astCreationState);
    }
    
    private void applyFiltering(final PredicateContainer predicateContainer, final TableGroup tableGroup, final Restrictable restrictable, final SqlAstCreationState astCreationState) {
        Objects.requireNonNull(predicateContainer);
        restrictable.applyBaseRestrictions(predicateContainer::applyPredicate, tableGroup, true, this.loadQueryInfluencers.getEnabledFilters(), true, null, astCreationState);
    }
    
    private void applyOrdering(final QuerySpec querySpec, final TableGroup tableGroup, final PluralAttributeMapping pluralAttributeMapping, final SqlAstCreationState astCreationState) {
        if (pluralAttributeMapping.getOrderByFragment() != null) {
            this.applyOrdering(querySpec, tableGroup, pluralAttributeMapping.getOrderByFragment(), astCreationState);
        }
        if (pluralAttributeMapping.getManyToManyOrderByFragment() != null) {
            this.applyOrdering(querySpec, tableGroup, pluralAttributeMapping.getManyToManyOrderByFragment(), astCreationState);
        }
    }
    
    private void applyOrdering(final QuerySpec querySpec, final TableGroup tableGroup, final OrderByFragment orderByFragment, final SqlAstCreationState astCreationState) {
        orderByFragment.apply(querySpec, tableGroup, astCreationState);
    }
    
    private ImmutableFetchList visitFetches(final FetchParent fetchParent, final LoaderSqlAstCreationState creationState) {
        if (LoaderSelectBuilder.log.isTraceEnabled()) {
            LoaderSelectBuilder.log.tracef("Starting visitation of FetchParent's Fetchables : %s", fetchParent.getNavigablePath());
        }
        final ImmutableFetchList.Builder fetches = new ImmutableFetchList.Builder(fetchParent.getReferencedMappingContainer());
        final FetchableConsumer processor = this.createFetchableConsumer(fetchParent, creationState, fetches);
        final FetchableContainer referencedMappingContainer = fetchParent.getReferencedMappingContainer();
        if (fetchParent.getNavigablePath().getParent() != null) {
            for (int size = referencedMappingContainer.getNumberOfKeyFetchables(), i = 0; i < size; ++i) {
                processor.accept(referencedMappingContainer.getKeyFetchable(i), true, false);
            }
        }
        final int size = referencedMappingContainer.getNumberOfFetchables();
        List<Fetchable> bagFetchables = null;
        for (int j = 0; j < size; ++j) {
            final Fetchable fetchable = referencedMappingContainer.getFetchable(j);
            if (this.isBag(fetchable)) {
                if (bagFetchables == null) {
                    bagFetchables = new ArrayList<Fetchable>();
                }
                bagFetchables.add(fetchable);
            }
            else {
                processor.accept(fetchable, false, false);
            }
        }
        if (bagFetchables != null) {
            for (final Fetchable fetchable : bagFetchables) {
                processor.accept(fetchable, false, true);
            }
        }
        return fetches.build();
    }
    
    private boolean isBag(final Fetchable fetchable) {
        return this.isPluralAttributeMapping(fetchable) && ((PluralAttributeMapping)fetchable).getMappedType().getCollectionSemantics().getCollectionClassification() == CollectionClassification.BAG;
    }
    
    private boolean isPluralAttributeMapping(final Fetchable fetchable) {
        final AttributeMapping attributeMapping = fetchable.asAttributeMapping();
        return attributeMapping != null && attributeMapping.isPluralAttributeMapping();
    }
    
    private FetchableConsumer createFetchableConsumer(final FetchParent fetchParent, final LoaderSqlAstCreationState creationState, final ImmutableFetchList.Builder fetches) {
        return (fetchable, isKeyFetchable, isABag) -> {
            if (!(!fetchable.isSelectable())) {
                NavigablePath fetchablePath;
                if (isKeyFetchable) {
                    EntityIdentifierMapping identifierMapping;
                    if (fetchParent instanceof BiDirectionalFetch) {
                        final BiDirectionalFetch parentAsBiDirectionalFetch = (BiDirectionalFetch)fetchParent;
                        final Fetchable biDirectionalFetchedMapping = parentAsBiDirectionalFetch.getFetchedMapping();
                        if (biDirectionalFetchedMapping instanceof EntityValuedFetchable) {
                            identifierMapping = ((EntityValuedFetchable)biDirectionalFetchedMapping).getEntityMappingType().getIdentifierMapping();
                        }
                        else {
                            identifierMapping = null;
                        }
                    }
                    else {
                        final FetchableContainer fetchableContainer = fetchParent.getReferencedMappingContainer();
                        if (fetchableContainer instanceof EntityValuedModelPart) {
                            final EntityValuedModelPart entityValuedModelPart = (EntityValuedModelPart)fetchableContainer;
                            identifierMapping = entityValuedModelPart.getEntityMappingType().getIdentifierMapping();
                        }
                        else {
                            identifierMapping = null;
                        }
                    }
                    if (identifierMapping != null) {
                        fetchablePath = new EntityIdentifierNavigablePath(fetchParent.getNavigablePath(), ResultsHelper.attributeName(identifierMapping));
                    }
                    else {
                        fetchablePath = fetchParent.resolveNavigablePath(fetchable);
                    }
                }
                else {
                    fetchablePath = fetchParent.resolveNavigablePath(fetchable);
                }
                FetchTiming fetchTiming = fetchable.getMappedFetchOptions().getTiming();
                boolean joined = fetchable.getMappedFetchOptions().getStyle() == FetchStyle.JOIN;
                boolean explicitFetch = false;
                EntityGraphTraversalState.TraversalResult traversalResult = null;
                final boolean isFetchablePluralAttributeMapping = isABag || this.isPluralAttributeMapping(fetchable);
                final Integer maximumFetchDepth = this.creationContext.getMaximumFetchDepth();
                if (!(fetchable instanceof CollectionPart)) {
                    if (this.entityGraphTraversalState != null) {
                        traversalResult = this.entityGraphTraversalState.traverse(fetchParent, fetchable, isKeyFetchable);
                        final EntityGraphTraversalState.FetchStrategy fetchStrategy = traversalResult.getFetchStrategy();
                        if (fetchStrategy != null) {
                            fetchTiming = fetchStrategy.getFetchTiming();
                            joined = fetchStrategy.isJoined();
                            explicitFetch = this.shouldExplicitFetch(maximumFetchDepth, fetchable, creationState);
                        }
                    }
                    else if (this.loadQueryInfluencers.hasEnabledFetchProfiles()) {
                        if (fetchTiming != FetchTiming.IMMEDIATE || fetchable.incrementFetchDepth()) {
                            final String fetchableRole = fetchable.getNavigableRole().getFullPath();
                            this.loadQueryInfluencers.getEnabledFetchProfileNames().iterator();
                            final Iterator iterator;
                            while (iterator.hasNext()) {
                                final String enabledFetchProfileName = iterator.next();
                                final FetchProfile enabledFetchProfile = this.creationContext.getSessionFactory().getFetchProfile(enabledFetchProfileName);
                                final Fetch profileFetch = enabledFetchProfile.getFetchByRole(fetchableRole);
                                if (profileFetch != null) {
                                    fetchTiming = profileFetch.getTiming();
                                    joined = (joined || profileFetch.getMethod() == FetchStyle.JOIN);
                                    explicitFetch = this.shouldExplicitFetch(maximumFetchDepth, fetchable, creationState);
                                }
                            }
                        }
                    }
                    else if (this.loadQueryInfluencers.getEnabledCascadingFetchProfile() != null) {
                        final CascadeStyle cascadeStyle = (fetchable.asAttributeMapping() != null) ? fetchable.asAttributeMapping().getAttributeMetadata().getCascadeStyle() : null;
                        final CascadingAction cascadingAction = this.loadQueryInfluencers.getEnabledCascadingFetchProfile().getCascadingAction();
                        if (cascadeStyle == null || cascadeStyle.doCascade(cascadingAction)) {
                            fetchTiming = FetchTiming.IMMEDIATE;
                            joined = (!isFetchablePluralAttributeMapping || this.rowCardinality == RowCardinality.SINGLE);
                        }
                    }
                }
                if (joined && isFetchablePluralAttributeMapping) {
                    switch (this.rowCardinality) {
                        case SET: {
                            joined = !isABag;
                            break;
                        }
                        case BAG: {
                            joined = false;
                            break;
                        }
                    }
                }
                try {
                    if (fetchable.incrementFetchDepth()) {
                        ++this.fetchDepth;
                    }
                    if (!explicitFetch && !creationState.isResolvingCircularFetch()) {
                        final ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch biDirectionalFetch = fetchable.resolveCircularFetch(fetchablePath, fetchParent, fetchTiming, creationState);
                        if (biDirectionalFetch != null) {
                            fetches.add(biDirectionalFetch);
                            return;
                        }
                    }
                    if (maximumFetchDepth != null) {
                        if (this.fetchDepth == maximumFetchDepth + 1) {
                            joined = false;
                        }
                        else if (this.fetchDepth > maximumFetchDepth + 1 && fetchable.asBasicValuedModelPart() == null && !(fetchable instanceof EmbeddedAttributeMapping)) {
                            joined = false;
                        }
                    }
                    if (joined && isFetchablePluralAttributeMapping) {
                        this.rowCardinality = (isABag ? RowCardinality.BAG : RowCardinality.SET);
                    }
                    final ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch fetch = fetchParent.generateFetchableFetch(fetchable, fetchablePath, fetchTiming, joined, null, creationState);
                    fetches.add(fetch);
                }
                finally {
                    if (fetchable.incrementFetchDepth()) {
                        --this.fetchDepth;
                    }
                    if (this.entityGraphTraversalState != null && traversalResult != null) {
                        this.entityGraphTraversalState.backtrack(traversalResult);
                    }
                }
            }
        };
    }
    
    private boolean shouldExplicitFetch(final Integer maxFetchDepth, final Fetchable fetchable, final LoaderSqlAstCreationState creationState) {
        if (maxFetchDepth == null) {
            if (fetchable instanceof ToOneAttributeMapping) {
                return !creationState.isAssociationKeyVisited(((ToOneAttributeMapping)fetchable).getForeignKeyDescriptor().getAssociationKey());
            }
            if (fetchable instanceof PluralAttributeMapping) {
                return !creationState.isAssociationKeyVisited(((PluralAttributeMapping)fetchable).getKeyDescriptor().getAssociationKey());
            }
        }
        return true;
    }
    
    private SelectStatement generateSelect(final SubselectFetch subselect) {
        assert this.loadable instanceof PluralAttributeMapping;
        final PluralAttributeMapping attributeMapping = (PluralAttributeMapping)this.loadable;
        final QuerySpec rootQuerySpec = new QuerySpec(true);
        final NavigablePath rootNavigablePath = new NavigablePath(this.loadable.getRootPathName());
        final Map<String, TableReference> tableReferences = AliasCollector.getTableReferences(subselect.getLoadingSqlAst());
        final LoaderSqlAstCreationState sqlAstCreationState = new LoaderSqlAstCreationState(rootQuerySpec, new SqlAliasBaseManager(tableReferences.keySet()), new SimpleFromClauseAccessImpl(), this.lockOptions, this::visitFetches, this.numberOfKeysToLoad > 1, this.loadQueryInfluencers, this.creationContext);
        final TableGroup rootTableGroup = this.buildRootTableGroup(rootNavigablePath, rootQuerySpec, sqlAstCreationState);
        this.applySubSelectRestriction(rootQuerySpec, rootTableGroup, subselect, sqlAstCreationState);
        this.applyFiltering(rootQuerySpec, rootTableGroup, attributeMapping, sqlAstCreationState);
        this.applyOrdering(rootQuerySpec, rootTableGroup, attributeMapping, sqlAstCreationState);
        return new SelectStatement(rootQuerySpec, (List<DomainResult<?>>)Collections.singletonList(new CollectionDomainResult(rootNavigablePath, attributeMapping, null, rootTableGroup, sqlAstCreationState)));
    }
    
    private void applySubSelectRestriction(final QuerySpec querySpec, final TableGroup rootTableGroup, final SubselectFetch subselect, final LoaderSqlAstCreationState sqlAstCreationState) {
        assert this.loadable instanceof PluralAttributeMapping;
        final PluralAttributeMapping attributeMapping = (PluralAttributeMapping)this.loadable;
        final ForeignKeyDescriptor fkDescriptor = attributeMapping.getKeyDescriptor();
        Expression fkExpression;
        if (!fkDescriptor.isEmbedded()) {
            assert fkDescriptor instanceof SimpleForeignKeyDescriptor;
            final SimpleForeignKeyDescriptor simpleFkDescriptor = (SimpleForeignKeyDescriptor)fkDescriptor;
            final TableReference tableReference = rootTableGroup.resolveTableReference(null, fkDescriptor, simpleFkDescriptor.getContainingTableExpression());
            fkExpression = sqlAstCreationState.getSqlExpressionResolver().resolveSqlExpression(tableReference, simpleFkDescriptor);
        }
        else {
            final List<ColumnReference> columnReferences = new ArrayList<ColumnReference>(fkDescriptor.getJdbcTypeCount());
            fkDescriptor.forEachSelectable((columnIndex, selection) -> {
                final TableReference tableReference2 = rootTableGroup.resolveTableReference(null, fkDescriptor, selection.getContainingTableExpression());
                columnReferences.add(sqlAstCreationState.getSqlExpressionResolver().resolveSqlExpression(tableReference2, selection));
                return;
            });
            fkExpression = new SqlTuple(columnReferences, fkDescriptor);
        }
        querySpec.applyPredicate(new InSubQueryPredicate(fkExpression, this.generateSubSelect(attributeMapping, subselect, sqlAstCreationState), false));
    }
    
    private QueryPart generateSubSelect(final PluralAttributeMapping attributeMapping, final SubselectFetch subselect, final LoaderSqlAstCreationState creationState) {
        final ForeignKeyDescriptor fkDescriptor = attributeMapping.getKeyDescriptor();
        final QuerySpec subQuery = new QuerySpec(false);
        final QuerySpec loadingSqlAst = subselect.getLoadingSqlAst();
        final TableGroup ownerTableGroup = subselect.getOwnerTableGroup();
        final FromClause fromClause = loadingSqlAst.getFromClause();
        final FromClause fromClause2 = subQuery.getFromClause();
        Objects.requireNonNull(fromClause2);
        fromClause.visitRoots(fromClause2::addRoot);
        final SqlExpressionResolver sqlExpressionResolver = creationState.getSqlExpressionResolver();
        fkDescriptor.visitTargetSelectables((valuesPosition, selection) -> {
            final TableReference tableReference = ownerTableGroup.resolveTableReference(null, fkDescriptor, selection.getContainingTableExpression());
            final Expression expression = sqlExpressionResolver.resolveSqlExpression(tableReference, selection);
            subQuery.getSelectClause().addSqlSelection(new SqlSelectionImpl(valuesPosition, expression));
            return;
        });
        subQuery.applyPredicate(loadingSqlAst.getWhereClauseRestrictions());
        return subQuery;
    }
    
    private void registerPluralTableGroupParts(final FromClauseAccess fromClauseAccess, final TableGroup tableGroup) {
        if (tableGroup instanceof PluralTableGroup) {
            final PluralTableGroup pluralTableGroup = (PluralTableGroup)tableGroup;
            if (pluralTableGroup.getElementTableGroup() != null) {
                fromClauseAccess.registerTableGroup(pluralTableGroup.getElementTableGroup().getNavigablePath(), pluralTableGroup.getElementTableGroup());
            }
            if (pluralTableGroup.getIndexTableGroup() != null) {
                fromClauseAccess.registerTableGroup(pluralTableGroup.getIndexTableGroup().getNavigablePath(), pluralTableGroup.getIndexTableGroup());
            }
        }
    }
    
    static {
        log = Logger.getLogger(LoaderSelectBuilder.class);
    }
    
    private enum RowCardinality
    {
        SINGLE, 
        SET, 
        BAG;
    }
    
    @FunctionalInterface
    private interface FetchableConsumer
    {
        void accept(final Fetchable p0, final boolean p1, final boolean p2);
    }
}
