// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable;

import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.TableKeyExpressionCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.MutationQueryLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.MutableInteger;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.UnionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.SqmMutationStrategyHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.MutatingTableReferenceGroupWrapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InSubQueryPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmParameterMappingModelResolutionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmJdbcExecutionContextAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.PredicateCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Joinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;

public class RestrictedDeleteExecutionDelegate extends AbstractDeleteExecutionDelegate
{
    static final /* synthetic */ boolean $assertionsDisabled;
    
    public RestrictedDeleteExecutionDelegate(final EntityMappingType entityDescriptor, final TemporaryTable idTable, final AfterUseAction afterUseAction, final SqmDeleteStatement<?> sqmDelete, final DomainParameterXref domainParameterXref, final QueryOptions queryOptions, final LoadQueryInfluencers loadQueryInfluencers, final QueryParameterBindings queryParameterBindings, final Function<SharedSessionContractImplementor, String> sessionUidAccess, final SessionFactoryImplementor sessionFactory) {
        super(entityDescriptor, idTable, afterUseAction, sqmDelete, domainParameterXref, queryOptions, loadQueryInfluencers, queryParameterBindings, sessionUidAccess, sessionFactory);
    }
    
    @Override
    public int execute(final DomainQueryExecutionContext executionContext) {
        final EntityPersister entityDescriptor = this.getSessionFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(this.getSqmDelete().getTarget().getEntityName());
        final String hierarchyRootTableName = ((Joinable)entityDescriptor).getTableName();
        final TableGroup deletingTableGroup = this.getConverter().getMutatingTableGroup();
        final TableReference hierarchyRootTableReference = deletingTableGroup.resolveTableReference(deletingTableGroup.getNavigablePath(), hierarchyRootTableName);
        assert hierarchyRootTableReference != null;
        final Predicate specifiedRestriction = this.getConverter().visitWhereClause(this.getSqmDelete().getWhereClause());
        final PredicateCollector predicateCollector = new PredicateCollector(specifiedRestriction);
        entityDescriptor.applyBaseRestrictions(predicateCollector, deletingTableGroup, true, executionContext.getSession().getLoadQueryInfluencers().getEnabledFilters(), false, null, this.getConverter());
        this.getConverter().pruneTableGroupJoins();
        final ColumnReferenceCheckingSqlAstWalker walker = new ColumnReferenceCheckingSqlAstWalker(hierarchyRootTableReference.getIdentificationVariable());
        if (predicateCollector.getPredicate() != null) {
            predicateCollector.getPredicate().accept(walker);
        }
        final boolean needsIdTable = !walker.isAllColumnReferencesFromIdentificationVariable() || entityDescriptor != entityDescriptor.getRootEntityDescriptor();
        final SqmJdbcExecutionContextAdapter executionContextAdapter = SqmJdbcExecutionContextAdapter.omittingLockingAndPaging(executionContext);
        if (needsIdTable) {
            return this.executeWithIdTable(predicateCollector.getPredicate(), deletingTableGroup, this.getConverter().getJdbcParamsBySqmParam(), this.getConverter().getSqmParameterMappingModelExpressibleResolutions(), executionContextAdapter);
        }
        return this.executeWithoutIdTable(predicateCollector.getPredicate(), deletingTableGroup, this.getConverter().getJdbcParamsBySqmParam(), this.getConverter().getSqmParameterMappingModelExpressibleResolutions(), this.getConverter().getSqlExpressionResolver(), executionContextAdapter);
    }
    
    private int executeWithoutIdTable(final Predicate suppliedPredicate, final TableGroup tableGroup, final Map<SqmParameter<?>, List<List<JdbcParameter>>> restrictionSqmParameterResolutions, final Map<SqmParameter<?>, MappingModelExpressible<?>> paramTypeResolutions, final SqlExpressionResolver sqlExpressionResolver, final ExecutionContext executionContext) {
        assert this.getEntityDescriptor() == this.getEntityDescriptor().getRootEntityDescriptor();
        final EntityPersister rootEntityPersister = this.getEntityDescriptor().getEntityPersister();
        final String rootTableName = ((Joinable)rootEntityPersister).getTableName();
        final NamedTableReference rootTableReference = (NamedTableReference)tableGroup.resolveTableReference(tableGroup.getNavigablePath(), rootTableName);
        final QuerySpec matchingIdSubQuerySpec = ExecuteWithoutIdTableHelper.createIdMatchingSubQuerySpec(tableGroup.getNavigablePath(), rootTableReference, suppliedPredicate, rootEntityPersister, sqlExpressionResolver, this.getSessionFactory());
        final JdbcParameterBindings jdbcParameterBindings = SqmUtil.createJdbcParameterBindings(executionContext.getQueryParameterBindings(), this.getDomainParameterXref(), SqmUtil.generateJdbcParamsXref(this.getDomainParameterXref(), () -> restrictionSqmParameterResolutions), (MappingMetamodel)this.getSessionFactory().getRuntimeMetamodels().getMappingMetamodel(), navigablePath -> tableGroup, (SqmParameterMappingModelResolutionAccess)new SqmParameterMappingModelResolutionAccess() {
            @Override
            public <T> MappingModelExpressible<T> getResolvedMappingModelType(final SqmParameter<T> parameter) {
                return paramTypeResolutions.get(parameter);
            }
        }, executionContext.getSession());
        SqmMutationStrategyHelper.cleanUpCollectionTables(this.getEntityDescriptor(), (tableReference, attributeMapping) -> {
            if (suppliedPredicate == null) {
                return null;
            }
            else {
                final ForeignKeyDescriptor fkDescriptor = attributeMapping.getKeyDescriptor();
                QuerySpec idSelectFkSubQuery;
                if (fkDescriptor.getTargetPart().isEntityIdentifierMapping()) {
                    idSelectFkSubQuery = matchingIdSubQuerySpec;
                }
                else {
                    idSelectFkSubQuery = ExecuteWithoutIdTableHelper.createIdMatchingSubQuerySpec(tableGroup.getNavigablePath(), rootTableReference, suppliedPredicate, rootEntityPersister, sqlExpressionResolver, this.getSessionFactory());
                }
                new(ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InSubQueryPredicate.class)();
                new MutatingTableReferenceGroupWrapper(new NavigablePath(attributeMapping.getRootPathName()), attributeMapping, (NamedTableReference)tableReference);
                final MutatingTableReferenceGroupWrapper tableGroup2;
                new InSubQueryPredicate(MappingModelCreationHelper.buildColumnReferenceExpression(tableGroup2, fkDescriptor, null, this.getSessionFactory()), idSelectFkSubQuery, false);
                return;
            }
        }, jdbcParameterBindings, executionContext);
        if (rootTableReference instanceof UnionTableReference) {
            final MutableInteger rows = new MutableInteger();
            this.getEntityDescriptor().visitConstraintOrderedTables((tableExpression, tableKeyColumnVisitationSupplier) -> {
                final NamedTableReference tableReference3 = new NamedTableReference(tableExpression, tableGroup.getPrimaryTableReference().getIdentificationVariable());
                QuerySpec idMatchingSubQuerySpec;
                if (suppliedPredicate == null) {
                    idMatchingSubQuerySpec = null;
                }
                else {
                    idMatchingSubQuerySpec = matchingIdSubQuerySpec;
                }
                rows.plus(this.deleteFromNonRootTableWithoutIdTable(tableReference3, tableKeyColumnVisitationSupplier, sqlExpressionResolver, tableGroup, idMatchingSubQuerySpec, jdbcParameterBindings, executionContext));
                return;
            });
            return rows.get();
        }
        this.getEntityDescriptor().visitConstraintOrderedTables((tableExpression, tableKeyColumnVisitationSupplier) -> {
            if (!tableExpression.equals(rootTableName)) {
                final NamedTableReference tableReference4 = (NamedTableReference)tableGroup.getTableReference(tableGroup.getNavigablePath(), tableExpression, true);
                QuerySpec idMatchingSubQuerySpec2;
                if (suppliedPredicate == null) {
                    idMatchingSubQuerySpec2 = null;
                }
                else {
                    idMatchingSubQuerySpec2 = matchingIdSubQuerySpec;
                }
                this.deleteFromNonRootTableWithoutIdTable(tableReference4, tableKeyColumnVisitationSupplier, sqlExpressionResolver, tableGroup, idMatchingSubQuerySpec2, jdbcParameterBindings, executionContext);
            }
            return;
        });
        return this.deleteFromRootTableWithoutIdTable(rootTableReference, suppliedPredicate, jdbcParameterBindings, executionContext);
    }
    
    private int deleteFromRootTableWithoutIdTable(final NamedTableReference rootTableReference, final Predicate predicate, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext) {
        return executeSqlDelete(new DeleteStatement(rootTableReference, predicate), jdbcParameterBindings, executionContext);
    }
    
    private int deleteFromNonRootTableWithoutIdTable(final NamedTableReference targetTableReference, final Supplier<Consumer<SelectableConsumer>> tableKeyColumnVisitationSupplier, final SqlExpressionResolver sqlExpressionResolver, final TableGroup rootTableGroup, final QuerySpec matchingIdSubQuerySpec, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext) {
        assert targetTableReference != null;
        MutationQueryLogging.MUTATION_QUERY_LOGGER.tracef("deleteFromNonRootTable - %s", targetTableReference.getTableExpression());
        final NamedTableReference deleteTableReference = new NamedTableReference(targetTableReference.getTableExpression(), "to_delete_", true);
        Predicate tableDeletePredicate;
        if (matchingIdSubQuerySpec == null) {
            tableDeletePredicate = null;
        }
        else {
            final List<ColumnReference> deletingTableColumnRefs = new ArrayList<ColumnReference>();
            tableKeyColumnVisitationSupplier.get().accept((columnIndex, selection) -> {
                if (!RestrictedDeleteExecutionDelegate.$assertionsDisabled && deleteTableReference.getTableReference(selection.getContainingTableExpression()) == null) {
                    throw new AssertionError();
                }
                else {
                    final Expression expression = sqlExpressionResolver.resolveSqlExpression(deleteTableReference, selection);
                    deletingTableColumnRefs.add(expression);
                    return;
                }
            });
            Expression deletingTableColumnRefsExpression;
            if (deletingTableColumnRefs.size() == 1) {
                deletingTableColumnRefsExpression = deletingTableColumnRefs.get(0);
            }
            else {
                deletingTableColumnRefsExpression = new SqlTuple(deletingTableColumnRefs, this.getEntityDescriptor().getIdentifierMapping());
            }
            tableDeletePredicate = new InSubQueryPredicate(deletingTableColumnRefsExpression, matchingIdSubQuerySpec, false);
        }
        final DeleteStatement sqlAstDelete = new DeleteStatement(deleteTableReference, tableDeletePredicate);
        final int rows = executeSqlDelete(sqlAstDelete, jdbcParameterBindings, executionContext);
        MutationQueryLogging.MUTATION_QUERY_LOGGER.debugf("deleteFromNonRootTable - `%s` : %s rows", targetTableReference, rows);
        return rows;
    }
    
    private static int executeSqlDelete(final DeleteStatement sqlAst, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext) {
        final SessionFactoryImplementor factory = executionContext.getSession().getFactory();
        final JdbcServices jdbcServices = factory.getJdbcServices();
        final JdbcOperationQueryMutation jdbcDelete = (JdbcOperationQueryMutation)jdbcServices.getJdbcEnvironment().getSqlAstTranslatorFactory().buildMutationTranslator(factory, sqlAst).translate(jdbcParameterBindings, executionContext.getQueryOptions());
        return jdbcServices.getJdbcMutationExecutor().execute(jdbcDelete, jdbcParameterBindings, sql -> executionContext.getSession().getJdbcCoordinator().getStatementPreparer().prepareStatement(sql), (integer, preparedStatement) -> {}, executionContext);
    }
    
    private int executeWithIdTable(final Predicate predicate, final TableGroup deletingTableGroup, final Map<SqmParameter<?>, List<List<JdbcParameter>>> restrictionSqmParameterResolutions, final Map<SqmParameter<?>, MappingModelExpressible<?>> paramTypeResolutions, final ExecutionContext executionContext) {
        final JdbcParameterBindings jdbcParameterBindings = SqmUtil.createJdbcParameterBindings(executionContext.getQueryParameterBindings(), this.getDomainParameterXref(), SqmUtil.generateJdbcParamsXref(this.getDomainParameterXref(), () -> restrictionSqmParameterResolutions), (MappingMetamodel)this.getSessionFactory().getRuntimeMetamodels().getMappingMetamodel(), navigablePath -> deletingTableGroup, (SqmParameterMappingModelResolutionAccess)new SqmParameterMappingModelResolutionAccess() {
            @Override
            public <T> MappingModelExpressible<T> getResolvedMappingModelType(final SqmParameter<T> parameter) {
                return paramTypeResolutions.get(parameter);
            }
        }, executionContext.getSession());
        ExecuteWithTemporaryTableHelper.performBeforeTemporaryTableUseActions(this.getIdTable(), executionContext);
        try {
            return this.executeUsingIdTable(predicate, executionContext, jdbcParameterBindings);
        }
        finally {
            ExecuteWithTemporaryTableHelper.performAfterTemporaryTableUseActions(this.getIdTable(), this.getSessionUidAccess(), this.getAfterUseAction(), executionContext);
        }
    }
    
    private int executeUsingIdTable(final Predicate predicate, final ExecutionContext executionContext, final JdbcParameterBindings jdbcParameterBindings) {
        final int rows = ExecuteWithTemporaryTableHelper.saveMatchingIdsIntoIdTable(this.getConverter(), predicate, this.getIdTable(), this.getSessionUidAccess(), jdbcParameterBindings, executionContext);
        final QuerySpec idTableIdentifierSubQuery = ExecuteWithTemporaryTableHelper.createIdTableSelectQuerySpec(this.getIdTable(), this.getSessionUidAccess(), this.getEntityDescriptor(), executionContext);
        SqmMutationStrategyHelper.cleanUpCollectionTables(this.getEntityDescriptor(), (tableReference, attributeMapping) -> {
            final ForeignKeyDescriptor fkDescriptor = attributeMapping.getKeyDescriptor();
            QuerySpec idTableFkSubQuery;
            if (fkDescriptor.getTargetPart().isEntityIdentifierMapping()) {
                idTableFkSubQuery = idTableIdentifierSubQuery;
            }
            else {
                idTableFkSubQuery = ExecuteWithTemporaryTableHelper.createIdTableSelectQuerySpec(this.getIdTable(), fkDescriptor.getTargetPart(), this.getSessionUidAccess(), this.getEntityDescriptor(), executionContext);
            }
            new(ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InSubQueryPredicate.class)();
            new MutatingTableReferenceGroupWrapper(new NavigablePath(attributeMapping.getRootPathName()), attributeMapping, (NamedTableReference)tableReference);
            final MutatingTableReferenceGroupWrapper tableGroup;
            new InSubQueryPredicate(MappingModelCreationHelper.buildColumnReferenceExpression(tableGroup, fkDescriptor, null, this.getSessionFactory()), idTableFkSubQuery, false);
            return;
        }, JdbcParameterBindings.NO_BINDINGS, executionContext);
        this.getEntityDescriptor().visitConstraintOrderedTables((tableExpression, tableKeyColumnVisitationSupplier) -> this.deleteFromTableUsingIdTable(tableExpression, tableKeyColumnVisitationSupplier, idTableIdentifierSubQuery, executionContext));
        return rows;
    }
    
    private void deleteFromTableUsingIdTable(final String tableExpression, final Supplier<Consumer<SelectableConsumer>> tableKeyColumnVisitationSupplier, final QuerySpec idTableSubQuery, final ExecutionContext executionContext) {
        MutationQueryLogging.MUTATION_QUERY_LOGGER.tracef("deleteFromTableUsingIdTable - %s", tableExpression);
        final TableKeyExpressionCollector keyColumnCollector = new TableKeyExpressionCollector(this.getEntityDescriptor());
        final NamedTableReference targetTable = new NamedTableReference(tableExpression, "to_delete_", true);
        tableKeyColumnVisitationSupplier.get().accept((columnIndex, selection) -> {
            if (!RestrictedDeleteExecutionDelegate.$assertionsDisabled && !selection.getContainingTableExpression().equals(tableExpression)) {
                throw new AssertionError();
            }
            else if (!RestrictedDeleteExecutionDelegate.$assertionsDisabled && selection.isFormula()) {
                throw new AssertionError();
            }
            else if (!RestrictedDeleteExecutionDelegate.$assertionsDisabled && selection.getCustomReadExpression() != null) {
                throw new AssertionError();
            }
            else if (!RestrictedDeleteExecutionDelegate.$assertionsDisabled && selection.getCustomWriteExpression() != null) {
                throw new AssertionError();
            }
            else {
                keyColumnCollector.apply(new ColumnReference(targetTable, selection));
                return;
            }
        });
        final InSubQueryPredicate predicate = new InSubQueryPredicate(keyColumnCollector.buildKeyExpression(), idTableSubQuery, false);
        executeSqlDelete(new DeleteStatement(targetTable, predicate), JdbcParameterBindings.NO_BINDINGS, executionContext);
    }
}
