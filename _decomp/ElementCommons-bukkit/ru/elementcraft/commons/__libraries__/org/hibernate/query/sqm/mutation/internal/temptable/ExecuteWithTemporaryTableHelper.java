// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableJoin;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.IsolationDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.WorkExecutorVisitable;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Work;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.TempTableDdlTransactionHandling;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTableHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.StandardTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTableColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.MultiTableSqmMutationConverter;

public final class ExecuteWithTemporaryTableHelper
{
    private ExecuteWithTemporaryTableHelper() {
    }
    
    public static int saveMatchingIdsIntoIdTable(final MultiTableSqmMutationConverter sqmConverter, final Predicate suppliedPredicate, final TemporaryTable idTable, final Function<SharedSessionContractImplementor, String> sessionUidAccess, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext) {
        final SessionFactoryImplementor factory = executionContext.getSession().getFactory();
        final TableGroup mutatingTableGroup = sqmConverter.getMutatingTableGroup();
        assert mutatingTableGroup.getModelPart() instanceof EntityMappingType;
        final EntityMappingType mutatingEntityDescriptor = (EntityMappingType)mutatingTableGroup.getModelPart();
        final NamedTableReference idTableReference = new NamedTableReference(idTable.getTableExpression(), "to_insert_");
        final InsertSelectStatement idTableInsert = new InsertSelectStatement(idTableReference);
        for (int i = 0; i < idTable.getColumns().size(); ++i) {
            final TemporaryTableColumn column = idTable.getColumns().get(i);
            idTableInsert.addTargetColumnReferences(new ColumnReference(idTableReference, column.getColumnName(), false, null, column.getJdbcMapping()));
        }
        final QuerySpec matchingIdSelection = new QuerySpec(true, 1);
        idTableInsert.setSourceSelectStatement(matchingIdSelection);
        matchingIdSelection.getFromClause().addRoot(mutatingTableGroup);
        mutatingEntityDescriptor.getIdentifierMapping().forEachSelectable((selectionIndex, selection) -> {
            final TableReference tableReference = mutatingTableGroup.resolveTableReference(mutatingTableGroup.getNavigablePath(), selection.getContainingTableExpression());
            matchingIdSelection.getSelectClause().addSqlSelection(new SqlSelectionImpl(selectionIndex, sqmConverter.getSqlExpressionResolver().resolveSqlExpression(tableReference, selection)));
            return;
        });
        if (idTable.getSessionUidColumn() != null) {
            final int jdbcPosition = matchingIdSelection.getSelectClause().getSqlSelections().size();
            matchingIdSelection.getSelectClause().addSqlSelection(new SqlSelectionImpl(jdbcPosition, new QueryLiteral<Object>(UUID.fromString(sessionUidAccess.apply(executionContext.getSession())), (SqlExpressible)idTable.getSessionUidColumn().getJdbcMapping())));
        }
        matchingIdSelection.applyPredicate(suppliedPredicate);
        return saveIntoTemporaryTable(idTableInsert, jdbcParameterBindings, executionContext);
    }
    
    public static int saveIntoTemporaryTable(final InsertSelectStatement temporaryTableInsert, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext) {
        final SessionFactoryImplementor factory = executionContext.getSession().getFactory();
        final JdbcServices jdbcServices = factory.getJdbcServices();
        final JdbcEnvironment jdbcEnvironment = jdbcServices.getJdbcEnvironment();
        final SqlAstTranslatorFactory sqlAstTranslatorFactory = jdbcEnvironment.getSqlAstTranslatorFactory();
        final LockOptions lockOptions = executionContext.getQueryOptions().getLockOptions();
        final LockMode lockMode = lockOptions.getLockMode();
        lockOptions.setLockMode(LockMode.WRITE);
        if (temporaryTableInsert.getSourceSelectStatement() != null && !jdbcEnvironment.getDialect().supportsOuterJoinForUpdate()) {
            temporaryTableInsert.getSourceSelectStatement().visitQuerySpecs(querySpec -> querySpec.getFromClause().visitTableJoins(tableJoin -> {
                if (tableJoin.isInitialized() && tableJoin.getJoinType() != SqlAstJoinType.INNER) {
                    lockOptions.setLockMode(lockMode);
                }
            }));
        }
        final JdbcOperationQueryMutation jdbcInsert = (JdbcOperationQueryMutation)sqlAstTranslatorFactory.buildMutationTranslator(factory, temporaryTableInsert).translate(jdbcParameterBindings, executionContext.getQueryOptions());
        lockOptions.setLockMode(lockMode);
        return jdbcServices.getJdbcMutationExecutor().execute(jdbcInsert, jdbcParameterBindings, sql -> executionContext.getSession().getJdbcCoordinator().getStatementPreparer().prepareStatement(sql), (integer, preparedStatement) -> {}, executionContext);
    }
    
    public static QuerySpec createIdTableSelectQuerySpec(final TemporaryTable idTable, final Function<SharedSessionContractImplementor, String> sessionUidAccess, final EntityMappingType entityDescriptor, final ExecutionContext executionContext) {
        return createIdTableSelectQuerySpec(idTable, null, sessionUidAccess, entityDescriptor, executionContext);
    }
    
    public static QuerySpec createIdTableSelectQuerySpec(final TemporaryTable idTable, final ModelPart fkModelPart, final Function<SharedSessionContractImplementor, String> sessionUidAccess, final EntityMappingType entityDescriptor, final ExecutionContext executionContext) {
        final QuerySpec querySpec = new QuerySpec(false);
        final NamedTableReference idTableReference = new NamedTableReference(idTable.getTableExpression(), "temptable_", true);
        final TableGroup idTableGroup = new StandardTableGroup(true, new NavigablePath(idTableReference.getTableExpression()), entityDescriptor, null, idTableReference, null, executionContext.getSession().getFactory());
        querySpec.getFromClause().addRoot(idTableGroup);
        applyIdTableSelections(querySpec, idTableReference, idTable, fkModelPart, executionContext);
        applyIdTableRestrictions(querySpec, idTableReference, idTable, sessionUidAccess, executionContext);
        return querySpec;
    }
    
    private static void applyIdTableSelections(final QuerySpec querySpec, final TableReference tableReference, final TemporaryTable idTable, final ModelPart fkModelPart, final ExecutionContext executionContext) {
        if (fkModelPart == null) {
            for (int size = idTable.getEntityDescriptor().getIdentifierMapping().getJdbcTypeCount(), i = 0; i < size; ++i) {
                final TemporaryTableColumn temporaryTableColumn = idTable.getColumns().get(i);
                if (temporaryTableColumn != idTable.getSessionUidColumn()) {
                    querySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(i, new ColumnReference(tableReference, temporaryTableColumn.getColumnName(), false, null, temporaryTableColumn.getJdbcMapping())));
                }
            }
        }
        else {
            final int i;
            fkModelPart.forEachSelectable((i, selectableMapping) -> {
                querySpec.getSelectClause();
                new SqlSelectionImpl(i, new ColumnReference(tableReference, selectableMapping.getSelectionExpression(), false, null, selectableMapping.getJdbcMapping()));
                final SqlSelectionImpl sqlSelection;
                final Object o;
                ((SelectClause)o).addSqlSelection(sqlSelection);
            });
        }
    }
    
    private static void applyIdTableRestrictions(final QuerySpec querySpec, final TableReference idTableReference, final TemporaryTable idTable, final Function<SharedSessionContractImplementor, String> sessionUidAccess, final ExecutionContext executionContext) {
        if (idTable.getSessionUidColumn() != null) {
            querySpec.applyPredicate(new ComparisonPredicate(new ColumnReference(idTableReference, idTable.getSessionUidColumn().getColumnName(), false, null, idTable.getSessionUidColumn().getJdbcMapping()), ComparisonOperator.EQUAL, new QueryLiteral<Object>(UUID.fromString(sessionUidAccess.apply(executionContext.getSession())), (SqlExpressible)idTable.getSessionUidColumn().getJdbcMapping())));
        }
    }
    
    public static void performBeforeTemporaryTableUseActions(final TemporaryTable temporaryTable, final ExecutionContext executionContext) {
        final SessionFactoryImplementor factory = executionContext.getSession().getFactory();
        final Dialect dialect = factory.getJdbcServices().getDialect();
        if (dialect.getTemporaryTableBeforeUseAction() == BeforeUseAction.CREATE) {
            final TemporaryTableHelper.TemporaryTableCreationWork temporaryTableCreationWork = new TemporaryTableHelper.TemporaryTableCreationWork(temporaryTable, factory);
            final TempTableDdlTransactionHandling ddlTransactionHandling = dialect.getTemporaryTableDdlTransactionHandling();
            if (ddlTransactionHandling == TempTableDdlTransactionHandling.NONE) {
                executionContext.getSession().doWork(temporaryTableCreationWork);
            }
            else {
                final IsolationDelegate isolationDelegate = executionContext.getSession().getJdbcCoordinator().getJdbcSessionOwner().getTransactionCoordinator().createIsolationDelegate();
                isolationDelegate.delegateWork((WorkExecutorVisitable<Object>)temporaryTableCreationWork, ddlTransactionHandling == TempTableDdlTransactionHandling.ISOLATE_AND_TRANSACT);
            }
        }
    }
    
    public static void performAfterTemporaryTableUseActions(final TemporaryTable temporaryTable, final Function<SharedSessionContractImplementor, String> sessionUidAccess, final AfterUseAction afterUseAction, final ExecutionContext executionContext) {
        final SessionFactoryImplementor factory = executionContext.getSession().getFactory();
        final Dialect dialect = factory.getJdbcServices().getDialect();
        switch (afterUseAction) {
            case CLEAN: {
                TemporaryTableHelper.cleanTemporaryTableRows(temporaryTable, dialect.getTemporaryTableExporter(), sessionUidAccess, executionContext.getSession());
                break;
            }
            case DROP: {
                final TemporaryTableHelper.TemporaryTableDropWork temporaryTableDropWork = new TemporaryTableHelper.TemporaryTableDropWork(temporaryTable, factory);
                final TempTableDdlTransactionHandling ddlTransactionHandling = dialect.getTemporaryTableDdlTransactionHandling();
                if (ddlTransactionHandling == TempTableDdlTransactionHandling.NONE) {
                    executionContext.getSession().doWork(temporaryTableDropWork);
                    break;
                }
                final IsolationDelegate isolationDelegate = executionContext.getSession().getJdbcCoordinator().getJdbcSessionOwner().getTransactionCoordinator().createIsolationDelegate();
                isolationDelegate.delegateWork((WorkExecutorVisitable<Object>)temporaryTableDropWork, ddlTransactionHandling == TempTableDdlTransactionHandling.ISOLATE_AND_TRANSACT);
                break;
            }
        }
    }
}
