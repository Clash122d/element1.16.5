// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmJdbcExecutionContextAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerArrayImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerSingularReturnImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmTranslation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmParameterMappingModelResolutionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.JdbcParameterBySqmParameterAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmQuerySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.SqlAstQueryPartProcessingStateImpl;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDeleteOrUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class MatchingIdSelectionHelper
{
    private static final Logger log;
    
    public static SelectStatement generateMatchingIdSelectStatement(final EntityMappingType targetEntityDescriptor, final SqmDeleteOrUpdateStatement sqmStatement, final boolean queryRoot, final Predicate restriction, final MultiTableSqmMutationConverter sqmConverter, final DomainQueryExecutionContext executionContext, final SessionFactoryImplementor sessionFactory) {
        final EntityDomainType entityDomainType = sqmStatement.getTarget().getModel();
        if (MatchingIdSelectionHelper.log.isTraceEnabled()) {
            MatchingIdSelectionHelper.log.tracef("Starting generation of entity-id SQM selection - %s", entityDomainType.getHibernateEntityName());
        }
        final QuerySpec idSelectionQuery = new QuerySpec(queryRoot, 1);
        idSelectionQuery.applyPredicate(restriction);
        final TableGroup mutatingTableGroup = sqmConverter.getMutatingTableGroup();
        idSelectionQuery.getFromClause().addRoot(mutatingTableGroup);
        final List<DomainResult<?>> domainResults = new ArrayList<DomainResult<?>>();
        final Stack<SqlAstProcessingState> processingStateStack = sqmConverter.getProcessingStateStack();
        final QuerySpec queryPart = idSelectionQuery;
        final SqlAstProcessingState currentProcessingState = sqmConverter.getCurrentProcessingState();
        final SqlAstCreationState sqlAstCreationState = sqmConverter.getSqlAstCreationState();
        final Stack<Clause> currentClauseStack = sqmConverter.getCurrentClauseStack();
        Objects.requireNonNull(currentClauseStack);
        processingStateStack.push(new SqlAstQueryPartProcessingStateImpl(queryPart, currentProcessingState, sqlAstCreationState, (Supplier<Clause>)currentClauseStack::getCurrent, false));
        targetEntityDescriptor.getIdentifierMapping().applySqlSelections(mutatingTableGroup.getNavigablePath(), mutatingTableGroup, sqmConverter, (selection, jdbcMapping) -> domainResults.add(new BasicResult(selection.getValuesArrayPosition(), null, jdbcMapping)));
        sqmConverter.getProcessingStateStack().pop();
        final EntityPersister entityPersister = targetEntityDescriptor.getEntityPersister();
        final QuerySpec obj = idSelectionQuery;
        Objects.requireNonNull(obj);
        entityPersister.applyBaseRestrictions(obj::applyPredicate, mutatingTableGroup, true, executionContext.getSession().getLoadQueryInfluencers().getEnabledFilters(), false, null, sqmConverter);
        return new SelectStatement(idSelectionQuery, domainResults);
    }
    
    public static SqmSelectStatement<?> generateMatchingIdSelectStatement(final SqmDeleteOrUpdateStatement<?> sqmStatement, final EntityMappingType entityDescriptor) {
        final NodeBuilder nodeBuilder = sqmStatement.nodeBuilder();
        final SqmQuerySpec<Object[]> sqmQuerySpec = new SqmQuerySpec<Object[]>(nodeBuilder);
        sqmQuerySpec.setFromClause(new SqmFromClause(1));
        sqmQuerySpec.addRoot(sqmStatement.getTarget());
        sqmQuerySpec.setSelectClause(new SqmSelectClause(false, 1, sqmQuerySpec.nodeBuilder()));
        entityDescriptor.getIdentifierMapping().forEachSelectable(0, (selectionIndex, selectableMapping) -> sqmQuerySpec.getSelectClause().addSelection(SelectableMappingExpressionConverter.forSelectableMapping(sqmStatement.getTarget(), selectableMapping)));
        sqmQuerySpec.setWhereClause(sqmStatement.getWhereClause());
        return new SqmSelectStatement<Object>(sqmQuerySpec, Object[].class, SqmQuerySource.CRITERIA, nodeBuilder);
    }
    
    public static QuerySpec generateMatchingIdSelectQuery(final EntityMappingType targetEntityDescriptor, final SqmDeleteOrUpdateStatement sqmStatement, final DomainParameterXref domainParameterXref, final Predicate restriction, final MultiTableSqmMutationConverter sqmConverter, final SessionFactoryImplementor sessionFactory) {
        final EntityDomainType entityDomainType = sqmStatement.getTarget().getModel();
        if (MatchingIdSelectionHelper.log.isTraceEnabled()) {
            MatchingIdSelectionHelper.log.tracef("Starting generation of entity-id SQM selection - %s", entityDomainType.getHibernateEntityName());
        }
        final QuerySpec idSelectionQuery = new QuerySpec(true, 1);
        final TableGroup mutatingTableGroup = sqmConverter.getMutatingTableGroup();
        idSelectionQuery.getFromClause().addRoot(mutatingTableGroup);
        targetEntityDescriptor.getIdentifierMapping().forEachSelectable((position, selection) -> {
            final TableReference tableReference = mutatingTableGroup.resolveTableReference(mutatingTableGroup.getNavigablePath(), selection.getContainingTableExpression());
            final Expression expression = sqmConverter.getSqlExpressionResolver().resolveSqlExpression(tableReference, selection);
            idSelectionQuery.getSelectClause().addSqlSelection(new SqlSelectionImpl(position, expression));
            return;
        });
        idSelectionQuery.applyPredicate(restriction);
        return idSelectionQuery;
    }
    
    public static List<Object> selectMatchingIds(final SqmDeleteOrUpdateStatement<?> sqmMutationStatement, final DomainParameterXref domainParameterXref, final DomainQueryExecutionContext executionContext) {
        final SessionFactoryImplementor factory = executionContext.getSession().getFactory();
        final EntityMappingType entityDescriptor = factory.getRuntimeMetamodels().getEntityMappingType(sqmMutationStatement.getTarget().getModel().getHibernateEntityName());
        final SqmSelectStatement<?> sqmSelectStatement = generateMatchingIdSelectStatement(sqmMutationStatement, entityDescriptor);
        final SqmQuerySpec<?> sqmQuerySpec = sqmSelectStatement.getQuerySpec();
        if (sqmMutationStatement instanceof SqmDeleteStatement) {
            entityDescriptor.visitSubTypeAttributeMappings(attribute -> {
                if (attribute instanceof PluralAttributeMapping) {
                    final PluralAttributeMapping pluralAttribute = (PluralAttributeMapping)attribute;
                    if (pluralAttribute.getSeparateCollectionTable() != null) {
                        final ValuedModelPart targetPart = pluralAttribute.getKeyDescriptor().getTargetPart();
                        final boolean useFkTarget = !targetPart.isEntityIdentifierMapping();
                        if (useFkTarget) {
                            targetPart.forEachSelectable(0, (selectionIndex, selectableMapping) -> sqmQuerySpec.getSelectClause().addSelection(SelectableMappingExpressionConverter.forSelectableMapping(sqmMutationStatement.getTarget(), selectableMapping)));
                        }
                    }
                }
                return;
            });
        }
        final SqmTranslator<SelectStatement> translator = factory.getQueryEngine().getSqmTranslatorFactory().createSelectTranslator(sqmSelectStatement, executionContext.getQueryOptions(), domainParameterXref, executionContext.getQueryParameterBindings(), executionContext.getSession().getLoadQueryInfluencers(), factory, true);
        final SqmTranslation<SelectStatement> translation = translator.translate();
        final JdbcServices jdbcServices = factory.getJdbcServices();
        final JdbcEnvironment jdbcEnvironment = jdbcServices.getJdbcEnvironment();
        final SqlAstTranslator<JdbcOperationQuerySelect> sqlAstSelectTranslator = jdbcEnvironment.getSqlAstTranslatorFactory().buildSelectTranslator(factory, translation.getSqlAst());
        final QueryParameterBindings queryParameterBindings = executionContext.getQueryParameterBindings();
        final Map<QueryParameterImplementor<?>, Map<SqmParameter<?>, List<JdbcParametersList>>> generateJdbcParamsXref = SqmUtil.generateJdbcParamsXref(domainParameterXref, translator);
        final MappingMetamodelImplementor mappingMetamodel = factory.getRuntimeMetamodels().getMappingMetamodel();
        final FromClauseAccess fromClauseAccess = translation.getFromClauseAccess();
        Objects.requireNonNull(fromClauseAccess);
        final JdbcParameterBindings jdbcParameterBindings = SqmUtil.createJdbcParameterBindings(queryParameterBindings, domainParameterXref, generateJdbcParamsXref, mappingMetamodel, fromClauseAccess::findTableGroup, new SqmParameterMappingModelResolutionAccess() {
            @Override
            public <T> MappingModelExpressible<T> getResolvedMappingModelType(final SqmParameter<T> parameter) {
                return (MappingModelExpressible)translation.getSqmParameterMappingModelTypeResolutions().get(parameter);
            }
        }, executionContext.getSession());
        final LockOptions lockOptions = executionContext.getQueryOptions().getLockOptions().makeCopy();
        final LockMode lockMode = lockOptions.getLockMode();
        lockOptions.setLockMode(LockMode.WRITE);
        if (!jdbcEnvironment.getDialect().supportsOuterJoinForUpdate()) {
            translation.getSqlAst().getQuerySpec().getFromClause().visitTableJoins(tableJoin -> {
                if (tableJoin.isInitialized() && tableJoin.getJoinType() != SqlAstJoinType.INNER) {
                    lockOptions.setLockMode(lockMode);
                }
                return;
            });
        }
        final JdbcOperationQuerySelect idSelectJdbcOperation = sqlAstSelectTranslator.translate(jdbcParameterBindings, executionContext.getQueryOptions());
        lockOptions.setLockMode(lockMode);
        RowTransformer<?> rowTransformer;
        if (sqmQuerySpec.getSelectClause().getSelections().size() == 1) {
            rowTransformer = RowTransformerSingularReturnImpl.instance();
        }
        else {
            rowTransformer = RowTransformerArrayImpl.INSTANCE;
        }
        return jdbcServices.getJdbcSelectExecutor().list(idSelectJdbcOperation, jdbcParameterBindings, SqmJdbcExecutionContextAdapter.omittingLockingAndPaging(executionContext), rowTransformer, ListResultsConsumer.UniqueSemantic.FILTER);
    }
    
    static {
        log = Logger.getLogger(MatchingIdSelectionHelper.class);
    }
}
