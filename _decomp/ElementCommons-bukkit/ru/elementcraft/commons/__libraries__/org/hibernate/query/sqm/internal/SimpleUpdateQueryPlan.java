// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmTranslation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmParameterMappingModelResolutionAccess;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDmlStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.BulkOperationCleanupAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.NonSelectQueryPlan;

public class SimpleUpdateQueryPlan implements NonSelectQueryPlan
{
    private final SqmUpdateStatement<?> sqmUpdate;
    private final DomainParameterXref domainParameterXref;
    private JdbcOperationQueryMutation jdbcUpdate;
    private FromClauseAccess tableGroupAccess;
    private Map<QueryParameterImplementor<?>, Map<SqmParameter<?>, List<JdbcParametersList>>> jdbcParamsXref;
    private Map<SqmParameter<?>, MappingModelExpressible<?>> sqmParamMappingTypeResolutions;
    
    public SimpleUpdateQueryPlan(final SqmUpdateStatement<?> sqmUpdate, final DomainParameterXref domainParameterXref) {
        this.sqmUpdate = sqmUpdate;
        this.domainParameterXref = domainParameterXref;
    }
    
    @Override
    public int executeUpdate(final DomainQueryExecutionContext executionContext) {
        BulkOperationCleanupAction.schedule(executionContext.getSession(), this.sqmUpdate);
        final SharedSessionContractImplementor session = executionContext.getSession();
        final SessionFactoryImplementor factory = session.getFactory();
        final JdbcServices jdbcServices = factory.getJdbcServices();
        SqlAstTranslator<? extends JdbcOperationQueryMutation> updateTranslator = null;
        if (this.jdbcUpdate == null) {
            updateTranslator = this.createUpdateTranslator(executionContext);
        }
        final QueryParameterBindings queryParameterBindings = executionContext.getQueryParameterBindings();
        final DomainParameterXref domainParameterXref = this.domainParameterXref;
        final Map<QueryParameterImplementor<?>, Map<SqmParameter<?>, List<JdbcParametersList>>> jdbcParamsXref = this.jdbcParamsXref;
        final MappingMetamodelImplementor mappingMetamodel = factory.getRuntimeMetamodels().getMappingMetamodel();
        final FromClauseAccess tableGroupAccess = this.tableGroupAccess;
        Objects.requireNonNull(tableGroupAccess);
        final JdbcParameterBindings jdbcParameterBindings = SqmUtil.createJdbcParameterBindings(queryParameterBindings, domainParameterXref, jdbcParamsXref, mappingMetamodel, tableGroupAccess::findTableGroup, new SqmParameterMappingModelResolutionAccess() {
            @Override
            public <T> MappingModelExpressible<T> getResolvedMappingModelType(final SqmParameter<T> parameter) {
                return (MappingModelExpressible)SimpleUpdateQueryPlan.this.sqmParamMappingTypeResolutions.get(parameter);
            }
        }, session);
        if (this.jdbcUpdate != null && !this.jdbcUpdate.isCompatibleWith(jdbcParameterBindings, executionContext.getQueryOptions())) {
            updateTranslator = this.createUpdateTranslator(executionContext);
        }
        if (updateTranslator != null) {
            this.jdbcUpdate = (JdbcOperationQueryMutation)updateTranslator.translate(jdbcParameterBindings, executionContext.getQueryOptions());
        }
        return jdbcServices.getJdbcMutationExecutor().execute(this.jdbcUpdate, jdbcParameterBindings, sql -> session.getJdbcCoordinator().getStatementPreparer().prepareStatement(sql), (integer, preparedStatement) -> {}, (ExecutionContext)SqmJdbcExecutionContextAdapter.omittingLockingAndPaging(executionContext));
    }
    
    private SqlAstTranslator<? extends JdbcOperationQueryMutation> createUpdateTranslator(final DomainQueryExecutionContext executionContext) {
        final SessionFactoryImplementor factory = executionContext.getSession().getFactory();
        final SqmTranslation<? extends MutationStatement> sqmInterpretation = factory.getQueryEngine().getSqmTranslatorFactory().createMutationTranslator(this.sqmUpdate, executionContext.getQueryOptions(), this.domainParameterXref, executionContext.getQueryParameterBindings(), executionContext.getSession().getLoadQueryInfluencers(), factory).translate();
        this.tableGroupAccess = sqmInterpretation.getFromClauseAccess();
        final DomainParameterXref domainParameterXref = this.domainParameterXref;
        final SqmTranslation<? extends MutationStatement> obj = sqmInterpretation;
        Objects.requireNonNull(obj);
        this.jdbcParamsXref = SqmUtil.generateJdbcParamsXref(domainParameterXref, obj::getJdbcParamsBySqmParam);
        this.sqmParamMappingTypeResolutions = sqmInterpretation.getSqmParameterMappingModelTypeResolutions();
        return factory.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory().buildMutationTranslator(factory, (MutationStatement)sqmInterpretation.getSqlAst());
    }
}
