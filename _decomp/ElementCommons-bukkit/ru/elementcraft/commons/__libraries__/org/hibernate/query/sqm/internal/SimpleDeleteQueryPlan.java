// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SoftDeleteMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.SqmMutationStrategyHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InSubQueryPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.DmlTargetColumnQualifierSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.MutableObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.MutatingTableReferenceGroupWrapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmParameterMappingModelResolutionAccess;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDmlStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.BulkOperationCleanupAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.AbstractUpdateOrDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmTranslation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.NonSelectQueryPlan;

public class SimpleDeleteQueryPlan implements NonSelectQueryPlan
{
    private final EntityMappingType entityDescriptor;
    private final SqmDeleteStatement<?> sqmDelete;
    private final DomainParameterXref domainParameterXref;
    private JdbcOperationQueryMutation jdbcOperation;
    private SqmTranslation<? extends AbstractUpdateOrDeleteStatement> sqmInterpretation;
    private Map<QueryParameterImplementor<?>, Map<SqmParameter<?>, List<JdbcParametersList>>> jdbcParamsXref;
    
    public SimpleDeleteQueryPlan(final EntityMappingType entityDescriptor, final SqmDeleteStatement<?> sqmDelete, final DomainParameterXref domainParameterXref) {
        assert entityDescriptor.getEntityName().equals(sqmDelete.getTarget().getEntityName());
        this.entityDescriptor = entityDescriptor;
        this.sqmDelete = sqmDelete;
        this.domainParameterXref = domainParameterXref;
    }
    
    public EntityMappingType getEntityDescriptor() {
        return this.entityDescriptor;
    }
    
    @Override
    public int executeUpdate(final DomainQueryExecutionContext executionContext) {
        BulkOperationCleanupAction.schedule(executionContext.getSession(), this.sqmDelete);
        final SharedSessionContractImplementor session = executionContext.getSession();
        final SessionFactoryImplementor factory = session.getFactory();
        final JdbcServices jdbcServices = factory.getJdbcServices();
        SqlAstTranslator<? extends JdbcOperationQueryMutation> sqlAstTranslator = null;
        if (this.jdbcOperation == null) {
            sqlAstTranslator = this.createTranslator(executionContext);
        }
        final QueryParameterBindings queryParameterBindings = executionContext.getQueryParameterBindings();
        final DomainParameterXref domainParameterXref = this.domainParameterXref;
        final Map<QueryParameterImplementor<?>, Map<SqmParameter<?>, List<JdbcParametersList>>> jdbcParamsXref = this.jdbcParamsXref;
        final MappingMetamodelImplementor mappingMetamodel = factory.getRuntimeMetamodels().getMappingMetamodel();
        final FromClauseAccess fromClauseAccess = this.sqmInterpretation.getFromClauseAccess();
        Objects.requireNonNull(fromClauseAccess);
        final JdbcParameterBindings jdbcParameterBindings = SqmUtil.createJdbcParameterBindings(queryParameterBindings, domainParameterXref, jdbcParamsXref, mappingMetamodel, fromClauseAccess::findTableGroup, new SqmParameterMappingModelResolutionAccess() {
            @Override
            public <T> MappingModelExpressible<T> getResolvedMappingModelType(final SqmParameter<T> parameter) {
                return (MappingModelExpressible)SimpleDeleteQueryPlan.this.sqmInterpretation.getSqmParameterMappingModelTypeResolutions().get(parameter);
            }
        }, session);
        if (this.jdbcOperation != null && !this.jdbcOperation.isCompatibleWith(jdbcParameterBindings, executionContext.getQueryOptions())) {
            sqlAstTranslator = this.createTranslator(executionContext);
        }
        if (sqlAstTranslator != null) {
            this.jdbcOperation = (JdbcOperationQueryMutation)sqlAstTranslator.translate(jdbcParameterBindings, executionContext.getQueryOptions());
        }
        final boolean missingRestriction = ((AbstractUpdateOrDeleteStatement)this.sqmInterpretation.getSqlAst()).getRestriction() == null;
        if (missingRestriction) {
            assert this.domainParameterXref.getSqmParameterCount() == 0;
            assert this.jdbcParamsXref.isEmpty();
        }
        final SqmJdbcExecutionContextAdapter executionContextAdapter = SqmJdbcExecutionContextAdapter.usingLockingAndPaging(executionContext);
        SqmMutationStrategyHelper.cleanUpCollectionTables(this.entityDescriptor, (tableReference, attributeMapping) -> {
            new MutatingTableReferenceGroupWrapper(new NavigablePath(attributeMapping.getRootPathName()), attributeMapping, (NamedTableReference)tableReference);
            final MutatingTableReferenceGroupWrapper mutatingTableReferenceGroupWrapper;
            final TableGroup collectionTableGroup = mutatingTableReferenceGroupWrapper;
            final MutableObject<Predicate> additionalPredicate = new MutableObject<Predicate>();
            attributeMapping.applyBaseRestrictions(p -> additionalPredicate.set(Predicate.combinePredicates(additionalPredicate.get(), p)), collectionTableGroup, factory.getJdbcServices().getDialect().getDmlTargetColumnQualifierSupport() == DmlTargetColumnQualifierSupport.TABLE_ALIAS, executionContext.getSession().getLoadQueryInfluencers().getEnabledFilters(), false, null, null);
            if (missingRestriction) {
                return (Predicate)additionalPredicate.get();
            }
            else {
                final ForeignKeyDescriptor fkDescriptor = attributeMapping.getKeyDescriptor();
                final Expression fkColumnExpression = MappingModelCreationHelper.buildColumnReferenceExpression(collectionTableGroup, fkDescriptor.getKeyPart(), null, factory);
                final QuerySpec matchingIdSubQuery = new QuerySpec(false);
                new MutatingTableReferenceGroupWrapper(new NavigablePath(attributeMapping.getRootPathName()), attributeMapping, ((AbstractUpdateOrDeleteStatement)this.sqmInterpretation.getSqlAst()).getTargetTable());
                final MutatingTableReferenceGroupWrapper mutatingTableReferenceGroupWrapper2;
                final MutatingTableReferenceGroupWrapper tableGroup = mutatingTableReferenceGroupWrapper2;
                final Expression fkTargetColumnExpression = MappingModelCreationHelper.buildColumnReferenceExpression(tableGroup, fkDescriptor.getTargetPart(), this.sqmInterpretation.getSqlExpressionResolver(), factory);
                matchingIdSubQuery.getSelectClause().addSqlSelection(new SqlSelectionImpl(0, fkTargetColumnExpression));
                matchingIdSubQuery.getFromClause().addRoot(tableGroup);
                matchingIdSubQuery.applyPredicate(((AbstractUpdateOrDeleteStatement)this.sqmInterpretation.getSqlAst()).getRestriction());
                return Predicate.combinePredicates(additionalPredicate.get(), new InSubQueryPredicate(fkColumnExpression, matchingIdSubQuery, false));
            }
        }, missingRestriction ? JdbcParameterBindings.NO_BINDINGS : jdbcParameterBindings, (ExecutionContext)executionContextAdapter);
        return jdbcServices.getJdbcMutationExecutor().execute(this.jdbcOperation, jdbcParameterBindings, sql -> session.getJdbcCoordinator().getStatementPreparer().prepareStatement(sql), (integer, preparedStatement) -> {}, (ExecutionContext)executionContextAdapter);
    }
    
    protected SqlAstTranslator<? extends JdbcOperationQueryMutation> createTranslator(final DomainQueryExecutionContext executionContext) {
        final SessionFactoryImplementor factory = executionContext.getSession().getFactory();
        final SqmTranslator<? extends MutationStatement> translator = factory.getQueryEngine().getSqmTranslatorFactory().createMutationTranslator(this.sqmDelete, executionContext.getQueryOptions(), this.domainParameterXref, executionContext.getQueryParameterBindings(), executionContext.getSession().getLoadQueryInfluencers(), factory);
        this.sqmInterpretation = (SqmTranslation<? extends AbstractUpdateOrDeleteStatement>)translator.translate();
        final DomainParameterXref domainParameterXref = this.domainParameterXref;
        final SqmTranslation<? extends AbstractUpdateOrDeleteStatement> sqmInterpretation = this.sqmInterpretation;
        Objects.requireNonNull(sqmInterpretation);
        this.jdbcParamsXref = SqmUtil.generateJdbcParamsXref(domainParameterXref, sqmInterpretation::getJdbcParamsBySqmParam);
        MutationStatement ast;
        if (this.entityDescriptor.getSoftDeleteMapping() == null) {
            ast = (MutationStatement)this.sqmInterpretation.getSqlAst();
        }
        else {
            final AbstractUpdateOrDeleteStatement sqlDeleteAst = (AbstractUpdateOrDeleteStatement)this.sqmInterpretation.getSqlAst();
            final NamedTableReference targetTable = sqlDeleteAst.getTargetTable();
            final SoftDeleteMapping columnMapping = this.getEntityDescriptor().getSoftDeleteMapping();
            final ColumnReference columnReference = new ColumnReference(targetTable, columnMapping);
            final JdbcLiteral jdbcLiteral = new JdbcLiteral((T)columnMapping.getDeletedLiteralValue(), columnMapping.getJdbcMapping());
            final Assignment assignment = new Assignment(columnReference, jdbcLiteral);
            ast = new UpdateStatement(targetTable, Collections.singletonList(assignment), sqlDeleteAst.getRestriction());
        }
        return factory.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory().buildMutationTranslator(factory, ast);
    }
}
