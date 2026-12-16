// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.cte;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.UnionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.DerivedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SetOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Star;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.QueryPartTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ExistsPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.StandardTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.ConflictClause;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import java.util.function.BiConsumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Joinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmStar;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced.Optimizer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.BaseSqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerSingularReturnImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmJdbcExecutionContextAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmParameterMappingModelResolutionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.JdbcParameterBySqmParameterAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.TableGroupImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SelfRenderingSqlFragmentExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.BulkInsertionCapableIdentifierGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.BinaryArithmeticExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.BinaryArithmeticOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.OptimizableGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteMaterialization;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.ValuesTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.Values;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertValuesStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.SqmInsertStrategyHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import java.util.AbstractMap;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.SqmPathInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import java.util.Map;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.MultiTableSqmMutationConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteColumn;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.InsertHandler;

public class CteInsertHandler implements InsertHandler
{
    public static final String DML_RESULT_TABLE_NAME_PREFIX = "dml_cte_";
    public static final String CTE_TABLE_IDENTIFIER = "id";
    public static final String ROW_NUMBERS_WITH_SEQUENCE_VALUE = "rows_with_next_val";
    private final SqmInsertStatement<?> sqmStatement;
    private final SessionFactoryImplementor sessionFactory;
    private final EntityMappingType entityDescriptor;
    private final CteTable cteTable;
    private final DomainParameterXref domainParameterXref;
    
    public CteInsertHandler(final CteTable cteTable, final SqmInsertStatement<?> sqmStatement, final DomainParameterXref domainParameterXref, final SessionFactoryImplementor sessionFactory) {
        this.sqmStatement = sqmStatement;
        this.sessionFactory = sessionFactory;
        final String entityName = this.sqmStatement.getTarget().getModel().getHibernateEntityName();
        this.entityDescriptor = sessionFactory.getRuntimeMetamodels().getEntityMappingType(entityName);
        this.cteTable = cteTable;
        this.domainParameterXref = domainParameterXref;
    }
    
    public static CteTable createCteTable(final CteTable sqmCteTable, final List<CteColumn> sqmCteColumns, final SessionFactoryImplementor factory) {
        return new CteTable(sqmCteTable.getTableExpression(), sqmCteColumns);
    }
    
    public SqmInsertStatement<?> getSqmStatement() {
        return this.sqmStatement;
    }
    
    public EntityMappingType getEntityDescriptor() {
        return this.entityDescriptor;
    }
    
    public CteTable getCteTable() {
        return this.cteTable;
    }
    
    public SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
    
    public DomainParameterXref getDomainParameterXref() {
        return this.domainParameterXref;
    }
    
    @Override
    public int execute(final DomainQueryExecutionContext executionContext) {
        final SqmInsertStatement<?> sqmInsertStatement = this.getSqmStatement();
        final SessionFactoryImplementor factory = executionContext.getSession().getFactory();
        final EntityPersister entityDescriptor = this.getEntityDescriptor().getEntityPersister();
        String explicitDmlTargetAlias;
        if (sqmInsertStatement.getTarget().getExplicitAlias() == null) {
            explicitDmlTargetAlias = "dml_target";
        }
        else {
            explicitDmlTargetAlias = sqmInsertStatement.getTarget().getExplicitAlias();
        }
        final MultiTableSqmMutationConverter sqmConverter = new MultiTableSqmMutationConverter(entityDescriptor, sqmInsertStatement, sqmInsertStatement.getTarget(), explicitDmlTargetAlias, this.domainParameterXref, executionContext.getQueryOptions(), executionContext.getSession().getLoadQueryInfluencers(), executionContext.getQueryParameterBindings(), factory);
        final TableGroup insertingTableGroup = sqmConverter.getMutatingTableGroup();
        final int size = this.sqmStatement.getInsertionTargetPaths().size();
        final List<Map.Entry<List<CteColumn>, Assignment>> targetPathColumns = new ArrayList<Map.Entry<List<CteColumn>, Assignment>>(size);
        final List<CteColumn> targetPathCteColumns = new ArrayList<CteColumn>(size);
        final BaseSqmToSqlAstConverter.AdditionalInsertValues additionalInsertValues = sqmConverter.visitInsertionTargetPaths((assignable, columnReferences) -> {
            final SqmPathInterpretation<?> pathInterpretation = (SqmPathInterpretation<?>)assignable;
            final int offset = CteTable.determineModelPartStartIndex(entityDescriptor, pathInterpretation.getExpressionType());
            if (offset == -1) {
                throw new IllegalStateException("Couldn't find matching cte column for: " + ((Expression)assignable).getExpressionType());
            }
            else {
                final int end = offset + pathInterpretation.getExpressionType().getJdbcTypeCount();
                final List<CteColumn> columns = this.cteTable.getCteColumns().subList(offset, end);
                targetPathCteColumns.addAll(columns);
                new AbstractMap.SimpleEntry(columns, new Assignment(assignable, (Expression)assignable));
                final AbstractMap.SimpleEntry simpleEntry;
                targetPathColumns.add(simpleEntry);
                return;
            }
        }, sqmInsertStatement, entityDescriptor, insertingTableGroup);
        final boolean assignsId = targetPathCteColumns.contains(this.cteTable.getCteColumns().get(0));
        final Stack<SqlAstProcessingState> processingStateStack = sqmConverter.getProcessingStateStack();
        final SqlAstProcessingState oldState = processingStateStack.pop();
        Statement queryStatement;
        if (sqmInsertStatement instanceof SqmInsertSelectStatement) {
            final QueryPart queryPart = sqmConverter.visitQueryPart(((SqmInsertSelectStatement)sqmInsertStatement).getSelectQueryPart());
            final QuerySpec querySpec;
            queryPart.visitQuerySpecs(querySpec -> {
                if (additionalInsertValues.applySelections(querySpec, this.sessionFactory)) {
                    final CteColumn rowNumberColumn3 = this.cteTable.getCteColumns().get(this.cteTable.getCteColumns().size() - 1);
                    targetPathCteColumns.set(targetPathCteColumns.size() - 1, rowNumberColumn3);
                }
                if (!assignsId && entityDescriptor.getGenerator().generatedOnExecution()) {
                    querySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(0, SqmInsertStrategyHelper.createRowNumberingExpression(querySpec, this.sessionFactory)));
                }
                return;
            });
            queryStatement = new SelectStatement(queryPart);
        }
        else {
            final List<SqmValues> sqmValuesList = ((SqmInsertValuesStatement)sqmInsertStatement).getValuesList();
            final List<Values> valuesList = new ArrayList<Values>(sqmValuesList.size());
            for (final SqmValues sqmValues : sqmValuesList) {
                final Values values = sqmConverter.visitValues(sqmValues);
                additionalInsertValues.applyValues(values);
                valuesList.add(values);
            }
            final QuerySpec querySpec = new QuerySpec(true);
            final NavigablePath navigablePath = new NavigablePath(entityDescriptor.getRootPathName());
            final List<String> columnNames = new ArrayList<String>(targetPathColumns.size());
            final String valuesAlias = insertingTableGroup.getPrimaryTableReference().getIdentificationVariable();
            for (final Map.Entry<List<CteColumn>, Assignment> entry : targetPathColumns) {
                for (final ColumnReference columnReference : entry.getValue().getAssignable().getColumnReferences()) {
                    columnNames.add(columnReference.getColumnExpression());
                    querySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(0, columnReference.getQualifier().equals(valuesAlias) ? columnReference : new ColumnReference(valuesAlias, columnReference.getColumnExpression(), false, null, columnReference.getJdbcMapping())));
                }
            }
            final ValuesTableGroup valuesTableGroup = new ValuesTableGroup(navigablePath, entityDescriptor.getEntityPersister(), valuesList, insertingTableGroup.getPrimaryTableReference().getIdentificationVariable(), columnNames, true, factory);
            querySpec.getFromClause().addRoot(valuesTableGroup);
            queryStatement = new SelectStatement(querySpec);
        }
        processingStateStack.push(oldState);
        sqmConverter.pruneTableGroupJoins();
        if (!assignsId && entityDescriptor.getGenerator().generatedOnExecution()) {
            final CteColumn rowNumberColumn = this.cteTable.getCteColumns().get(this.cteTable.getCteColumns().size() - 1);
            targetPathCteColumns.add(rowNumberColumn);
        }
        final CteTable entityCteTable = createCteTable(this.getCteTable(), targetPathCteColumns, factory);
        final QuerySpec querySpec2 = new QuerySpec(true, 1);
        final List<DomainResult<?>> domainResults = new ArrayList<DomainResult<?>>(1);
        final SelectStatement statement = new SelectStatement(querySpec2, domainResults);
        CteStatement entityCte;
        if (additionalInsertValues.requiresRowNumberIntermediate()) {
            final CteTable fullEntityCteTable = this.getCteTable();
            final String baseTableName = "base_" + entityCteTable.getTableExpression();
            final CteStatement baseEntityCte = new CteStatement(entityCteTable.withName(baseTableName), queryStatement, CteMaterialization.MATERIALIZED);
            statement.addCteStatement(baseEntityCte);
            final CteColumn rowNumberColumn2 = fullEntityCteTable.getCteColumns().get(fullEntityCteTable.getCteColumns().size() - 1);
            final ColumnReference rowNumberColumnReference = new ColumnReference("e", rowNumberColumn2.getColumnExpression(), false, null, rowNumberColumn2.getJdbcMapping());
            final CteColumn idColumn = fullEntityCteTable.getCteColumns().get(0);
            final BasicValuedMapping idType = (BasicValuedMapping)idColumn.getJdbcMapping();
            final Optimizer optimizer = ((OptimizableGenerator)entityDescriptor.getGenerator()).getOptimizer();
            final BasicValuedMapping integerType = (BasicValuedMapping)rowNumberColumn2.getJdbcMapping();
            final Expression rowNumberMinusOneModuloIncrement = new BinaryArithmeticExpression(new BinaryArithmeticExpression(rowNumberColumnReference, BinaryArithmeticOperator.SUBTRACT, new QueryLiteral<Object>((Object)1, (SqlExpressible)rowNumberColumn2.getJdbcMapping()), integerType), BinaryArithmeticOperator.MODULO, new QueryLiteral<Object>((Object)optimizer.getIncrementSize(), integerType), integerType);
            final QuerySpec rowsWithSequenceQuery = new QuerySpec(true);
            rowsWithSequenceQuery.getFromClause().addRoot(new CteTableGroup(new NamedTableReference(baseTableName, "e")));
            rowsWithSequenceQuery.getSelectClause().addSqlSelection(new SqlSelectionImpl(0, rowNumberColumnReference));
            final String fragment = ((BulkInsertionCapableIdentifierGenerator)entityDescriptor.getGenerator()).determineBulkInsertionIdentifierGenerationSelectFragment(this.sessionFactory.getSqlStringGenerationContext());
            rowsWithSequenceQuery.getSelectClause().addSqlSelection(new SqlSelectionImpl(1, new SelfRenderingSqlFragmentExpression(fragment)));
            rowsWithSequenceQuery.applyPredicate(new ComparisonPredicate(rowNumberMinusOneModuloIncrement, ComparisonOperator.EQUAL, new QueryLiteral<Object>((Object)0, integerType)));
            final CteTable rowsWithSequenceCteTable = new CteTable("rows_with_next_val", List.of(rowNumberColumn2, idColumn));
            final SelectStatement rowsWithSequenceStatement = new SelectStatement(rowsWithSequenceQuery);
            final CteStatement rowsWithSequenceCte = new CteStatement(rowsWithSequenceCteTable, rowsWithSequenceStatement, CteMaterialization.MATERIALIZED);
            statement.addCteStatement(rowsWithSequenceCte);
            final QuerySpec entityQuery = new QuerySpec(true);
            final NavigablePath navigablePath2 = new NavigablePath(baseTableName);
            final TableGroup baseTableGroup = new TableGroupImpl(navigablePath2, null, new NamedTableReference(baseTableName, "e"), null);
            final TableGroup rowsWithSequenceTableGroup = new CteTableGroup(new NamedTableReference("rows_with_next_val", "t"));
            baseTableGroup.addTableGroupJoin(new TableGroupJoin(rowsWithSequenceTableGroup.getNavigablePath(), SqlAstJoinType.LEFT, rowsWithSequenceTableGroup, new ComparisonPredicate(new BinaryArithmeticExpression(rowNumberColumnReference, BinaryArithmeticOperator.SUBTRACT, rowNumberMinusOneModuloIncrement, integerType), ComparisonOperator.EQUAL, new ColumnReference("t", rowNumberColumn2.getColumnExpression(), false, null, rowNumberColumn2.getJdbcMapping()))));
            entityQuery.getFromClause().addRoot(baseTableGroup);
            entityQuery.getSelectClause().addSqlSelection(new SqlSelectionImpl(0, new BinaryArithmeticExpression(new ColumnReference("t", idColumn.getColumnExpression(), false, null, idColumn.getJdbcMapping()), BinaryArithmeticOperator.ADD, new BinaryArithmeticExpression(rowNumberColumnReference, BinaryArithmeticOperator.SUBTRACT, new ColumnReference("t", rowNumberColumn2.getColumnExpression(), false, null, rowNumberColumn2.getJdbcMapping()), integerType), idType)));
            CteTable finalEntityCteTable;
            if (targetPathCteColumns.contains(this.getCteTable().getCteColumns().get(0))) {
                finalEntityCteTable = entityCteTable;
            }
            else {
                targetPathCteColumns.add(0, this.getCteTable().getCteColumns().get(0));
                finalEntityCteTable = createCteTable(this.getCteTable(), targetPathCteColumns, factory);
            }
            final List<CteColumn> cteColumns = finalEntityCteTable.getCteColumns();
            for (int i = 1; i < cteColumns.size(); ++i) {
                final CteColumn cteColumn = cteColumns.get(i);
                entityQuery.getSelectClause().addSqlSelection(new SqlSelectionImpl(i, new ColumnReference("e", cteColumn.getColumnExpression(), false, null, cteColumn.getJdbcMapping())));
            }
            final SelectStatement entityStatement = new SelectStatement(entityQuery);
            entityCte = new CteStatement(finalEntityCteTable, entityStatement, CteMaterialization.MATERIALIZED);
            statement.addCteStatement(entityCte);
        }
        else if (!assignsId && entityDescriptor.getGenerator().generatedOnExecution()) {
            final String baseTableName2 = "base_" + entityCteTable.getTableExpression();
            final CteStatement baseEntityCte2 = new CteStatement(entityCteTable.withName(baseTableName2), queryStatement, CteMaterialization.MATERIALIZED);
            statement.addCteStatement(baseEntityCte2);
            targetPathCteColumns.add(0, this.cteTable.getCteColumns().get(0));
            final CteTable finalEntityCteTable2 = createCteTable(this.getCteTable(), targetPathCteColumns, factory);
            final QuerySpec finalQuerySpec = new QuerySpec(true);
            final SelectStatement finalQueryStatement = new SelectStatement(finalQuerySpec);
            entityCte = new CteStatement(finalEntityCteTable2, finalQueryStatement, CteMaterialization.MATERIALIZED);
        }
        else {
            entityCte = new CteStatement(entityCteTable, queryStatement, CteMaterialization.MATERIALIZED);
            statement.addCteStatement(entityCte);
        }
        final String baseInsertCte = this.addDmlCtes(statement, entityCte, targetPathColumns, assignsId, sqmConverter, sqmConverter.getJdbcParamsBySqmParam(), factory);
        final Expression count = this.createCountStar(factory, sqmConverter);
        domainResults.add(new BasicResult<Object>(0, null, ((SqlExpressible)count).getJdbcMapping()));
        querySpec2.getSelectClause().addSqlSelection(new SqlSelectionImpl(0, count));
        querySpec2.getFromClause().addRoot(new CteTableGroup(new NamedTableReference(baseInsertCte, "id")));
        final JdbcServices jdbcServices = factory.getJdbcServices();
        final SqlAstTranslator<JdbcOperationQuerySelect> translator = jdbcServices.getJdbcEnvironment().getSqlAstTranslatorFactory().buildSelectTranslator(factory, statement);
        final JdbcParameterBindings jdbcParameterBindings = SqmUtil.createJdbcParameterBindings(executionContext.getQueryParameterBindings(), this.domainParameterXref, SqmUtil.generateJdbcParamsXref(this.domainParameterXref, sqmConverter), (MappingMetamodel)factory.getRuntimeMetamodels().getMappingMetamodel(), navigablePath -> sqmConverter.getMutatingTableGroup(), (SqmParameterMappingModelResolutionAccess)new SqmParameterMappingModelResolutionAccess() {
            @Override
            public <T> MappingModelExpressible<T> getResolvedMappingModelType(final SqmParameter<T> parameter) {
                return (MappingModelExpressible)sqmConverter.getSqmParameterMappingModelExpressibleResolutions().get(parameter);
            }
        }, executionContext.getSession());
        final JdbcOperationQuerySelect select = translator.translate(jdbcParameterBindings, executionContext.getQueryOptions());
        executionContext.getSession().autoFlushIfRequired(select.getAffectedTableNames());
        final List<Object> list = jdbcServices.getJdbcSelectExecutor().list(select, jdbcParameterBindings, SqmJdbcExecutionContextAdapter.omittingLockingAndPaging(executionContext), RowTransformerSingularReturnImpl.instance(), null, ListResultsConsumer.UniqueSemantic.NONE, 1);
        return list.get(0).intValue();
    }
    
    protected Expression createCountStar(final SessionFactoryImplementor factory, final MultiTableSqmMutationConverter sqmConverter) {
        final SqmExpression<?> arg = new SqmStar(factory.getNodeBuilder());
        return factory.getQueryEngine().getSqmFunctionRegistry().findFunctionDescriptor("count").generateSqmExpression(arg, (ReturnableType<Object>)null, factory.getQueryEngine()).convertToSqlAst(sqmConverter);
    }
    
    protected String addDmlCtes(final CteContainer statement, final CteStatement queryCte, final List<Map.Entry<List<CteColumn>, Assignment>> assignments, final boolean assignsId, final MultiTableSqmMutationConverter sqmConverter, final Map<SqmParameter<?>, List<List<JdbcParameter>>> parameterResolutions, final SessionFactoryImplementor factory) {
        final TableGroup updatingTableGroup = sqmConverter.getMutatingTableGroup();
        final EntityMappingType entityDescriptor = this.getEntityDescriptor();
        final EntityPersister entityPersister = entityDescriptor.getEntityPersister();
        final String rootEntityName = entityPersister.getRootEntityName();
        final EntityPersister rootEntityDescriptor = factory.getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(rootEntityName);
        final String hierarchyRootTableName = ((Joinable)rootEntityDescriptor).getTableName();
        final TableReference hierarchyRootTableReference = updatingTableGroup.resolveTableReference(updatingTableGroup.getNavigablePath(), hierarchyRootTableName);
        assert hierarchyRootTableReference != null;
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
        final Map<TableReference, List<Map.Entry<List<CteColumn>, Assignment>>> assignmentsByTable = (Map<TableReference, List<Map.Entry<List<CteColumn>, Assignment>>>)CollectionHelper.mapOfSize(updatingTableGroup.getTableReferenceJoins().size() + 1);
        for (int j = 0; j < assignments.size(); ++j) {
            final Map.Entry<List<CteColumn>, Assignment> entry = assignments.get(j);
            final Assignment assignment = entry.getValue();
            final List<ColumnReference> assignmentColumnRefs = assignment.getAssignable().getColumnReferences();
            TableReference assignmentTableReference = null;
            for (int c = 0; c < assignmentColumnRefs.size(); ++c) {
                final ColumnReference columnReference = assignmentColumnRefs.get(c);
                final TableReference tableReference = this.resolveTableReference(columnReference, updatingTableGroup, tableReferenceByAlias);
                if (assignmentTableReference != null && !assignmentTableReference.equals(tableReference)) {
                    throw new IllegalStateException("Assignment referred to columns from multiple tables");
                }
                assignmentTableReference = tableReference;
            }
            assert assignmentTableReference != null;
            List<Map.Entry<List<CteColumn>, Assignment>> assignmentsForTable = assignmentsByTable.get(assignmentTableReference);
            if (assignmentsForTable == null) {
                assignmentsForTable = new ArrayList<Map.Entry<List<CteColumn>, Assignment>>();
                assignmentsByTable.put(assignmentTableReference, assignmentsForTable);
            }
            assignmentsForTable.add(entry);
        }
        final AbstractEntityPersister persister = (AbstractEntityPersister)entityDescriptor.getEntityPersister();
        final String rootTableName = persister.getTableName(0);
        final TableReference rootTableReference = updatingTableGroup.getTableReference(updatingTableGroup.getNavigablePath(), rootTableName, true);
        final Generator identifierGenerator = entityDescriptor.getEntityPersister().getGenerator();
        final List<Map.Entry<List<CteColumn>, Assignment>> tableAssignments = assignmentsByTable.get(rootTableReference);
        if ((tableAssignments == null || tableAssignments.isEmpty()) && !identifierGenerator.generatedOnExecution()) {
            throw new IllegalStateException("There must be at least a single root table assignment");
        }
        final ConflictClause conflictClause = sqmConverter.visitConflictClause(this.sqmStatement.getConflictClause());
        final int tableSpan = persister.getTableSpan();
        final String[] rootKeyColumns = persister.getKeyColumns(0);
        final List<CteColumn> keyCteColumns = queryCte.getCteTable().getCteColumns().subList(0, rootKeyColumns.length);
        for (int tableIndex = 0; tableIndex < tableSpan; ++tableIndex) {
            final String tableExpression = persister.getTableName(tableIndex);
            final TableReference updatingTableReference = updatingTableGroup.getTableReference(updatingTableGroup.getNavigablePath(), tableExpression, true);
            final List<Map.Entry<List<CteColumn>, Assignment>> assignmentList = assignmentsByTable.get(updatingTableReference);
            final NamedTableReference dmlTableReference = this.resolveUnionTableReference(updatingTableReference, tableExpression);
            final String[] keyColumns = persister.getKeyColumns(tableIndex);
            final List<ColumnReference> returningColumnReferences = new ArrayList<ColumnReference>(keyColumns.length + ((assignmentList == null) ? 0 : assignmentList.size()));
            final QuerySpec insertSelectSpec = new QuerySpec(true);
            CteStatement finalCteStatement = null;
            CteTable dmlResultCte;
            List<ColumnReference> insertColumnReferences;
            if (tableIndex == 0 && !assignsId && identifierGenerator.generatedOnExecution()) {
                final String cteTableName = this.getCteTableName(tableExpression, "base_");
                if (statement.getCteStatement(cteTableName) != null) {
                    continue;
                }
                final String baseTableName = "base_" + queryCte.getCteTable().getTableExpression();
                insertSelectSpec.getFromClause().addRoot(new CteTableGroup(new NamedTableReference(baseTableName, "e")));
                final CteColumn rowNumberColumn = queryCte.getCteTable().getCteColumns().get(queryCte.getCteTable().getCteColumns().size() - 1);
                final ColumnReference rowNumberColumnReference = new ColumnReference("e", rowNumberColumn.getColumnExpression(), false, null, rowNumberColumn.getJdbcMapping());
                insertSelectSpec.addSortSpecification(new SortSpecification(rowNumberColumnReference, SortDirection.ASCENDING));
                dmlResultCte = new CteTable(cteTableName, keyCteColumns);
                for (int k = 0; k < keyColumns.length; ++k) {
                    returningColumnReferences.add(new ColumnReference(dmlTableReference, keyColumns[k], false, null, null));
                }
                insertColumnReferences = Collections.emptyList();
                final SelectStatement queryStatement = (SelectStatement)queryCte.getCteDefinition();
                final QuerySpec querySpec = queryStatement.getQuerySpec();
                final NavigablePath navigablePath = new NavigablePath(baseTableName);
                final TableGroup baseTableGroup = new TableGroupImpl(navigablePath, null, new NamedTableReference(baseTableName, "e"), null);
                final TableGroup rootInsertCteTableGroup = new CteTableGroup(new NamedTableReference(this.getCteTableName(tableExpression), "t"));
                baseTableGroup.addTableGroupJoin(new TableGroupJoin(rootInsertCteTableGroup.getNavigablePath(), SqlAstJoinType.INNER, rootInsertCteTableGroup, new ComparisonPredicate(rowNumberColumnReference, ComparisonOperator.EQUAL, new ColumnReference("t", rowNumberColumn.getColumnExpression(), false, null, rowNumberColumn.getJdbcMapping()))));
                querySpec.getFromClause().addRoot(baseTableGroup);
                final List<CteColumn> cteColumns = queryCte.getCteTable().getCteColumns();
                final CteColumn idCteColumn = cteColumns.get(0);
                querySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(new ColumnReference("t", idCteColumn.getColumnExpression(), false, null, idCteColumn.getJdbcMapping())));
                for (int l = 1; l < cteColumns.size(); ++l) {
                    final CteColumn cteColumn = cteColumns.get(l);
                    querySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(new ColumnReference("e", cteColumn.getColumnExpression(), false, null, cteColumn.getJdbcMapping())));
                }
                final List<CteColumn> finalReturningColumns = new ArrayList<CteColumn>(keyCteColumns.size() + 1);
                finalReturningColumns.addAll(keyCteColumns);
                finalReturningColumns.add(rowNumberColumn);
                final CteTable finalResultCte = new CteTable(this.getCteTableName(tableExpression), finalReturningColumns);
                final QuerySpec finalResultQuery = new QuerySpec(true);
                finalResultQuery.getFromClause().addRoot(new CteTableGroup(new NamedTableReference(dmlResultCte.getTableExpression(), "e")));
                final ColumnReference idColumnReference = new ColumnReference("e", idCteColumn.getColumnExpression(), false, null, idCteColumn.getJdbcMapping());
                finalResultQuery.getSelectClause().addSqlSelection(new SqlSelectionImpl(idColumnReference));
                finalResultQuery.getSelectClause().addSqlSelection(new SqlSelectionImpl(SqmInsertStrategyHelper.createRowNumberingExpression(querySpec, this.sessionFactory)));
                finalResultQuery.addSortSpecification(new SortSpecification(idColumnReference, SortDirection.ASCENDING));
                final SelectStatement finalResultStatement = new SelectStatement(finalResultQuery);
                finalCteStatement = new CteStatement(finalResultCte, finalResultStatement);
            }
            else {
                final String cteTableName = this.getCteTableName(tableExpression);
                if (statement.getCteStatement(cteTableName) != null) {
                    continue;
                }
                insertSelectSpec.getFromClause().addRoot(new CteTableGroup(new NamedTableReference(queryCte.getCteTable().getTableExpression(), "e")));
                dmlResultCte = new CteTable(cteTableName, keyCteColumns);
                for (int m = 0; m < keyColumns.length; ++m) {
                    returningColumnReferences.add(new ColumnReference(dmlTableReference, keyColumns[m], false, null, null));
                    insertSelectSpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(new ColumnReference("e", rootKeyColumns[m], false, null, null)));
                }
                insertColumnReferences = returningColumnReferences;
            }
            final InsertSelectStatement dmlStatement = new InsertSelectStatement(dmlTableReference, returningColumnReferences);
            dmlStatement.addTargetColumnReferences(insertColumnReferences);
            if (assignmentList != null) {
                for (final Map.Entry<List<CteColumn>, Assignment> entry2 : assignmentList) {
                    final Assignment assignment2 = entry2.getValue();
                    if (assignment2.getAssignedValue().getExpressionType() instanceof EntityIdentifierMapping) {
                        continue;
                    }
                    final List<ColumnReference> assignmentReferences = assignment2.getAssignable().getColumnReferences();
                    dmlStatement.addTargetColumnReferences(assignmentReferences);
                    for (int size = assignmentReferences.size(), j2 = 0; j2 < size; ++j2) {
                        final ColumnReference columnReference2 = assignmentReferences.get(j2);
                        insertSelectSpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(new ColumnReference("e", entry2.getKey().get(j2).getColumnExpression(), columnReference2.isColumnExpressionFormula(), null, columnReference2.getJdbcMapping())));
                    }
                }
            }
            dmlStatement.setSourceSelectStatement(insertSelectSpec);
            if (conflictClause != null) {
                if (conflictClause.isDoNothing() && conflictClause.getConstraintColumnNames().isEmpty()) {
                    this.handleConflictClause(dmlResultCte, dmlStatement, queryCte, tableIndex, conflictClause, statement);
                }
                else {
                    final List<Assignment> compatibleAssignments = this.getCompatibleAssignments(dmlStatement, conflictClause);
                    if (this.isIdentifierConflictClause(this.sqmStatement)) {
                        this.handleConflictClause(dmlResultCte, dmlStatement, queryCte, tableIndex, new ConflictClause(conflictClause.getConstraintName(), Arrays.asList(keyColumns), compatibleAssignments, compatibleAssignments.isEmpty() ? null : conflictClause.getPredicate()), statement);
                    }
                    else if (this.targetColumnsContainAllConstraintColumns(dmlStatement, conflictClause)) {
                        this.handleConflictClause(dmlResultCte, dmlStatement, queryCte, tableIndex, new ConflictClause(conflictClause.getConstraintName(), conflictClause.getConstraintColumnNames(), compatibleAssignments, compatibleAssignments.isEmpty() ? null : conflictClause.getPredicate()), statement);
                    }
                    else {
                        statement.addCteStatement(new CteStatement(dmlResultCte, dmlStatement));
                    }
                }
            }
            else {
                statement.addCteStatement(new CteStatement(dmlResultCte, dmlStatement));
            }
            if (finalCteStatement != null) {
                statement.addCteStatement(finalCteStatement);
            }
            if (tableIndex == 0 && !assignsId && identifierGenerator.generatedOnExecution()) {
                statement.addCteStatement(queryCte);
            }
        }
        return this.getCteTableName(rootTableName);
    }
    
    private void handleConflictClause(final CteTable dmlResultCte, final InsertSelectStatement insertStatement, final CteStatement queryCte, final int tableIndex, final ConflictClause conflictClause, final CteContainer statement) {
        if (this.sessionFactory.getJdbcServices().getDialect().supportsConflictClauseForInsertCTE()) {
            insertStatement.setConflictClause(conflictClause);
            statement.addCteStatement(new CteStatement(dmlResultCte, insertStatement));
        }
        else {
            final BasicType<Boolean> booleanType = this.sessionFactory.getNodeBuilder().getBooleanType();
            final List<String> constraintColumnNames = conflictClause.getConstraintColumnNames();
            final QuerySpec insertQuerySpec = (QuerySpec)insertStatement.getSourceSelectStatement();
            final QuerySpec subquery = new QuerySpec(false, 1);
            final TableGroup tableGroup = new StandardTableGroup(false, new NavigablePath("excluded"), this.entityDescriptor, null, new NamedTableReference(insertStatement.getTargetTable().getTableExpression(), "excluded"), null, this.sessionFactory);
            subquery.getSelectClause().addSqlSelection(new SqlSelectionImpl(new QueryLiteral<Object>((Object)1, this.sessionFactory.getNodeBuilder().getIntegerType())));
            subquery.getFromClause().addRoot(tableGroup);
            List<String> columnsToMatch;
            if (constraintColumnNames.isEmpty()) {
                final AbstractEntityPersister aep = (AbstractEntityPersister)this.entityDescriptor;
                final Predicate predicate = this.buildColumnMatchPredicate(columnsToMatch = Arrays.asList(aep.getKeyColumns(tableIndex)), insertStatement, false, true);
                if (predicate == null) {
                    throw new IllegalArgumentException("Couldn't infer conflict constraint columns");
                }
                subquery.applyPredicate(predicate);
            }
            else {
                columnsToMatch = constraintColumnNames;
                subquery.applyPredicate(this.buildColumnMatchPredicate(constraintColumnNames, insertStatement, true, true));
            }
            insertQuerySpec.applyPredicate(new ExistsPredicate(subquery, true, booleanType));
            if (conflictClause.isDoUpdate()) {
                final TableGroup temporaryTableGroup = insertQuerySpec.getFromClause().getRoots().get(0);
                final QuerySpec renamingSubquery = new QuerySpec(false, 1);
                final List<String> columnNames = this.buildCteRenaming(renamingSubquery, temporaryTableGroup, queryCte);
                renamingSubquery.getFromClause().addRoot(temporaryTableGroup);
                final QueryPartTableGroup excludedTableGroup = new QueryPartTableGroup(new NavigablePath("excluded"), null, new SelectStatement(renamingSubquery), "excluded", columnNames, false, false, this.sessionFactory);
                UpdateStatement updateStatement;
                if (this.sessionFactory.getJdbcServices().getDialect().supportsFromClauseInUpdate()) {
                    final FromClause fromClause = new FromClause(1);
                    final TableGroup updateTableGroup = new StandardTableGroup(false, new NavigablePath("updated"), this.entityDescriptor, null, insertStatement.getTargetTable(), null, this.sessionFactory);
                    fromClause.addRoot(updateTableGroup);
                    updateStatement = new UpdateStatement(insertStatement.getTargetTable(), fromClause, conflictClause.getAssignments(), conflictClause.getPredicate(), insertStatement.getReturningColumns());
                    updateTableGroup.addTableGroupJoin(new TableGroupJoin(excludedTableGroup.getNavigablePath(), SqlAstJoinType.INNER, excludedTableGroup, this.buildColumnMatchPredicate(columnsToMatch, insertStatement, true, false)));
                }
                else {
                    final List<Assignment> assignments = conflictClause.getAssignments();
                    final List<ColumnReference> assignmentColumns = new ArrayList<ColumnReference>(assignments.size());
                    final QuerySpec updateSubquery = new QuerySpec(false, 1);
                    for (final Assignment assignment : assignments) {
                        assignmentColumns.add((ColumnReference)assignment.getAssignable());
                        updateSubquery.getSelectClause().addSqlSelection(new SqlSelectionImpl(assignment.getAssignedValue()));
                    }
                    updateSubquery.getFromClause().addRoot(excludedTableGroup);
                    updateSubquery.applyPredicate(this.buildColumnMatchPredicate(columnsToMatch, insertStatement, true, false));
                    final QuerySpec matchCteSubquery = new QuerySpec(false, 1);
                    matchCteSubquery.getSelectClause().addSqlSelection(new SqlSelectionImpl(new QueryLiteral<Object>((Object)1, this.sessionFactory.getNodeBuilder().getIntegerType())));
                    matchCteSubquery.getFromClause().addRoot(updateSubquery.getFromClause().getRoots().get(0));
                    matchCteSubquery.applyPredicate(updateSubquery.getWhereClauseRestrictions());
                    updateStatement = new UpdateStatement(insertStatement.getTargetTable(), List.of(new Assignment(new SqlTuple(assignmentColumns, null), new SelectStatement(updateSubquery))), Predicate.combinePredicates(new ExistsPredicate(matchCteSubquery, false, booleanType), conflictClause.getPredicate()), insertStatement.getReturningColumns());
                }
                final CteTable updateCte = dmlResultCte.withName(dmlResultCte.getTableExpression() + "_upd");
                statement.addCteStatement(new CteStatement(updateCte, updateStatement));
                final CteTable insertCte = dmlResultCte.withName(dmlResultCte.getTableExpression() + "_ins");
                statement.addCteStatement(new CteStatement(insertCte, insertStatement));
                final List<QueryPart> queryParts = new ArrayList<QueryPart>(2);
                final QuerySpec dmlCombinationQ1 = new QuerySpec(false, 1);
                final QuerySpec dmlCombinationQ2 = new QuerySpec(false, 1);
                dmlCombinationQ1.getSelectClause().addSqlSelection(new SqlSelectionImpl(new Star()));
                dmlCombinationQ2.getSelectClause().addSqlSelection(new SqlSelectionImpl(new Star()));
                dmlCombinationQ1.getFromClause().addRoot(new CteTableGroup(new NamedTableReference(updateCte.getTableExpression(), "t")));
                dmlCombinationQ2.getFromClause().addRoot(new CteTableGroup(new NamedTableReference(insertCte.getTableExpression(), "t")));
                queryParts.add(dmlCombinationQ1);
                queryParts.add(dmlCombinationQ2);
                final SelectStatement dmlCombinationStatement = new SelectStatement(new QueryGroup(true, SetOperator.UNION_ALL, queryParts));
                statement.addCteStatement(new CteStatement(dmlResultCte, dmlCombinationStatement));
            }
            else {
                statement.addCteStatement(new CteStatement(dmlResultCte, insertStatement));
            }
        }
    }
    
    private List<String> buildCteRenaming(final QuerySpec renamingSubquery, final TableGroup temporaryTableGroup, final CteStatement queryCte) {
        final List<CteColumn> cteColumns = queryCte.getCteTable().getCteColumns();
        for (final CteColumn cteColumn : cteColumns) {
            renamingSubquery.getSelectClause().addSqlSelection(new SqlSelectionImpl(new ColumnReference(temporaryTableGroup.getPrimaryTableReference(), cteColumn.getColumnExpression(), cteColumn.getJdbcMapping())));
        }
        final SelectStatement selectStatement = (SelectStatement)queryCte.getCteDefinition();
        final QuerySpec querySpec = (QuerySpec)selectStatement.getQueryPart();
        final DerivedTableReference tableReference = (DerivedTableReference)querySpec.getFromClause().getRoots().get(0).getPrimaryTableReference();
        return tableReference.getColumnNames();
    }
    
    private Predicate buildColumnMatchPredicate(final List<String> constraintColumnNames, final InsertSelectStatement dmlStatement, final boolean errorIfMissing, final boolean compareAgainstSelectItems) {
        final BasicType<Boolean> booleanType = this.sessionFactory.getNodeBuilder().getBooleanType();
        final QuerySpec insertQuerySpec = (QuerySpec)dmlStatement.getSourceSelectStatement();
        Predicate predicate = null;
    Label_0036:
        for (final String constraintColumnName : constraintColumnNames) {
            final List<ColumnReference> targetColumns = dmlStatement.getTargetColumns();
            int i = 0;
            while (i < targetColumns.size()) {
                final ColumnReference columnReference = targetColumns.get(i);
                if (columnReference.getColumnExpression().equals(constraintColumnName)) {
                    if (compareAgainstSelectItems) {
                        predicate = Predicate.combinePredicates(predicate, new ComparisonPredicate(new ColumnReference("excluded", columnReference.getColumnExpression(), false, null, columnReference.getJdbcMapping()), ComparisonOperator.EQUAL, insertQuerySpec.getSelectClause().getSqlSelections().get(i).getExpression(), booleanType));
                        continue Label_0036;
                    }
                    predicate = Predicate.combinePredicates(predicate, new ComparisonPredicate(columnReference, ComparisonOperator.EQUAL, new ColumnReference("excluded", columnReference.getColumnExpression(), false, null, columnReference.getJdbcMapping()), booleanType));
                    continue Label_0036;
                }
                else {
                    ++i;
                }
            }
            if (errorIfMissing) {
                final List<String> targetColumnNames = targetColumns.stream().map((Function<? super Object, ?>)ColumnReference::getColumnExpression).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
                throw new IllegalArgumentException("Couldn't find conflict constraint column [" + constraintColumnName + "] in insert target columns: " + targetColumnNames);
            }
            return null;
        }
        return predicate;
    }
    
    private List<Assignment> getCompatibleAssignments(final InsertSelectStatement dmlStatement, final ConflictClause conflictClause) {
        if (conflictClause.isDoNothing()) {
            return Collections.emptyList();
        }
        List<Assignment> compatibleAssignments = null;
        final List<Assignment> assignments = conflictClause.getAssignments();
        for (final Assignment assignment : assignments) {
            for (final ColumnReference targetColumn : dmlStatement.getTargetColumns()) {
                if (targetColumn.equals(assignment.getAssignable())) {
                    if (compatibleAssignments == null) {
                        compatibleAssignments = new ArrayList<Assignment>(assignments.size());
                    }
                    compatibleAssignments.add(assignment);
                    break;
                }
            }
        }
        return (compatibleAssignments == null) ? Collections.emptyList() : compatibleAssignments;
    }
    
    private boolean isIdentifierConflictClause(final SqmInsertStatement<?> sqmStatement) {
        final SqmConflictClause<?> conflictClause = sqmStatement.getConflictClause();
        assert conflictClause != null;
        final List<SqmPath<?>> constraintPaths = conflictClause.getConstraintPaths();
        return constraintPaths.size() == 1 && constraintPaths.get(0).getReferencedPathSource() == sqmStatement.getTarget().getModel().getIdentifierDescriptor();
    }
    
    private boolean targetColumnsContainAllConstraintColumns(final InsertSelectStatement statement, final ConflictClause conflictClause) {
    Label_0010:
        for (final String constraintColumnName : conflictClause.getConstraintColumnNames()) {
            for (final ColumnReference targetColumn : statement.getTargetColumns()) {
                if (targetColumn.getColumnExpression().equals(constraintColumnName)) {
                    continue Label_0010;
                }
            }
            return false;
        }
        return true;
    }
    
    protected NamedTableReference resolveUnionTableReference(final TableReference tableReference, final String tableExpression) {
        if (tableReference instanceof UnionTableReference) {
            return new NamedTableReference(tableExpression, tableReference.getIdentificationVariable(), tableReference.isOptional());
        }
        return (NamedTableReference)tableReference;
    }
    
    private void collectTableReference(final TableReference tableReference, final BiConsumer<String, TableReference> consumer) {
        consumer.accept(tableReference.getIdentificationVariable(), tableReference);
    }
    
    private void collectTableReference(final TableReferenceJoin tableReferenceJoin, final BiConsumer<String, TableReference> consumer) {
        this.collectTableReference(tableReferenceJoin.getJoinedTableReference(), consumer);
    }
    
    private TableReference resolveTableReference(final ColumnReference columnReference, final TableGroup updatingTableGroup, final Map<String, TableReference> tableReferenceByAlias) {
        final TableReference tableReferenceByQualifier = tableReferenceByAlias.get(columnReference.getQualifier());
        if (tableReferenceByQualifier != null) {
            return tableReferenceByQualifier;
        }
        throw new SemanticException("Assignment referred to column of a joined association: " + columnReference);
    }
    
    protected String getCteTableName(final String tableExpression) {
        return this.getCteTableName(tableExpression, "");
    }
    
    protected String getCteTableName(String tableExpression, final String subPrefix) {
        final Dialect dialect = this.sessionFactory.getJdbcServices().getDialect();
        if (Identifier.isQuoted(tableExpression)) {
            tableExpression = tableExpression.substring(1, tableExpression.length() - 1);
        }
        return Identifier.toIdentifier("dml_cte_" + subPrefix + tableExpression).render(dialect);
    }
}
