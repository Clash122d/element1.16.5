// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable;

import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InSubQueryPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.TableKeyExpressionCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.TableGroupImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ExistsPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcMutationExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.UnionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SoftDeleteMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmParameterMappingModelResolutionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.SoftDeleteHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.MultiTableSqmMutationConverter;

public class UpdateExecutionDelegate implements TableBasedUpdateHandler.ExecutionDelegate
{
    private final MultiTableSqmMutationConverter sqmConverter;
    private final TemporaryTable idTable;
    private final AfterUseAction afterUseAction;
    private final Function<SharedSessionContractImplementor, String> sessionUidAccess;
    private final TableGroup updatingTableGroup;
    private final Predicate suppliedPredicate;
    private final EntityMappingType entityDescriptor;
    private final JdbcParameterBindings jdbcParameterBindings;
    private final Map<TableReference, List<Assignment>> assignmentsByTable;
    private final SessionFactoryImplementor sessionFactory;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    public UpdateExecutionDelegate(final MultiTableSqmMutationConverter sqmConverter, final TemporaryTable idTable, final AfterUseAction afterUseAction, final Function<SharedSessionContractImplementor, String> sessionUidAccess, final DomainParameterXref domainParameterXref, final TableGroup updatingTableGroup, final Map<String, TableReference> tableReferenceByAlias, final List<Assignment> assignments, final Predicate suppliedPredicate, final DomainQueryExecutionContext executionContext) {
        this.sqmConverter = sqmConverter;
        this.idTable = idTable;
        this.afterUseAction = afterUseAction;
        this.sessionUidAccess = sessionUidAccess;
        this.updatingTableGroup = updatingTableGroup;
        this.sessionFactory = executionContext.getSession().getFactory();
        final ModelPartContainer updatingModelPart = updatingTableGroup.getModelPart();
        assert updatingModelPart instanceof EntityMappingType;
        this.entityDescriptor = (EntityMappingType)updatingModelPart;
        final SoftDeleteMapping softDeleteMapping = this.entityDescriptor.getSoftDeleteMapping();
        if (softDeleteMapping != null) {
            final NamedTableReference rootTableReference = (NamedTableReference)updatingTableGroup.resolveTableReference(updatingTableGroup.getNavigablePath(), this.entityDescriptor.getIdentifierTableDetails().getTableName());
            this.suppliedPredicate = Predicate.combinePredicates(suppliedPredicate, SoftDeleteHelper.createNonSoftDeletedRestriction(rootTableReference, softDeleteMapping));
        }
        else {
            this.suppliedPredicate = suppliedPredicate;
        }
        this.assignmentsByTable = (Map<TableReference, List<Assignment>>)CollectionHelper.mapOfSize(updatingTableGroup.getTableReferenceJoins().size() + 1);
        final QueryParameterBindings queryParameterBindings = executionContext.getQueryParameterBindings();
        Objects.requireNonNull(sqmConverter);
        this.jdbcParameterBindings = SqmUtil.createJdbcParameterBindings(queryParameterBindings, domainParameterXref, SqmUtil.generateJdbcParamsXref(domainParameterXref, sqmConverter::getJdbcParamsBySqmParam), (MappingMetamodel)this.sessionFactory.getRuntimeMetamodels().getMappingMetamodel(), navigablePath -> updatingTableGroup, (SqmParameterMappingModelResolutionAccess)new SqmParameterMappingModelResolutionAccess() {
            @Override
            public <T> MappingModelExpressible<T> getResolvedMappingModelType(final SqmParameter<T> parameter) {
                return (MappingModelExpressible)sqmConverter.getSqmParameterMappingModelExpressibleResolutions().get(parameter);
            }
        }, executionContext.getSession());
        for (int i = 0; i < assignments.size(); ++i) {
            final Assignment assignment = assignments.get(i);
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
            List<Assignment> assignmentsForTable = this.assignmentsByTable.get(assignmentTableReference);
            if (assignmentsForTable == null) {
                assignmentsForTable = new ArrayList<Assignment>();
                this.assignmentsByTable.put(assignmentTableReference, assignmentsForTable);
            }
            assignmentsForTable.add(assignment);
        }
    }
    
    @Override
    public int execute(final ExecutionContext executionContext) {
        ExecuteWithTemporaryTableHelper.performBeforeTemporaryTableUseActions(this.idTable, executionContext);
        try {
            final int rows = ExecuteWithTemporaryTableHelper.saveMatchingIdsIntoIdTable(this.sqmConverter, this.suppliedPredicate, this.idTable, this.sessionUidAccess, this.jdbcParameterBindings, executionContext);
            final QuerySpec idTableSubQuery = ExecuteWithTemporaryTableHelper.createIdTableSelectQuerySpec(this.idTable, this.sessionUidAccess, this.entityDescriptor, executionContext);
            this.entityDescriptor.visitConstraintOrderedTables((tableExpression, tableKeyColumnVisitationSupplier) -> this.updateTable(tableExpression, tableKeyColumnVisitationSupplier, rows, idTableSubQuery, executionContext));
            return rows;
        }
        finally {
            ExecuteWithTemporaryTableHelper.performAfterTemporaryTableUseActions(this.idTable, this.sessionUidAccess, this.afterUseAction, executionContext);
        }
    }
    
    protected TableReference resolveTableReference(final ColumnReference columnReference, final Map<String, TableReference> tableReferenceByAlias) {
        final TableReference tableReferenceByQualifier = tableReferenceByAlias.get(columnReference.getQualifier());
        if (tableReferenceByQualifier != null) {
            return tableReferenceByQualifier;
        }
        throw new SemanticException("Assignment referred to column of a joined association: " + columnReference);
    }
    
    protected NamedTableReference resolveUnionTableReference(final TableReference tableReference, final String tableExpression) {
        if (tableReference instanceof UnionTableReference) {
            return new NamedTableReference(tableExpression, tableReference.getIdentificationVariable(), tableReference.isOptional());
        }
        return (NamedTableReference)tableReference;
    }
    
    private void updateTable(final String tableExpression, final Supplier<Consumer<SelectableConsumer>> tableKeyColumnVisitationSupplier, final int expectedUpdateCount, final QuerySpec idTableSubQuery, final ExecutionContext executionContext) {
        final TableReference updatingTableReference = this.updatingTableGroup.getTableReference(this.updatingTableGroup.getNavigablePath(), tableExpression, true);
        final List<Assignment> assignments = this.assignmentsByTable.get(updatingTableReference);
        if (assignments == null || assignments.isEmpty()) {
            return;
        }
        final NamedTableReference dmlTableReference = this.resolveUnionTableReference(updatingTableReference, tableExpression);
        final JdbcServices jdbcServices = this.sessionFactory.getJdbcServices();
        final SqlAstTranslatorFactory sqlAstTranslatorFactory = jdbcServices.getJdbcEnvironment().getSqlAstTranslatorFactory();
        final JdbcMutationExecutor jdbcMutationExecutor = jdbcServices.getJdbcMutationExecutor();
        final Expression keyExpression = this.resolveMutatingTableKeyExpression(tableExpression, tableKeyColumnVisitationSupplier);
        final int updateCount = this.executeUpdate(idTableSubQuery, executionContext, assignments, dmlTableReference, sqlAstTranslatorFactory, jdbcMutationExecutor, keyExpression);
        if (updateCount == expectedUpdateCount) {
            return;
        }
        if (this.isTableOptional(tableExpression)) {
            final int insertCount = this.executeInsert(tableExpression, dmlTableReference, keyExpression, tableKeyColumnVisitationSupplier, idTableSubQuery, assignments, sqlAstTranslatorFactory, jdbcMutationExecutor, executionContext);
            assert insertCount + updateCount == expectedUpdateCount;
        }
    }
    
    protected boolean isTableOptional(final String tableExpression) {
        final AbstractEntityPersister entityPersister = (AbstractEntityPersister)this.entityDescriptor.getEntityPersister();
        for (int i = 0; i < entityPersister.getTableSpan(); ++i) {
            if (tableExpression.equals(entityPersister.getTableName(i)) && entityPersister.isNullableTable(i)) {
                return true;
            }
        }
        return false;
    }
    
    private int executeInsert(final String targetTableExpression, final NamedTableReference targetTableReference, final Expression targetTableKeyExpression, final Supplier<Consumer<SelectableConsumer>> tableKeyColumnVisitationSupplier, final QuerySpec idTableSubQuery, final List<Assignment> assignments, final SqlAstTranslatorFactory sqlAstTranslatorFactory, final JdbcMutationExecutor jdbcMutationExecutor, final ExecutionContext executionContext) {
        final QuerySpec insertSourceSelectQuerySpec = makeInsertSourceSelectQuerySpec(idTableSubQuery);
        final QuerySpec existsSubQuerySpec = this.createExistsSubQuerySpec(targetTableExpression, tableKeyColumnVisitationSupplier, idTableSubQuery);
        insertSourceSelectQuerySpec.applyPredicate(new ExistsPredicate(existsSubQuerySpec, true, this.sessionFactory.getTypeConfiguration().getBasicTypeForJavaType(Boolean.class)));
        final List<ColumnReference> targetColumnReferences = new ArrayList<ColumnReference>();
        if (targetTableKeyExpression instanceof SqlTuple) {
            targetColumnReferences.addAll((Collection<? extends ColumnReference>)((SqlTuple)targetTableKeyExpression).getExpressions());
        }
        else {
            targetColumnReferences.add((ColumnReference)targetTableKeyExpression);
        }
        for (final Assignment assignment : assignments) {
            targetColumnReferences.addAll(assignment.getAssignable().getColumnReferences());
            insertSourceSelectQuerySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(assignment.getAssignedValue()));
        }
        final InsertSelectStatement insertSqlAst = new InsertSelectStatement(targetTableReference);
        insertSqlAst.addTargetColumnReferences((ColumnReference[])targetColumnReferences.toArray(new ColumnReference[0]));
        insertSqlAst.setSourceSelectStatement(insertSourceSelectQuerySpec);
        final JdbcOperationQueryMutation jdbcInsert = (JdbcOperationQueryMutation)sqlAstTranslatorFactory.buildMutationTranslator(this.sessionFactory, insertSqlAst).translate(this.jdbcParameterBindings, executionContext.getQueryOptions());
        return jdbcMutationExecutor.execute(jdbcInsert, this.jdbcParameterBindings, sql -> executionContext.getSession().getJdbcCoordinator().getStatementPreparer().prepareStatement(sql), (integer, preparedStatement) -> {}, executionContext);
    }
    
    protected QuerySpec createExistsSubQuerySpec(final String targetTableExpression, final Supplier<Consumer<SelectableConsumer>> tableKeyColumnVisitationSupplier, final QuerySpec idTableSubQuery) {
        final NamedTableReference existsTableReference = new NamedTableReference(targetTableExpression, "dml_");
        final QuerySpec existsSubQuerySpec = new QuerySpec(false);
        existsSubQuerySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(new QueryLiteral<Object>((Object)1, this.sessionFactory.getTypeConfiguration().getBasicTypeForJavaType(Integer.class))));
        existsSubQuerySpec.getFromClause().addRoot(new TableGroupImpl(null, null, existsTableReference, this.entityDescriptor));
        final TableKeyExpressionCollector existsKeyColumnCollector = new TableKeyExpressionCollector(this.entityDescriptor);
        tableKeyColumnVisitationSupplier.get().accept((columnIndex, selection) -> {
            if (!UpdateExecutionDelegate.$assertionsDisabled && !selection.getContainingTableExpression().equals(targetTableExpression)) {
                throw new AssertionError();
            }
            else {
                existsKeyColumnCollector.apply(new ColumnReference(existsTableReference, selection));
                return;
            }
        });
        existsSubQuerySpec.applyPredicate(new ComparisonPredicate(existsKeyColumnCollector.buildKeyExpression(), ComparisonOperator.EQUAL, this.asExpression(idTableSubQuery.getSelectClause())));
        return existsSubQuerySpec;
    }
    
    protected static QuerySpec makeInsertSourceSelectQuerySpec(final QuerySpec idTableSubQuery) {
        final QuerySpec idTableQuerySpec = new QuerySpec(true);
        for (final TableGroup root : idTableSubQuery.getFromClause().getRoots()) {
            idTableQuerySpec.getFromClause().addRoot(root);
        }
        for (final SqlSelection sqlSelection : idTableSubQuery.getSelectClause().getSqlSelections()) {
            idTableQuerySpec.getSelectClause().addSqlSelection(sqlSelection);
        }
        idTableQuerySpec.applyPredicate(idTableSubQuery.getWhereClauseRestrictions());
        return idTableQuerySpec;
    }
    
    private int executeUpdate(final QuerySpec idTableSubQuery, final ExecutionContext executionContext, final List<Assignment> assignments, final NamedTableReference dmlTableReference, final SqlAstTranslatorFactory sqlAstTranslatorFactory, final JdbcMutationExecutor jdbcMutationExecutor, final Expression keyExpression) {
        final UpdateStatement sqlAst = new UpdateStatement(dmlTableReference, assignments, new InSubQueryPredicate(keyExpression, idTableSubQuery, false));
        final JdbcOperationQueryMutation jdbcUpdate = (JdbcOperationQueryMutation)sqlAstTranslatorFactory.buildMutationTranslator(this.sessionFactory, sqlAst).translate(this.jdbcParameterBindings, executionContext.getQueryOptions());
        final int updateCount = jdbcMutationExecutor.execute(jdbcUpdate, this.jdbcParameterBindings, sql -> executionContext.getSession().getJdbcCoordinator().getStatementPreparer().prepareStatement(sql), (integer, preparedStatement) -> {}, executionContext);
        return updateCount;
    }
    
    protected Expression resolveMutatingTableKeyExpression(final String tableExpression, final Supplier<Consumer<SelectableConsumer>> tableKeyColumnVisitationSupplier) {
        final TableKeyExpressionCollector keyColumnCollector = new TableKeyExpressionCollector(this.entityDescriptor);
        tableKeyColumnVisitationSupplier.get().accept((columnIndex, selection) -> {
            if (!UpdateExecutionDelegate.$assertionsDisabled && !selection.getContainingTableExpression().equals(tableExpression)) {
                throw new AssertionError();
            }
            else {
                keyColumnCollector.apply(new ColumnReference((String)null, selection));
                return;
            }
        });
        return keyColumnCollector.buildKeyExpression();
    }
    
    protected Expression asExpression(final SelectClause selectClause) {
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
    
    protected TemporaryTable getIdTable() {
        return this.idTable;
    }
    
    protected Predicate getSuppliedPredicate() {
        return this.suppliedPredicate;
    }
    
    protected MultiTableSqmMutationConverter getSqmConverter() {
        return this.sqmConverter;
    }
    
    protected Function<SharedSessionContractImplementor, String> getSessionUidAccess() {
        return this.sessionUidAccess;
    }
    
    protected JdbcParameterBindings getJdbcParameterBindings() {
        return this.jdbcParameterBindings;
    }
    
    protected EntityMappingType getEntityDescriptor() {
        return this.entityDescriptor;
    }
    
    protected AfterUseAction getAfterUseAction() {
        return this.afterUseAction;
    }
    
    protected TableGroup getUpdatingTableGroup() {
        return this.updatingTableGroup;
    }
    
    protected Map<TableReference, List<Assignment>> getAssignmentsByTable() {
        return this.assignmentsByTable;
    }
    
    protected SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
}
