// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.cte;

import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.UnionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InSubQueryPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Junction;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmStar;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerSingularReturnImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmJdbcExecutionContextAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmParameterMappingModelResolutionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.JdbcParameterBySqmParameterAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteMaterialization;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.MatchingIdSelectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.IdentityHashMap;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.MultiTableSqmMutationConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDeleteOrUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.AbstractMutationHandler;

public abstract class AbstractCteMutationHandler extends AbstractMutationHandler
{
    public static final String CTE_TABLE_IDENTIFIER = "id";
    private final CteTable cteTable;
    private final DomainParameterXref domainParameterXref;
    private final CteMutationStrategy strategy;
    
    public AbstractCteMutationHandler(final CteTable cteTable, final SqmDeleteOrUpdateStatement<?> sqmStatement, final DomainParameterXref domainParameterXref, final CteMutationStrategy strategy, final SessionFactoryImplementor sessionFactory) {
        super(sqmStatement, sessionFactory);
        this.cteTable = cteTable;
        this.domainParameterXref = domainParameterXref;
        this.strategy = strategy;
    }
    
    public CteTable getCteTable() {
        return this.cteTable;
    }
    
    public DomainParameterXref getDomainParameterXref() {
        return this.domainParameterXref;
    }
    
    public CteMutationStrategy getStrategy() {
        return this.strategy;
    }
    
    @Override
    public int execute(final DomainQueryExecutionContext executionContext) {
        final SqmDeleteOrUpdateStatement sqmMutationStatement = this.getSqmDeleteOrUpdateStatement();
        final SessionFactoryImplementor factory = executionContext.getSession().getFactory();
        final EntityMappingType entityDescriptor = this.getEntityDescriptor();
        String explicitDmlTargetAlias;
        if (sqmMutationStatement.getTarget().getExplicitAlias() == null) {
            explicitDmlTargetAlias = "dml_target";
        }
        else {
            explicitDmlTargetAlias = sqmMutationStatement.getTarget().getExplicitAlias();
        }
        final MultiTableSqmMutationConverter sqmConverter = new MultiTableSqmMutationConverter(entityDescriptor, sqmMutationStatement, sqmMutationStatement.getTarget(), explicitDmlTargetAlias, this.domainParameterXref, executionContext.getQueryOptions(), executionContext.getSession().getLoadQueryInfluencers(), executionContext.getQueryParameterBindings(), factory);
        Map<SqmParameter<?>, List<JdbcParameter>> parameterResolutions;
        if (this.domainParameterXref.getSqmParameterCount() == 0) {
            parameterResolutions = Collections.emptyMap();
        }
        else {
            parameterResolutions = new IdentityHashMap<SqmParameter<?>, List<JdbcParameter>>();
        }
        final Predicate restriction = sqmConverter.visitWhereClause(sqmMutationStatement.getWhereClause());
        sqmConverter.pruneTableGroupJoins();
        final CteStatement idSelectCte = new CteStatement(this.getCteTable(), MatchingIdSelectionHelper.generateMatchingIdSelectStatement(entityDescriptor, sqmMutationStatement, true, restriction, sqmConverter, executionContext, factory), CteMaterialization.MATERIALIZED);
        final QuerySpec querySpec = new QuerySpec(true, 1);
        final List<DomainResult<?>> domainResults = new ArrayList<DomainResult<?>>(1);
        final SelectStatement statement = new SelectStatement(querySpec, domainResults);
        final JdbcServices jdbcServices = factory.getJdbcServices();
        final SqlAstTranslator<JdbcOperationQuerySelect> translator = jdbcServices.getJdbcEnvironment().getSqlAstTranslatorFactory().buildSelectTranslator(factory, statement);
        final Expression count = this.createCountStar(factory, sqmConverter);
        domainResults.add(new BasicResult<Object>(0, null, ((SqlExpressible)count).getJdbcMapping()));
        querySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(0, count));
        querySpec.getFromClause().addRoot(new CteTableGroup(new NamedTableReference(idSelectCte.getCteTable().getTableExpression(), "id")));
        statement.addCteStatement(idSelectCte);
        this.addDmlCtes(statement, idSelectCte, sqmConverter, parameterResolutions, factory);
        final JdbcParameterBindings jdbcParameterBindings = SqmUtil.createJdbcParameterBindings(executionContext.getQueryParameterBindings(), this.domainParameterXref, SqmUtil.generateJdbcParamsXref(this.domainParameterXref, sqmConverter), (MappingMetamodel)factory.getRuntimeMetamodels().getMappingMetamodel(), navigablePath -> sqmConverter.getMutatingTableGroup(), (SqmParameterMappingModelResolutionAccess)new SqmParameterMappingModelResolutionAccess() {
            @Override
            public <T> MappingModelExpressible<T> getResolvedMappingModelType(final SqmParameter<T> parameter) {
                return (MappingModelExpressible)sqmConverter.getSqmParameterMappingModelExpressibleResolutions().get(parameter);
            }
        }, executionContext.getSession());
        final LockOptions lockOptions = executionContext.getQueryOptions().getLockOptions();
        final LockMode lockMode = lockOptions.getAliasSpecificLockMode(explicitDmlTargetAlias);
        lockOptions.setAliasSpecificLockMode(explicitDmlTargetAlias, LockMode.WRITE);
        final JdbcOperationQuerySelect select = translator.translate(jdbcParameterBindings, executionContext.getQueryOptions());
        lockOptions.setAliasSpecificLockMode(explicitDmlTargetAlias, lockMode);
        executionContext.getSession().autoFlushIfRequired(select.getAffectedTableNames());
        final List<Object> list = jdbcServices.getJdbcSelectExecutor().list(select, jdbcParameterBindings, SqmJdbcExecutionContextAdapter.omittingLockingAndPaging(executionContext), RowTransformerSingularReturnImpl.instance(), null, ListResultsConsumer.UniqueSemantic.NONE, 1);
        return list.get(0).intValue();
    }
    
    protected Expression createCountStar(final SessionFactoryImplementor factory, final MultiTableSqmMutationConverter sqmConverter) {
        final SqmExpression<?> arg = new SqmStar(factory.getNodeBuilder());
        return factory.getQueryEngine().getSqmFunctionRegistry().findFunctionDescriptor("count").generateSqmExpression(arg, (ReturnableType<Object>)null, factory.getQueryEngine()).convertToSqlAst(sqmConverter);
    }
    
    protected Predicate createIdSubQueryPredicate(final List<? extends Expression> lhsExpressions, final CteStatement idSelectCte, final SessionFactoryImplementor factory) {
        return this.createIdSubQueryPredicate(lhsExpressions, idSelectCte, null, factory);
    }
    
    protected Predicate createIdSubQueryPredicate(final List<? extends Expression> lhsExpressions, final CteStatement idSelectCte, final ModelPart fkModelPart, final SessionFactoryImplementor factory) {
        final Junction predicate = new Junction(Junction.Nature.CONJUNCTION);
        final QuerySpec subQuery = this.createIdSubQuery(idSelectCte, fkModelPart, factory);
        Expression lhs;
        if (lhsExpressions.size() == 1) {
            lhs = (Expression)lhsExpressions.get(0);
        }
        else {
            lhs = new SqlTuple(lhsExpressions, null);
        }
        predicate.add(new InSubQueryPredicate(lhs, subQuery, false));
        return predicate;
    }
    
    protected QuerySpec createIdSubQuery(final CteStatement idSelectCte, final ModelPart fkModelPart, final SessionFactoryImplementor factory) {
        final NamedTableReference idSelectTableReference = new NamedTableReference(idSelectCte.getCteTable().getTableExpression(), "id");
        final List<CteColumn> cteColumns = idSelectCte.getCteTable().getCteColumns();
        final int size = cteColumns.size();
        final QuerySpec subQuery = new QuerySpec(false, 1);
        subQuery.getFromClause().addRoot(new CteTableGroup(idSelectTableReference));
        final SelectClause subQuerySelectClause = subQuery.getSelectClause();
        if (fkModelPart == null) {
            for (int i = 0; i < size; ++i) {
                final CteColumn cteColumn = cteColumns.get(i);
                subQuerySelectClause.addSqlSelection(new SqlSelectionImpl(i, new ColumnReference(idSelectTableReference, cteColumn.getColumnExpression(), cteColumn.getJdbcMapping())));
            }
        }
        else {
            fkModelPart.forEachSelectable((selectionIndex, selectableMapping) -> {
                new SqlSelectionImpl(selectionIndex, new ColumnReference(idSelectTableReference, selectableMapping.getSelectionExpression(), selectableMapping.getJdbcMapping()));
                final SqlSelectionImpl sqlSelection;
                subQuerySelectClause.addSqlSelection(sqlSelection);
                return;
            });
        }
        return subQuery;
    }
    
    protected abstract void addDmlCtes(final CteContainer p0, final CteStatement p1, final MultiTableSqmMutationConverter p2, final Map<SqmParameter<?>, List<JdbcParameter>> p3, final SessionFactoryImplementor p4);
    
    protected NamedTableReference resolveUnionTableReference(final TableReference tableReference, final String tableExpression) {
        if (tableReference instanceof UnionTableReference) {
            return new NamedTableReference(tableExpression, tableReference.getIdentificationVariable(), tableReference.isOptional());
        }
        return (NamedTableReference)tableReference;
    }
    
    protected abstract String getCteTableName(final String p0);
}
