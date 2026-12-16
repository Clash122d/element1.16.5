// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.ConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced.Optimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.BaseSqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import java.util.function.BiConsumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.Values;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertValuesStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.SqmInsertStrategyHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.OptimizableGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignable;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTableColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.MultiTableSqmMutationConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmJdbcExecutionContextAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTableSessionUidColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertStatement;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.InsertHandler;

public class TableBasedInsertHandler implements InsertHandler
{
    private static final Logger log;
    private final SqmInsertStatement<?> sqmInsertStatement;
    private final SessionFactoryImplementor sessionFactory;
    private final TemporaryTable entityTable;
    private final AfterUseAction afterUseAction;
    private final Function<SharedSessionContractImplementor, String> sessionUidAccess;
    private final DomainParameterXref domainParameterXref;
    private final JdbcParameter sessionUidParameter;
    
    public TableBasedInsertHandler(final SqmInsertStatement<?> sqmInsert, final DomainParameterXref domainParameterXref, final TemporaryTable entityTable, final AfterUseAction afterUseAction, final Function<SharedSessionContractImplementor, String> sessionUidAccess, final SessionFactoryImplementor sessionFactory) {
        this.sqmInsertStatement = sqmInsert;
        this.afterUseAction = afterUseAction;
        this.sessionFactory = sessionFactory;
        this.entityTable = entityTable;
        this.sessionUidAccess = sessionUidAccess;
        this.domainParameterXref = domainParameterXref;
        final TemporaryTableSessionUidColumn sessionUidColumn = entityTable.getSessionUidColumn();
        if (sessionUidColumn == null) {
            this.sessionUidParameter = null;
        }
        else {
            this.sessionUidParameter = new JdbcParameterImpl(sessionUidColumn.getJdbcMapping());
        }
    }
    
    public SqmInsertStatement<?> getSqmInsertStatement() {
        return this.sqmInsertStatement;
    }
    
    @Override
    public int execute(final DomainQueryExecutionContext executionContext) {
        if (TableBasedInsertHandler.log.isTraceEnabled()) {
            TableBasedInsertHandler.log.tracef("Starting multi-table insert execution - %s", this.getSqmInsertStatement().getTarget().getModel().getName());
        }
        final SqmJdbcExecutionContextAdapter executionContextAdapter = SqmJdbcExecutionContextAdapter.omittingLockingAndPaging(executionContext);
        return this.resolveDelegate(executionContext).execute(executionContextAdapter);
    }
    
    protected ExecutionDelegate resolveDelegate(final DomainQueryExecutionContext executionContext) {
        final EntityPersister entityDescriptor = this.sessionFactory.getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(this.getSqmInsertStatement().getTarget().getEntityName());
        final MultiTableSqmMutationConverter converterDelegate = new MultiTableSqmMutationConverter(entityDescriptor, this.getSqmInsertStatement(), this.getSqmInsertStatement().getTarget(), this.domainParameterXref, executionContext.getQueryOptions(), executionContext.getSession().getLoadQueryInfluencers(), executionContext.getQueryParameterBindings(), this.sessionFactory);
        final TableGroup insertingTableGroup = converterDelegate.getMutatingTableGroup();
        final List<Assignment> targetPathColumns = new ArrayList<Assignment>();
        final NamedTableReference entityTableReference = new NamedTableReference(this.entityTable.getTableExpression(), "temptable_", true);
        final InsertSelectStatement insertStatement = new InsertSelectStatement(entityTableReference);
        final BaseSqmToSqlAstConverter.AdditionalInsertValues additionalInsertValues = converterDelegate.visitInsertionTargetPaths((assigable, columnReferences) -> {
            insertStatement.addTargetColumnReferences(columnReferences);
            targetPathColumns.add(new Assignment(assigable, (Expression)assigable));
            return;
        }, this.sqmInsertStatement, entityDescriptor, insertingTableGroup);
        final TemporaryTableSessionUidColumn sessionUidColumn = this.entityTable.getSessionUidColumn();
        if (this.sqmInsertStatement instanceof SqmInsertSelectStatement) {
            final QueryPart queryPart = converterDelegate.visitQueryPart(((SqmInsertSelectStatement)this.sqmInsertStatement).getSelectQueryPart());
            queryPart.visitQuerySpecs(querySpec -> {
                if (additionalInsertValues.applySelections(querySpec, this.sessionFactory)) {
                    final TemporaryTableColumn rowNumberColumn2 = this.entityTable.getColumns().get(this.entityTable.getColumns().size() - ((sessionUidColumn == null) ? 1 : 2));
                    final ColumnReference columnReference2 = new ColumnReference((String)null, rowNumberColumn2.getColumnName(), false, null, rowNumberColumn2.getJdbcMapping());
                    insertStatement.getTargetColumns().set(insertStatement.getTargetColumns().size() - 1, columnReference2);
                    targetPathColumns.set(targetPathColumns.size() - 1, new Assignment(columnReference2, columnReference2));
                }
                else if (entityDescriptor.getGenerator() instanceof OptimizableGenerator) {
                    final Optimizer optimizer2 = ((OptimizableGenerator)entityDescriptor.getGenerator()).getOptimizer();
                    if (optimizer2 != null && optimizer2.getIncrementSize() > 1) {
                        if (!this.sessionFactory.getJdbcServices().getDialect().supportsWindowFunctions()) {
                            return;
                        }
                        else {
                            final TemporaryTableColumn rowNumberColumn3 = this.entityTable.getColumns().get(this.entityTable.getColumns().size() - ((sessionUidColumn == null) ? 1 : 2));
                            final ColumnReference columnReference3 = new ColumnReference((String)null, rowNumberColumn3.getColumnName(), false, null, rowNumberColumn3.getJdbcMapping());
                            insertStatement.getTargetColumns().add(columnReference3);
                            targetPathColumns.add(new Assignment(columnReference3, columnReference3));
                            querySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(0, SqmInsertStrategyHelper.createRowNumberingExpression(querySpec, this.sessionFactory)));
                        }
                    }
                }
                if (sessionUidColumn != null) {
                    final ColumnReference sessionUidColumnReference2 = new ColumnReference((String)null, sessionUidColumn.getColumnName(), false, null, sessionUidColumn.getJdbcMapping());
                    querySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(insertStatement.getTargetColumns().size(), this.sessionUidParameter));
                    insertStatement.getTargetColumns().add(sessionUidColumnReference2);
                    targetPathColumns.add(new Assignment(sessionUidColumnReference2, this.sessionUidParameter));
                }
                return;
            });
            insertStatement.setSourceSelectStatement(queryPart);
        }
        else {
            final Generator generator = entityDescriptor.getGenerator();
            BasicType<?> rowNumberType;
            if (generator instanceof OptimizableGenerator) {
                final Optimizer optimizer = ((OptimizableGenerator)generator).getOptimizer();
                if (optimizer != null && optimizer.getIncrementSize() > 1) {
                    final TemporaryTableColumn rowNumberColumn = this.entityTable.getColumns().get(this.entityTable.getColumns().size() - ((sessionUidColumn == null) ? 1 : 2));
                    rowNumberType = (BasicType)rowNumberColumn.getJdbcMapping();
                    final ColumnReference columnReference = new ColumnReference((String)null, rowNumberColumn.getColumnName(), false, null, rowNumberColumn.getJdbcMapping());
                    insertStatement.getTargetColumns().add(columnReference);
                    targetPathColumns.add(new Assignment(columnReference, columnReference));
                }
                else {
                    rowNumberType = null;
                }
            }
            else {
                rowNumberType = null;
            }
            if (sessionUidColumn != null) {
                final ColumnReference sessionUidColumnReference = new ColumnReference((String)null, sessionUidColumn.getColumnName(), false, null, sessionUidColumn.getJdbcMapping());
                insertStatement.getTargetColumns().add(sessionUidColumnReference);
                targetPathColumns.add(new Assignment(sessionUidColumnReference, this.sessionUidParameter));
            }
            final List<SqmValues> sqmValuesList = ((SqmInsertValuesStatement)this.sqmInsertStatement).getValuesList();
            final List<Values> valuesList = new ArrayList<Values>(sqmValuesList.size());
            for (int i = 0; i < sqmValuesList.size(); ++i) {
                final Values values = converterDelegate.visitValues(sqmValuesList.get(i));
                additionalInsertValues.applyValues(values);
                if (rowNumberType != null) {
                    values.getExpressions().add(new QueryLiteral<Object>(rowNumberType.getJavaTypeDescriptor().wrap(i + 1, this.sessionFactory.getWrapperOptions()), rowNumberType));
                }
                if (this.sessionUidParameter != null) {
                    values.getExpressions().add(this.sessionUidParameter);
                }
                valuesList.add(values);
            }
            insertStatement.setValuesList(valuesList);
        }
        final ConflictClause conflictClause = converterDelegate.visitConflictClause(this.sqmInsertStatement.getConflictClause());
        converterDelegate.pruneTableGroupJoins();
        final Map<String, TableReference> tableReferenceByAlias = (Map<String, TableReference>)CollectionHelper.mapOfSize(insertingTableGroup.getTableReferenceJoins().size() + 1);
        final TableReference primaryTableReference = insertingTableGroup.getPrimaryTableReference();
        final Map<String, TableReference> obj = tableReferenceByAlias;
        Objects.requireNonNull(obj);
        this.collectTableReference(primaryTableReference, (BiConsumer<String, TableReference>)obj::put);
        for (int j = 0; j < insertingTableGroup.getTableReferenceJoins().size(); ++j) {
            final TableReferenceJoin tableReferenceJoin = insertingTableGroup.getTableReferenceJoins().get(j);
            final Map<String, TableReference> obj2 = tableReferenceByAlias;
            Objects.requireNonNull(obj2);
            this.collectTableReference(tableReferenceJoin, (BiConsumer<String, TableReference>)obj2::put);
        }
        return this.buildExecutionDelegate(this.sqmInsertStatement, converterDelegate, this.entityTable, this.afterUseAction, this.sessionUidAccess, this.domainParameterXref, insertingTableGroup, tableReferenceByAlias, targetPathColumns, insertStatement, conflictClause, this.sessionUidParameter, executionContext);
    }
    
    protected ExecutionDelegate buildExecutionDelegate(final SqmInsertStatement<?> sqmInsert, final MultiTableSqmMutationConverter sqmConverter, final TemporaryTable entityTable, final AfterUseAction afterUseAction, final Function<SharedSessionContractImplementor, String> sessionUidAccess, final DomainParameterXref domainParameterXref, final TableGroup insertingTableGroup, final Map<String, TableReference> tableReferenceByAlias, final List<Assignment> assignments, final InsertSelectStatement insertStatement, final ConflictClause conflictClause, final JdbcParameter sessionUidParameter, final DomainQueryExecutionContext executionContext) {
        return new InsertExecutionDelegate(this.sqmInsertStatement, sqmConverter, entityTable, afterUseAction, sessionUidAccess, domainParameterXref, insertingTableGroup, tableReferenceByAlias, assignments, insertStatement, conflictClause, sessionUidParameter, executionContext);
    }
    
    private void collectTableReference(final TableReference tableReference, final BiConsumer<String, TableReference> consumer) {
        consumer.accept(tableReference.getIdentificationVariable(), tableReference);
    }
    
    private void collectTableReference(final TableReferenceJoin tableReferenceJoin, final BiConsumer<String, TableReference> consumer) {
        this.collectTableReference(tableReferenceJoin.getJoinedTableReference(), consumer);
    }
    
    static {
        log = Logger.getLogger(TableBasedInsertHandler.class);
    }
    
    public interface ExecutionDelegate
    {
        int execute(final ExecutionContext p0);
    }
}
