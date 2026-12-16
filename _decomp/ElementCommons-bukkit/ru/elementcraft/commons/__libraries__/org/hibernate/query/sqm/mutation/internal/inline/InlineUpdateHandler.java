// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.inline;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.UnionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.NullnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.ValuesTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicEntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseImpl;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.Values;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InListPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmJdbcExecutionContextAdapter;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import java.util.List;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmTranslation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmParameterMappingModelResolutionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import java.util.function.BiConsumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDmlStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDeleteOrUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.MatchingIdSelectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.UpdateHandler;

public class InlineUpdateHandler implements UpdateHandler
{
    private final SqmUpdateStatement<?> sqmUpdate;
    private final DomainParameterXref domainParameterXref;
    private final MatchingIdRestrictionProducer matchingIdsPredicateProducer;
    private final SessionFactoryImplementor sessionFactory;
    
    public InlineUpdateHandler(final MatchingIdRestrictionProducer matchingIdsPredicateProducer, final SqmUpdateStatement<?> sqmUpdate, final DomainParameterXref domainParameterXref, final DomainQueryExecutionContext context) {
        this.matchingIdsPredicateProducer = matchingIdsPredicateProducer;
        this.domainParameterXref = domainParameterXref;
        this.sqmUpdate = sqmUpdate;
        this.sessionFactory = context.getSession().getFactory();
    }
    
    @Override
    public int execute(final DomainQueryExecutionContext executionContext) {
        final List<Object> ids = MatchingIdSelectionHelper.selectMatchingIds(this.sqmUpdate, this.domainParameterXref, executionContext);
        if (ids == null || ids.isEmpty()) {
            return 0;
        }
        this.domainParameterXref.clearExpansions();
        final MappingMetamodel domainModel = this.sessionFactory.getRuntimeMetamodels().getMappingMetamodel();
        final String mutatingEntityName = this.sqmUpdate.getTarget().getModel().getHibernateEntityName();
        final EntityPersister entityDescriptor = domainModel.getEntityDescriptor(mutatingEntityName);
        final List<Expression> inListExpressions = this.matchingIdsPredicateProducer.produceIdExpressionList(ids, entityDescriptor);
        final SqmTranslation<UpdateStatement> translation = (SqmTranslation<UpdateStatement>)this.sessionFactory.getQueryEngine().getSqmTranslatorFactory().createMutationTranslator(this.sqmUpdate, executionContext.getQueryOptions(), this.domainParameterXref, executionContext.getQueryParameterBindings(), executionContext.getSession().getLoadQueryInfluencers(), this.sessionFactory).translate();
        final TableGroup updatingTableGroup = translation.getSqlAst().getFromClause().getRoots().get(0);
        final Map<String, TableReference> tableReferenceByAlias = (Map<String, TableReference>)CollectionHelper.mapOfSize(updatingTableGroup.getTableReferenceJoins().size() + 1);
        final TableReference primaryTableReference = updatingTableGroup.getPrimaryTableReference();
        final Map<String, TableReference> obj = tableReferenceByAlias;
        Objects.requireNonNull(obj);
        this.collectTableReference(primaryTableReference, (BiConsumer<String, TableReference>)obj::put);
        for (int i = 0; i < updatingTableGroup.getTableReferenceJoins().size(); ++i) {
            final TableReferenceJoin tableReferenceJoin = updatingTableGroup.getTableReferenceJoins().get(i);
            final Map<String, TableReference> obj2 = tableReferenceByAlias;
            Objects.requireNonNull(obj2);
            this.collectTableReference(tableReferenceJoin, (BiConsumer<String, TableReference>)obj2::put);
        }
        final QueryParameterBindings queryParameterBindings = executionContext.getQueryParameterBindings();
        final DomainParameterXref domainParameterXref = this.domainParameterXref;
        final DomainParameterXref domainParameterXref2 = this.domainParameterXref;
        final SqmTranslation<UpdateStatement> obj3 = translation;
        Objects.requireNonNull(obj3);
        final JdbcParameterBindings jdbcParameterBindings = SqmUtil.createJdbcParameterBindings(queryParameterBindings, domainParameterXref, SqmUtil.generateJdbcParamsXref(domainParameterXref2, obj3::getJdbcParamsBySqmParam), (MappingMetamodel)this.sessionFactory.getRuntimeMetamodels().getMappingMetamodel(), navigablePath -> updatingTableGroup, (SqmParameterMappingModelResolutionAccess)new SqmParameterMappingModelResolutionAccess() {
            @Override
            public <T> MappingModelExpressible<T> getResolvedMappingModelType(final SqmParameter<T> parameter) {
                return (MappingModelExpressible)translation.getSqmParameterMappingModelTypeResolutions().get(parameter);
            }
        }, executionContext.getSession());
        final Map<TableReference, List<Assignment>> assignmentsByTable = new HashMap<TableReference, List<Assignment>>();
        final List<Assignment> assignments = translation.getSqlAst().getAssignments();
        for (int j = 0; j < assignments.size(); ++j) {
            final Assignment assignment = assignments.get(j);
            final List<ColumnReference> assignmentColumnRefs = assignment.getAssignable().getColumnReferences();
            TableReference assignmentTableReference = null;
            for (int c = 0; c < assignmentColumnRefs.size(); ++c) {
                final ColumnReference columnReference = assignmentColumnRefs.get(c);
                final TableReference tableReference = this.resolveTableReference(columnReference, tableReferenceByAlias);
                if (assignmentTableReference != null && assignmentTableReference != tableReference) {
                    throw new SemanticException("Assignment referred to columns from multiple tables: " + assignment.getAssignable());
                }
                assignmentTableReference = tableReference;
            }
            List<Assignment> assignmentsForTable = assignmentsByTable.get(assignmentTableReference);
            if (assignmentsForTable == null) {
                assignmentsForTable = new ArrayList<Assignment>();
                assignmentsByTable.put(assignmentTableReference, assignmentsForTable);
            }
            assignmentsForTable.add(assignment);
        }
        final int rows = ids.size();
        final SqmJdbcExecutionContextAdapter executionContextAdapter = SqmJdbcExecutionContextAdapter.omittingLockingAndPaging(executionContext);
        entityDescriptor.visitConstraintOrderedTables((tableExpression, tableKeyColumnVisitationSupplier) -> this.updateTable(tableExpression, tableKeyColumnVisitationSupplier, entityDescriptor, updatingTableGroup, assignmentsByTable, inListExpressions, rows, jdbcParameterBindings, executionContextAdapter));
        return rows;
    }
    
    private void updateTable(final String tableExpression, final Supplier<Consumer<SelectableConsumer>> tableKeyColumnVisitationSupplier, final EntityPersister entityDescriptor, final TableGroup updatingTableGroup, final Map<TableReference, List<Assignment>> assignmentsByTable, final List<Expression> inListExpressions, final int expectedUpdateCount, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext) {
        final TableReference updatingTableReference = updatingTableGroup.getTableReference(updatingTableGroup.getNavigablePath(), tableExpression, false);
        final List<Assignment> assignments = assignmentsByTable.get(updatingTableReference);
        if (assignments == null || assignments.isEmpty()) {
            return;
        }
        final InListPredicate idListPredicate = (InListPredicate)this.matchingIdsPredicateProducer.produceRestriction(inListExpressions, entityDescriptor, 0, null, updatingTableReference, tableKeyColumnVisitationSupplier, executionContext);
        final Expression keyExpression = idListPredicate.getTestExpression();
        final NamedTableReference dmlTableReference = this.resolveUnionTableReference(updatingTableReference, tableExpression);
        final UpdateStatement sqlAst = new UpdateStatement(dmlTableReference, assignments, idListPredicate);
        final JdbcServices jdbcServices = this.sessionFactory.getJdbcServices();
        final JdbcOperationQueryMutation jdbcUpdate = (JdbcOperationQueryMutation)jdbcServices.getJdbcEnvironment().getSqlAstTranslatorFactory().buildMutationTranslator(this.sessionFactory, sqlAst).translate(jdbcParameterBindings, executionContext.getQueryOptions());
        final int updateCount = jdbcServices.getJdbcMutationExecutor().execute(jdbcUpdate, jdbcParameterBindings, sql -> executionContext.getSession().getJdbcCoordinator().getStatementPreparer().prepareStatement(sql), (integer, preparedStatement) -> {}, executionContext);
        if (updateCount == expectedUpdateCount) {
            return;
        }
        final AbstractEntityPersister entityPersister = (AbstractEntityPersister)entityDescriptor.getEntityPersister();
        boolean isNullable = false;
        int i;
        for (i = 0; i < entityPersister.getTableSpan(); ++i) {
            if (tableExpression.equals(entityPersister.getTableName(i)) && entityPersister.isNullableTable(i)) {
                isNullable = true;
                break;
            }
        }
        if (isNullable) {
            final QuerySpec querySpec = new QuerySpec(true);
            final NavigablePath valuesPath = new NavigablePath("id");
            final List<Values> valuesList = new ArrayList<Values>(inListExpressions.size());
            for (final Expression inListExpression : inListExpressions) {
                if (inListExpression instanceof SqlTuple) {
                    valuesList.add(new Values((List<Expression>)((SqlTuple)inListExpression).getExpressions()));
                }
                else {
                    valuesList.add(new Values(Collections.singletonList(inListExpression)));
                }
            }
            final TableGroup rootTableGroup = entityDescriptor.createRootTableGroup(true, updatingTableGroup.getNavigablePath(), updatingTableGroup.getSourceAlias(), (SqlAliasBase)new SqlAliasBaseImpl(updatingTableGroup.getGroupAlias()), () -> predicate -> {}, (SqlAstCreationState)null);
            List<String> columnNames;
            Predicate joinPredicate;
            if (keyExpression instanceof SqlTuple) {
                final List<? extends Expression> expressions = ((SqlTuple)keyExpression).getExpressions();
                final List<Expression> lhs = new ArrayList<Expression>(expressions.size());
                final List<Expression> rhs = new ArrayList<Expression>(expressions.size());
                columnNames = new ArrayList<String>(expressions.size());
                entityDescriptor.getIdentifierMapping().forEachSelectable((i, selectableMapping) -> {
                    final Expression expression = expressions.get(i);
                    final ColumnReference columnReference2 = expression.getColumnReference();
                    final ColumnReference valuesColumnReference2 = new ColumnReference(valuesPath.getLocalName(), columnReference2.getColumnExpression(), false, null, columnReference2.getJdbcMapping());
                    columnNames.add(columnReference2.getColumnExpression());
                    lhs.add(valuesColumnReference2);
                    rhs.add(new ColumnReference(rootTableGroup.getPrimaryTableReference(), selectableMapping.getSelectionExpression(), false, null, columnReference2.getJdbcMapping()));
                    querySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(valuesColumnReference2));
                    return;
                });
                joinPredicate = new ComparisonPredicate(new SqlTuple(lhs, entityDescriptor.getIdentifierMapping()), ComparisonOperator.EQUAL, new SqlTuple(rhs, entityDescriptor.getIdentifierMapping()));
            }
            else {
                final ColumnReference columnReference = keyExpression.getColumnReference();
                final ColumnReference valuesColumnReference = new ColumnReference(valuesPath.getLocalName(), columnReference.getColumnExpression(), false, null, columnReference.getJdbcMapping());
                columnNames = Collections.singletonList(columnReference.getColumnExpression());
                joinPredicate = new ComparisonPredicate(valuesColumnReference, ComparisonOperator.EQUAL, new ColumnReference(rootTableGroup.getPrimaryTableReference(), ((BasicEntityIdentifierMapping)entityDescriptor.getIdentifierMapping()).getSelectionExpression(), false, null, columnReference.getJdbcMapping()));
                querySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(valuesColumnReference));
            }
            final ValuesTableGroup valuesTableGroup = new ValuesTableGroup(valuesPath, null, valuesList, valuesPath.getLocalName(), columnNames, true, this.sessionFactory);
            valuesTableGroup.addNestedTableGroupJoin(new TableGroupJoin(rootTableGroup.getNavigablePath(), SqlAstJoinType.LEFT, rootTableGroup, joinPredicate));
            querySpec.getFromClause().addRoot(valuesTableGroup);
            querySpec.applyPredicate(new NullnessPredicate(new ColumnReference(rootTableGroup.resolveTableReference(tableExpression), columnNames.get(0), entityDescriptor.getIdentifierMapping().getSingleJdbcMapping())));
            final List<ColumnReference> targetColumnReferences = new ArrayList<ColumnReference>();
            if (keyExpression instanceof SqlTuple) {
                targetColumnReferences.addAll((Collection<? extends ColumnReference>)((SqlTuple)keyExpression).getExpressions());
            }
            else {
                targetColumnReferences.add((ColumnReference)keyExpression);
            }
            for (final Assignment assignment : assignments) {
                targetColumnReferences.addAll(assignment.getAssignable().getColumnReferences());
                querySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(assignment.getAssignedValue()));
            }
            final InsertSelectStatement insertSqlAst = new InsertSelectStatement(dmlTableReference);
            insertSqlAst.addTargetColumnReferences((ColumnReference[])targetColumnReferences.toArray(new ColumnReference[0]));
            insertSqlAst.setSourceSelectStatement(querySpec);
            final JdbcOperationQueryMutation jdbcInsert = (JdbcOperationQueryMutation)jdbcServices.getJdbcEnvironment().getSqlAstTranslatorFactory().buildMutationTranslator(this.sessionFactory, insertSqlAst).translate(jdbcParameterBindings, executionContext.getQueryOptions());
            final int insertCount = jdbcServices.getJdbcMutationExecutor().execute(jdbcInsert, jdbcParameterBindings, sql -> executionContext.getSession().getJdbcCoordinator().getStatementPreparer().prepareStatement(sql), (integer, preparedStatement) -> {}, executionContext);
            assert insertCount + updateCount == expectedUpdateCount;
        }
    }
    
    private Expression asExpression(final SelectClause selectClause) {
        final List<SqlSelection> sqlSelections = selectClause.getSqlSelections();
        if (sqlSelections.size() == 1) {
            return sqlSelections.get(0).getExpression();
        }
        final List<Expression> expressions = new ArrayList<Expression>(sqlSelections.size());
        for (final SqlSelection sqlSelection : sqlSelections) {
            expressions.add(sqlSelection.getExpression());
        }
        return new SqlTuple(expressions, null);
    }
    
    private void collectTableReference(final TableReference tableReference, final BiConsumer<String, TableReference> consumer) {
        consumer.accept(tableReference.getIdentificationVariable(), tableReference);
    }
    
    private void collectTableReference(final TableReferenceJoin tableReferenceJoin, final BiConsumer<String, TableReference> consumer) {
        this.collectTableReference(tableReferenceJoin.getJoinedTableReference(), consumer);
    }
    
    private TableReference resolveTableReference(final ColumnReference columnReference, final Map<String, TableReference> tableReferenceByAlias) {
        final TableReference tableReferenceByQualifier = tableReferenceByAlias.get(columnReference.getQualifier());
        if (tableReferenceByQualifier != null) {
            return tableReferenceByQualifier;
        }
        throw new SemanticException("Assignment referred to column of a joined association: " + columnReference);
    }
    
    private NamedTableReference resolveUnionTableReference(final TableReference tableReference, final String tableExpression) {
        if (tableReference instanceof UnionTableReference) {
            return new NamedTableReference(tableExpression, tableReference.getIdentificationVariable(), tableReference.isOptional());
        }
        return (NamedTableReference)tableReference;
    }
}
