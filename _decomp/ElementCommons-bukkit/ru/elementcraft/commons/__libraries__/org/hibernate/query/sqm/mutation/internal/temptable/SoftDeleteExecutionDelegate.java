// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.SoftDeleteHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.SqmMutationStrategyHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.MutatingTableReferenceGroupWrapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InSubQueryPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.MultiTableSqmMutationConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.TableDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmParameterMappingModelResolutionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.PredicateCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmJdbcExecutionContextAdapter;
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

public class SoftDeleteExecutionDelegate extends AbstractDeleteExecutionDelegate
{
    public SoftDeleteExecutionDelegate(final EntityMappingType entityDescriptor, final TemporaryTable idTable, final AfterUseAction afterUseAction, final SqmDeleteStatement<?> sqmDelete, final DomainParameterXref domainParameterXref, final QueryOptions queryOptions, final LoadQueryInfluencers loadQueryInfluencers, final QueryParameterBindings queryParameterBindings, final Function<SharedSessionContractImplementor, String> sessionUidAccess, final SessionFactoryImplementor sessionFactory) {
        super(entityDescriptor, idTable, afterUseAction, sqmDelete, domainParameterXref, queryOptions, loadQueryInfluencers, queryParameterBindings, sessionUidAccess, sessionFactory);
    }
    
    @Override
    public int execute(final DomainQueryExecutionContext domainQueryExecutionContext) {
        final String targetEntityName = this.getSqmDelete().getTarget().getEntityName();
        final EntityPersister targetEntityDescriptor = this.getSessionFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(targetEntityName);
        final EntityMappingType rootEntityDescriptor = targetEntityDescriptor.getRootEntityDescriptor();
        final SqmJdbcExecutionContextAdapter executionContext = SqmJdbcExecutionContextAdapter.omittingLockingAndPaging(domainQueryExecutionContext);
        final TableGroup deletingTableGroup = this.getConverter().getMutatingTableGroup();
        final TableDetails softDeleteTable = rootEntityDescriptor.getSoftDeleteTableDetails();
        final NamedTableReference rootTableReference = (NamedTableReference)deletingTableGroup.resolveTableReference(deletingTableGroup.getNavigablePath(), softDeleteTable.getTableName());
        assert rootTableReference != null;
        final Predicate specifiedRestriction = this.getConverter().visitWhereClause(this.getSqmDelete().getWhereClause());
        final PredicateCollector predicateCollector = new PredicateCollector(specifiedRestriction);
        targetEntityDescriptor.applyBaseRestrictions(predicateCollector, deletingTableGroup, true, executionContext.getSession().getLoadQueryInfluencers().getEnabledFilters(), false, null, this.getConverter());
        this.getConverter().pruneTableGroupJoins();
        final ColumnReferenceCheckingSqlAstWalker walker = new ColumnReferenceCheckingSqlAstWalker(rootTableReference.getIdentificationVariable());
        if (predicateCollector.getPredicate() != null) {
            predicateCollector.getPredicate().accept(walker);
        }
        final QueryParameterBindings queryParameterBindings = executionContext.getQueryParameterBindings();
        final DomainParameterXref domainParameterXref = this.getDomainParameterXref();
        final DomainParameterXref domainParameterXref2 = this.getDomainParameterXref();
        final MultiTableSqmMutationConverter converter = this.getConverter();
        Objects.requireNonNull(converter);
        final JdbcParameterBindings jdbcParameterBindings = SqmUtil.createJdbcParameterBindings(queryParameterBindings, domainParameterXref, SqmUtil.generateJdbcParamsXref(domainParameterXref2, converter::getJdbcParamsBySqmParam), (MappingMetamodel)this.getSessionFactory().getRuntimeMetamodels().getMappingMetamodel(), navigablePath -> deletingTableGroup, (SqmParameterMappingModelResolutionAccess)new SqmParameterMappingModelResolutionAccess() {
            @Override
            public <T> MappingModelExpressible<T> getResolvedMappingModelType(final SqmParameter<T> parameter) {
                return (MappingModelExpressible)SoftDeleteExecutionDelegate.this.getConverter().getSqmParameterMappingModelExpressibleResolutions().get(parameter);
            }
        }, executionContext.getSession());
        final boolean needsSubQuery = !walker.isAllColumnReferencesFromIdentificationVariable() || targetEntityDescriptor != rootEntityDescriptor;
        if (!needsSubQuery) {
            return this.performDirectDelete(targetEntityDescriptor, rootEntityDescriptor, deletingTableGroup, rootTableReference, predicateCollector, jdbcParameterBindings, this.getConverter(), executionContext);
        }
        if (this.getSessionFactory().getJdbcServices().getDialect().supportsSubqueryOnMutatingTable()) {
            return this.performDeleteWithSubQuery(targetEntityDescriptor, rootEntityDescriptor, deletingTableGroup, rootTableReference, predicateCollector, jdbcParameterBindings, this.getConverter(), executionContext);
        }
        return this.performDeleteWithIdTable(rootEntityDescriptor, rootTableReference, predicateCollector, jdbcParameterBindings, executionContext);
    }
    
    private int performDeleteWithIdTable(final EntityMappingType rootEntityDescriptor, final NamedTableReference targetTableReference, final PredicateCollector predicateCollector, final JdbcParameterBindings jdbcParameterBindings, final SqmJdbcExecutionContextAdapter executionContext) {
        ExecuteWithTemporaryTableHelper.performBeforeTemporaryTableUseActions(this.getIdTable(), executionContext);
        try {
            return this.deleteUsingIdTable(rootEntityDescriptor, targetTableReference, predicateCollector, jdbcParameterBindings, executionContext);
        }
        finally {
            ExecuteWithTemporaryTableHelper.performAfterTemporaryTableUseActions(this.getIdTable(), this.getSessionUidAccess(), this.getAfterUseAction(), executionContext);
        }
    }
    
    private int deleteUsingIdTable(final EntityMappingType rootEntityDescriptor, final NamedTableReference targetTableReference, final PredicateCollector predicateCollector, final JdbcParameterBindings jdbcParameterBindings, final SqmJdbcExecutionContextAdapter executionContext) {
        final int rows = ExecuteWithTemporaryTableHelper.saveMatchingIdsIntoIdTable(this.getConverter(), predicateCollector.getPredicate(), this.getIdTable(), this.getSessionUidAccess(), jdbcParameterBindings, executionContext);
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
        }, JdbcParameterBindings.NO_BINDINGS, (ExecutionContext)executionContext);
        final Assignment softDeleteAssignment = SoftDeleteHelper.createSoftDeleteAssignment(targetTableReference, rootEntityDescriptor.getSoftDeleteMapping());
        final TableDetails softDeleteTable = rootEntityDescriptor.getSoftDeleteTableDetails();
        final TableDetails.KeyDetails keyDetails = softDeleteTable.getKeyDetails();
        final List<Expression> idExpressions = new ArrayList<Expression>(keyDetails.getColumnCount());
        keyDetails.forEachKeyColumn((position, column) -> idExpressions.add(new ColumnReference(targetTableReference, column)));
        final Expression idExpression = (idExpressions.size() == 1) ? idExpressions.get(0) : new SqlTuple(idExpressions, rootEntityDescriptor.getIdentifierMapping());
        final UpdateStatement updateStatement = new UpdateStatement(targetTableReference, Collections.singletonList(softDeleteAssignment), new InSubQueryPredicate(idExpression, idTableIdentifierSubQuery, false));
        this.executeUpdate(updateStatement, jdbcParameterBindings, executionContext);
        return rows;
    }
    
    private int performDeleteWithSubQuery(final EntityMappingType targetEntityDescriptor, final EntityMappingType rootEntityDescriptor, final TableGroup deletingTableGroup, final NamedTableReference rootTableReference, final PredicateCollector predicateCollector, final JdbcParameterBindings jdbcParameterBindings, final MultiTableSqmMutationConverter converter, final SqmJdbcExecutionContextAdapter executionContext) {
        final QuerySpec matchingIdSubQuery = new QuerySpec(false, 1);
        matchingIdSubQuery.getFromClause().addRoot(deletingTableGroup);
        final TableDetails identifierTableDetails = rootEntityDescriptor.getIdentifierTableDetails();
        final TableDetails.KeyDetails keyDetails = identifierTableDetails.getKeyDetails();
        final NamedTableReference targetTable = new NamedTableReference(identifierTableDetails.getTableName(), "to_delete_", false);
        final List<Expression> idExpressions = new ArrayList<Expression>(keyDetails.getColumnCount());
        keyDetails.forEachKeyColumn((position, column) -> {
            final Expression columnReference = converter.getSqlExpressionResolver().resolveSqlExpression(rootTableReference, column);
            matchingIdSubQuery.getSelectClause().addSqlSelection(new SqlSelectionImpl(position, columnReference));
            idExpressions.add(new ColumnReference(targetTable, column));
            return;
        });
        matchingIdSubQuery.applyPredicate(predicateCollector.getPredicate());
        final Expression idExpression = (idExpressions.size() == 1) ? idExpressions.get(0) : new SqlTuple(idExpressions, rootEntityDescriptor.getIdentifierMapping());
        final Assignment softDeleteAssignment = SoftDeleteHelper.createSoftDeleteAssignment(targetTable, rootEntityDescriptor.getSoftDeleteMapping());
        final UpdateStatement updateStatement = new UpdateStatement(targetTable, Collections.singletonList(softDeleteAssignment), new InSubQueryPredicate(idExpression, matchingIdSubQuery, false));
        return this.executeUpdate(updateStatement, jdbcParameterBindings, executionContext);
    }
    
    private int performDirectDelete(final EntityMappingType targetEntityDescriptor, final EntityMappingType rootEntityDescriptor, final TableGroup deletingTableGroup, final NamedTableReference rootTableReference, final PredicateCollector predicateCollector, final JdbcParameterBindings jdbcParameterBindings, final MultiTableSqmMutationConverter converter, final SqmJdbcExecutionContextAdapter executionContext) {
        final Assignment softDeleteAssignment = SoftDeleteHelper.createSoftDeleteAssignment(rootTableReference, rootEntityDescriptor.getSoftDeleteMapping());
        final UpdateStatement updateStatement = new UpdateStatement(rootTableReference, Collections.singletonList(softDeleteAssignment), predicateCollector.getPredicate());
        return this.executeUpdate(updateStatement, jdbcParameterBindings, executionContext);
    }
    
    private int executeUpdate(final UpdateStatement updateStatement, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext) {
        final SessionFactoryImplementor factory = executionContext.getSession().getFactory();
        final JdbcServices jdbcServices = factory.getJdbcServices();
        final JdbcOperationQueryMutation jdbcUpdate = (JdbcOperationQueryMutation)jdbcServices.getJdbcEnvironment().getSqlAstTranslatorFactory().buildMutationTranslator(factory, updateStatement).translate(jdbcParameterBindings, executionContext.getQueryOptions());
        return jdbcServices.getJdbcMutationExecutor().execute(jdbcUpdate, jdbcParameterBindings, sql -> executionContext.getSession().getJdbcCoordinator().getStatementPreparer().prepareStatement(sql), (integer, preparedStatement) -> {}, executionContext);
    }
}
