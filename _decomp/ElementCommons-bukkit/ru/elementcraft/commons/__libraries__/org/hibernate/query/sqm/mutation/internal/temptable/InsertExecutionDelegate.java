// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable;

import ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced.Optimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.OptimizableGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValuesMutationDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.Binder;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.InsertGeneratedIdentifierDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTableColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicEntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.TableGroupImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.BulkInsertionCapableIdentifierGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.UnionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingImpl;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.ConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.MultiTableSqmMutationConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertStatement;

public class InsertExecutionDelegate implements TableBasedInsertHandler.ExecutionDelegate
{
    private final SqmInsertStatement<?> sqmInsert;
    private final MultiTableSqmMutationConverter sqmConverter;
    private final TemporaryTable entityTable;
    private final AfterUseAction afterUseAction;
    private final Function<SharedSessionContractImplementor, String> sessionUidAccess;
    private final DomainParameterXref domainParameterXref;
    private final TableGroup updatingTableGroup;
    private final InsertSelectStatement insertStatement;
    private final ConflictClause conflictClause;
    private final EntityMappingType entityDescriptor;
    private final JdbcParameterBindings jdbcParameterBindings;
    private final JdbcParameter sessionUidParameter;
    private final Map<TableReference, List<Assignment>> assignmentsByTable;
    private final SessionFactoryImplementor sessionFactory;
    
    public InsertExecutionDelegate(final SqmInsertStatement<?> sqmInsert, final MultiTableSqmMutationConverter sqmConverter, final TemporaryTable entityTable, final AfterUseAction afterUseAction, final Function<SharedSessionContractImplementor, String> sessionUidAccess, final DomainParameterXref domainParameterXref, final TableGroup insertingTableGroup, final Map<String, TableReference> tableReferenceByAlias, final List<Assignment> assignments, final InsertSelectStatement insertStatement, final ConflictClause conflictClause, final JdbcParameter sessionUidParameter, final DomainQueryExecutionContext executionContext) {
        this.sqmInsert = sqmInsert;
        this.sqmConverter = sqmConverter;
        this.entityTable = entityTable;
        this.afterUseAction = afterUseAction;
        this.sessionUidAccess = sessionUidAccess;
        this.domainParameterXref = domainParameterXref;
        this.updatingTableGroup = insertingTableGroup;
        this.conflictClause = conflictClause;
        this.sessionUidParameter = sessionUidParameter;
        this.insertStatement = insertStatement;
        this.sessionFactory = executionContext.getSession().getFactory();
        final ModelPartContainer updatingModelPart = insertingTableGroup.getModelPart();
        assert updatingModelPart instanceof EntityMappingType;
        this.entityDescriptor = (EntityMappingType)updatingModelPart;
        this.assignmentsByTable = (Map<TableReference, List<Assignment>>)CollectionHelper.mapOfSize(insertingTableGroup.getTableReferenceJoins().size() + 1);
        final QueryParameterBindings queryParameterBindings = executionContext.getQueryParameterBindings();
        Objects.requireNonNull(sqmConverter);
        this.jdbcParameterBindings = SqmUtil.createJdbcParameterBindings(queryParameterBindings, domainParameterXref, SqmUtil.generateJdbcParamsXref(domainParameterXref, sqmConverter::getJdbcParamsBySqmParam), (MappingMetamodel)this.sessionFactory.getRuntimeMetamodels().getMappingMetamodel(), navigablePath -> insertingTableGroup, (SqmParameterMappingModelResolutionAccess)new SqmParameterMappingModelResolutionAccess() {
            @Override
            public <T> MappingModelExpressible<T> getResolvedMappingModelType(final SqmParameter<T> parameter) {
                return (MappingModelExpressible)sqmConverter.getSqmParameterMappingModelExpressibleResolutions().get(parameter);
            }
        }, executionContext.getSession());
        for (int i = 0; i < assignments.size(); ++i) {
            final Assignment assignment = assignments.get(i);
            final Assignable assignable = assignment.getAssignable();
            final List<ColumnReference> assignmentColumnRefs = assignable.getColumnReferences();
            TableReference assignmentTableReference = null;
            for (int c = 0; c < assignmentColumnRefs.size(); ++c) {
                final ColumnReference columnReference = assignmentColumnRefs.get(c);
                final TableReference tableReference = this.resolveTableReference(columnReference, insertingTableGroup, tableReferenceByAlias);
                if (assignmentTableReference != null && assignmentTableReference != tableReference) {
                    throw new SemanticException("Assignment referred to columns from multiple tables: " + i);
                }
                assignmentTableReference = tableReference;
            }
            this.assignmentsByTable.computeIfAbsent(assignmentTableReference, k -> new ArrayList()).add(assignment);
        }
    }
    
    @Override
    public int execute(final ExecutionContext executionContext) {
        ExecuteWithTemporaryTableHelper.performBeforeTemporaryTableUseActions(this.entityTable, executionContext);
        try {
            if (this.sessionUidParameter != null) {
                this.jdbcParameterBindings.addBinding(this.sessionUidParameter, new JdbcParameterBindingImpl(this.entityTable.getSessionUidColumn().getJdbcMapping(), UUID.fromString(this.sessionUidAccess.apply(executionContext.getSession()))));
            }
            final int rows = ExecuteWithTemporaryTableHelper.saveIntoTemporaryTable(this.insertStatement, this.jdbcParameterBindings, executionContext);
            if (rows != 0) {
                final AbstractEntityPersister persister = (AbstractEntityPersister)this.entityDescriptor.getEntityPersister();
                final int tableSpan = persister.getTableSpan();
                final int insertedRows = this.insertRootTable(persister.getTableName(0), rows, persister.getKeyColumns(0), executionContext);
                if (persister.hasDuplicateTables()) {
                    final String[] insertedTables = new String[tableSpan];
                    insertedTables[0] = persister.getTableName(0);
                    for (int i = 1; i < tableSpan; ++i) {
                        if (!persister.isInverseTable(i)) {
                            final String tableName = persister.getTableName(i);
                            insertedTables[i] = tableName;
                            if (ArrayHelper.indexOf(insertedTables, i, tableName) == -1) {
                                this.insertTable(tableName, persister.getKeyColumns(i), persister.isNullableTable(i), executionContext);
                            }
                        }
                    }
                }
                else {
                    for (int j = 1; j < tableSpan; ++j) {
                        this.insertTable(persister.getTableName(j), persister.getKeyColumns(j), persister.isNullableTable(j), executionContext);
                    }
                }
                return insertedRows;
            }
            return rows;
        }
        finally {
            ExecuteWithTemporaryTableHelper.performAfterTemporaryTableUseActions(this.entityTable, this.sessionUidAccess, this.afterUseAction, executionContext);
        }
    }
    
    private TableReference resolveTableReference(final ColumnReference columnReference, final TableGroup updatingTableGroup, final Map<String, TableReference> tableReferenceByAlias) {
        if (columnReference.getQualifier() == null) {
            return null;
        }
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
    
    private int insertRootTable(final String tableExpression, final int rows, final String[] keyColumns, final ExecutionContext executionContext) {
        final TableReference updatingTableReference = this.updatingTableGroup.getTableReference(this.updatingTableGroup.getNavigablePath(), tableExpression, true);
        final EntityPersister entityPersister = this.entityDescriptor.getEntityPersister();
        final Generator generator = entityPersister.getGenerator();
        final List<Assignment> assignments = this.assignmentsByTable.get(updatingTableReference);
        if ((assignments == null || assignments.isEmpty()) && !generator.generatedOnExecution() && (!(generator instanceof BulkInsertionCapableIdentifierGenerator) || ((BulkInsertionCapableIdentifierGenerator)generator).supportsBulkInsertionIdentifierGeneration())) {
            throw new IllegalStateException("There must be at least a single root table assignment");
        }
        final NamedTableReference dmlTableReference = this.resolveUnionTableReference(updatingTableReference, tableExpression);
        final QuerySpec querySpec = new QuerySpec(true);
        final NamedTableReference temporaryTableReference = new NamedTableReference(this.insertStatement.getTargetTable().getTableExpression(), "hte_tmp");
        final TableGroupImpl temporaryTableGroup = new TableGroupImpl(this.updatingTableGroup.getNavigablePath(), null, temporaryTableReference, this.entityDescriptor);
        querySpec.getFromClause().addRoot(temporaryTableGroup);
        if (this.insertStatement.getValuesList().size() == 1) {
            querySpec.setFetchClauseExpression(new QueryLiteral<Object>((Object)1, executionContext.getSession().getFactory().getNodeBuilder().getIntegerType()), FetchClauseType.ROWS_ONLY);
        }
        final InsertSelectStatement insertStatement = new InsertSelectStatement(dmlTableReference);
        insertStatement.setConflictClause(this.conflictClause);
        insertStatement.setSourceSelectStatement(querySpec);
        if (assignments != null) {
            for (final Assignment assignment : assignments) {
                final Assignable assignable = assignment.getAssignable();
                insertStatement.addTargetColumnReferences(assignable.getColumnReferences());
                for (final ColumnReference columnReference : assignable.getColumnReferences()) {
                    querySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(new ColumnReference(temporaryTableReference.getIdentificationVariable(), columnReference.getColumnExpression(), false, null, columnReference.getJdbcMapping())));
                }
            }
        }
        final JdbcServices jdbcServices = this.sessionFactory.getJdbcServices();
        final SharedSessionContractImplementor session = executionContext.getSession();
        Map<Object, Object> entityTableToRootIdentity;
        if (generator.generatedOnExecution()) {
            final BasicEntityIdentifierMapping identifierMapping = (BasicEntityIdentifierMapping)this.entityDescriptor.getIdentifierMapping();
            final QuerySpec idSelectQuerySpec = new QuerySpec(true);
            idSelectQuerySpec.getFromClause().addRoot(temporaryTableGroup);
            final ColumnReference columnReference2 = new ColumnReference((String)null, "HTE_IDENTITY", false, null, identifierMapping.getJdbcMapping());
            idSelectQuerySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(0, columnReference2));
            idSelectQuerySpec.addSortSpecification(new SortSpecification(columnReference2, SortDirection.ASCENDING));
            final SelectStatement selectStatement = new SelectStatement(idSelectQuerySpec, (List<DomainResult<?>>)Collections.singletonList(new BasicFetch(0, null, null, identifierMapping, FetchTiming.IMMEDIATE, null, false)));
            final JdbcOperationQuerySelect jdbcSelect = jdbcServices.getJdbcEnvironment().getSqlAstTranslatorFactory().buildSelectTranslator(this.sessionFactory, selectStatement).translate(null, executionContext.getQueryOptions());
            final List<Object> list = jdbcServices.getJdbcSelectExecutor().list(jdbcSelect, JdbcParameterBindings.NO_BINDINGS, executionContext, null, (Class<Object>)null, ListResultsConsumer.UniqueSemantic.NONE, rows);
            entityTableToRootIdentity = new LinkedHashMap<Object, Object>(list.size());
            for (final Object o : list) {
                entityTableToRootIdentity.put(o, null);
            }
            querySpec.applyPredicate(new ComparisonPredicate(columnReference2, ComparisonOperator.EQUAL, new JdbcParameterImpl(identifierMapping.getJdbcMapping())));
        }
        else {
            entityTableToRootIdentity = null;
            if (this.needsIdentifierGeneration(generator) && insertStatement.getTargetColumns().stream().noneMatch(c -> keyColumns[0].equals(c.getColumnExpression()))) {
                final BasicEntityIdentifierMapping identifierMapping = (BasicEntityIdentifierMapping)this.entityDescriptor.getIdentifierMapping();
                final JdbcParameter rowNumber = new JdbcParameterImpl(identifierMapping.getJdbcMapping());
                final JdbcParameter rootIdentity = new JdbcParameterImpl(identifierMapping.getJdbcMapping());
                final List<Assignment> temporaryTableAssignments = new ArrayList<Assignment>(1);
                final ColumnReference idColumnReference = new ColumnReference((String)null, identifierMapping);
                temporaryTableAssignments.add(new Assignment(idColumnReference, rootIdentity));
                TemporaryTableColumn rowNumberColumn;
                TemporaryTableColumn sessionUidColumn;
                Predicate sessionUidPredicate;
                if (this.entityTable.getSessionUidColumn() == null) {
                    rowNumberColumn = this.entityTable.getColumns().get(this.entityTable.getColumns().size() - 1);
                    sessionUidColumn = null;
                    sessionUidPredicate = null;
                }
                else {
                    rowNumberColumn = this.entityTable.getColumns().get(this.entityTable.getColumns().size() - 2);
                    sessionUidColumn = this.entityTable.getSessionUidColumn();
                    sessionUidPredicate = new ComparisonPredicate(new ColumnReference((String)null, sessionUidColumn.getColumnName(), false, null, sessionUidColumn.getJdbcMapping()), ComparisonOperator.EQUAL, this.sessionUidParameter);
                }
                final UpdateStatement updateStatement = new UpdateStatement(temporaryTableReference, temporaryTableAssignments, Predicate.combinePredicates(new ComparisonPredicate(new ColumnReference((String)null, rowNumberColumn.getColumnName(), false, null, rowNumberColumn.getJdbcMapping()), ComparisonOperator.EQUAL, rowNumber), sessionUidPredicate));
                final JdbcOperationQueryMutation jdbcUpdate = (JdbcOperationQueryMutation)jdbcServices.getJdbcEnvironment().getSqlAstTranslatorFactory().buildMutationTranslator(this.sessionFactory, updateStatement).translate(null, executionContext.getQueryOptions());
                final JdbcParameterBindings updateBindings = new JdbcParameterBindingsImpl(2);
                if (sessionUidColumn != null) {
                    updateBindings.addBinding(this.sessionUidParameter, new JdbcParameterBindingImpl(sessionUidColumn.getJdbcMapping(), UUID.fromString(this.sessionUidAccess.apply(session))));
                }
                final BeforeExecutionGenerator beforeExecutionGenerator = (BeforeExecutionGenerator)generator;
                for (int i = 0; i < rows; ++i) {
                    updateBindings.addBinding(rowNumber, new JdbcParameterBindingImpl(rowNumberColumn.getJdbcMapping(), i + 1));
                    updateBindings.addBinding(rootIdentity, new JdbcParameterBindingImpl(identifierMapping.getJdbcMapping(), beforeExecutionGenerator.generate(session, null, null, EventType.INSERT)));
                    jdbcServices.getJdbcMutationExecutor().execute(jdbcUpdate, updateBindings, sql -> session.getJdbcCoordinator().getStatementPreparer().prepareStatement(sql), (integer, preparedStatement) -> {}, executionContext);
                }
                insertStatement.addTargetColumnReferences(new ColumnReference((String)null, keyColumns[0], false, null, identifierMapping.getJdbcMapping()));
                querySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(new ColumnReference(temporaryTableReference.getIdentificationVariable(), idColumnReference.getColumnExpression(), false, null, idColumnReference.getJdbcMapping())));
            }
        }
        final JdbcOperationQueryMutation jdbcInsert = (JdbcOperationQueryMutation)jdbcServices.getJdbcEnvironment().getSqlAstTranslatorFactory().buildMutationTranslator(this.sessionFactory, insertStatement).translate(null, executionContext.getQueryOptions());
        if (generator.generatedOnExecution()) {
            final GeneratedValuesMutationDelegate insertDelegate = this.entityDescriptor.getEntityPersister().getInsertDelegate();
            final InsertGeneratedIdentifierDelegate identifierDelegate = (InsertGeneratedIdentifierDelegate)insertDelegate;
            final String finalSql = identifierDelegate.prepareIdentifierGeneratingInsert(jdbcInsert.getSqlString());
            final BasicEntityIdentifierMapping identifierMapping2 = (BasicEntityIdentifierMapping)this.entityDescriptor.getIdentifierMapping();
            final ValueBinder jdbcValueBinder = identifierMapping2.getJdbcMapping().getJdbcValueBinder();
            for (final Map.Entry<Object, Object> entry : entityTableToRootIdentity.entrySet()) {
                final GeneratedValues generatedValues = identifierDelegate.performInsertReturning(finalSql, session, new Binder() {
                    @Override
                    public void bindValues(final PreparedStatement ps) throws SQLException {
                        jdbcValueBinder.bind(ps, entry.getKey(), 1, session);
                    }
                    
                    @Override
                    public Object getEntity() {
                        return null;
                    }
                });
                final Object rootIdentity2 = generatedValues.getGeneratedValue(identifierMapping2);
                entry.setValue(rootIdentity2);
            }
            final JdbcParameter entityIdentity = new JdbcParameterImpl(identifierMapping2.getJdbcMapping());
            final JdbcParameter rootIdentity3 = new JdbcParameterImpl(identifierMapping2.getJdbcMapping());
            final List<Assignment> temporaryTableAssignments2 = new ArrayList<Assignment>(1);
            temporaryTableAssignments2.add(new Assignment(new ColumnReference((String)null, identifierMapping2), rootIdentity3));
            final UpdateStatement updateStatement2 = new UpdateStatement(temporaryTableReference, temporaryTableAssignments2, new ComparisonPredicate(new ColumnReference((String)null, "HTE_IDENTITY", false, null, identifierMapping2.getJdbcMapping()), ComparisonOperator.EQUAL, entityIdentity));
            final JdbcOperationQueryMutation jdbcUpdate2 = (JdbcOperationQueryMutation)jdbcServices.getJdbcEnvironment().getSqlAstTranslatorFactory().buildMutationTranslator(this.sessionFactory, updateStatement2).translate(null, executionContext.getQueryOptions());
            final JdbcParameterBindings updateBindings2 = new JdbcParameterBindingsImpl(2);
            for (final Map.Entry<Object, Object> entry2 : entityTableToRootIdentity.entrySet()) {
                final JdbcMapping jdbcMapping = identifierMapping2.getJdbcMapping();
                updateBindings2.addBinding(entityIdentity, new JdbcParameterBindingImpl(jdbcMapping, entry2.getKey()));
                updateBindings2.addBinding(rootIdentity3, new JdbcParameterBindingImpl(jdbcMapping, entry2.getValue()));
                jdbcServices.getJdbcMutationExecutor().execute(jdbcUpdate2, updateBindings2, sql -> session.getJdbcCoordinator().getStatementPreparer().prepareStatement(sql), (integer, preparedStatement) -> {}, executionContext);
            }
            return entityTableToRootIdentity.size();
        }
        return jdbcServices.getJdbcMutationExecutor().execute(jdbcInsert, JdbcParameterBindings.NO_BINDINGS, sql -> session.getJdbcCoordinator().getStatementPreparer().prepareStatement(sql), (integer, preparedStatement) -> {}, executionContext);
    }
    
    private boolean needsIdentifierGeneration(final Generator identifierGenerator) {
        if (identifierGenerator instanceof OptimizableGenerator) {
            final Optimizer optimizer = ((OptimizableGenerator)identifierGenerator).getOptimizer();
            return (optimizer != null && optimizer.getIncrementSize() > 1) || (identifierGenerator instanceof BulkInsertionCapableIdentifierGenerator && !((BulkInsertionCapableIdentifierGenerator)identifierGenerator).supportsBulkInsertionIdentifierGeneration());
        }
        return false;
    }
    
    private void insertTable(final String tableExpression, final String[] keyColumns, final boolean nullableTable, final ExecutionContext executionContext) {
        final TableReference updatingTableReference = this.updatingTableGroup.getTableReference(this.updatingTableGroup.getNavigablePath(), tableExpression, true);
        final List<Assignment> assignments = this.assignmentsByTable.get(updatingTableReference);
        if (nullableTable && (assignments == null || assignments.isEmpty())) {
            return;
        }
        final NamedTableReference dmlTargetTableReference = this.resolveUnionTableReference(updatingTableReference, tableExpression);
        final QuerySpec querySpec = new QuerySpec(true);
        final NamedTableReference temporaryTableReference = new NamedTableReference(this.insertStatement.getTargetTable().getTableExpression(), "hte_tmp");
        final TableGroupImpl temporaryTableGroup = new TableGroupImpl(this.updatingTableGroup.getNavigablePath(), null, temporaryTableReference, this.entityDescriptor);
        querySpec.getFromClause().addRoot(temporaryTableGroup);
        final InsertSelectStatement insertStatement = new InsertSelectStatement(dmlTargetTableReference);
        insertStatement.setSourceSelectStatement(querySpec);
        if (assignments != null && !assignments.isEmpty()) {
            for (final Assignment assignment : assignments) {
                insertStatement.addTargetColumnReferences(assignment.getAssignable().getColumnReferences());
                for (final ColumnReference columnReference : assignment.getAssignable().getColumnReferences()) {
                    querySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(new ColumnReference(temporaryTableReference.getIdentificationVariable(), columnReference.getColumnExpression(), false, null, columnReference.getJdbcMapping())));
                }
            }
        }
        final String targetKeyColumnName = keyColumns[0];
        final AbstractEntityPersister entityPersister = (AbstractEntityPersister)this.entityDescriptor.getEntityPersister();
        final Generator identifierGenerator = entityPersister.getGenerator();
        boolean needsKeyInsert;
        if (identifierGenerator.generatedOnExecution()) {
            needsKeyInsert = true;
        }
        else if (identifierGenerator instanceof OptimizableGenerator) {
            final Optimizer optimizer = ((OptimizableGenerator)identifierGenerator).getOptimizer();
            needsKeyInsert = (optimizer != null && optimizer.getIncrementSize() > 1);
        }
        else {
            needsKeyInsert = true;
        }
        if (needsKeyInsert && insertStatement.getTargetColumns().stream().noneMatch(c -> targetKeyColumnName.equals(c.getColumnExpression()))) {
            final BasicEntityIdentifierMapping identifierMapping = (BasicEntityIdentifierMapping)this.entityDescriptor.getIdentifierMapping();
            insertStatement.addTargetColumnReferences(new ColumnReference(dmlTargetTableReference.getIdentificationVariable(), targetKeyColumnName, false, null, identifierMapping.getJdbcMapping()));
            querySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(new ColumnReference(temporaryTableReference.getIdentificationVariable(), identifierMapping)));
        }
        final JdbcServices jdbcServices = this.sessionFactory.getJdbcServices();
        final JdbcOperationQueryMutation jdbcInsert = (JdbcOperationQueryMutation)jdbcServices.getJdbcEnvironment().getSqlAstTranslatorFactory().buildMutationTranslator(this.sessionFactory, insertStatement).translate(null, executionContext.getQueryOptions());
        jdbcServices.getJdbcMutationExecutor().execute(jdbcInsert, JdbcParameterBindings.NO_BINDINGS, sql -> executionContext.getSession().getJdbcCoordinator().getStatementPreparer().prepareStatement(sql), (integer, preparedStatement) -> {}, executionContext);
    }
}
