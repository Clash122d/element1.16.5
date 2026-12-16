// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.internal;

import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmJdbcExecutionContextAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryMutationNative;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.BulkOperationCleanupAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.ParameterOccurrence;
import java.util.List;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.NonSelectQueryPlan;

public class NativeNonSelectQueryPlanImpl implements NonSelectQueryPlan
{
    private final String sql;
    private final Set<String> affectedTableNames;
    private final List<ParameterOccurrence> parameterList;
    
    public NativeNonSelectQueryPlanImpl(final String sql, final Set<String> affectedTableNames, final List<ParameterOccurrence> parameterList) {
        this.sql = sql;
        this.affectedTableNames = affectedTableNames;
        this.parameterList = parameterList;
    }
    
    @Override
    public int executeUpdate(final DomainQueryExecutionContext executionContext) {
        final SharedSessionContractImplementor session = executionContext.getSession();
        session.autoFlushIfRequired(this.affectedTableNames);
        BulkOperationCleanupAction.schedule(session, this.affectedTableNames);
        final QueryParameterBindings queryParameterBindings = executionContext.getQueryParameterBindings();
        List<JdbcParameterBinder> jdbcParameterBinders;
        JdbcParameterBindings jdbcParameterBindings;
        if (this.parameterList == null || this.parameterList.isEmpty()) {
            jdbcParameterBinders = Collections.emptyList();
            jdbcParameterBindings = JdbcParameterBindings.NO_BINDINGS;
        }
        else {
            jdbcParameterBinders = new ArrayList<JdbcParameterBinder>(this.parameterList.size());
            jdbcParameterBindings = new JdbcParameterBindingsImpl(queryParameterBindings, this.parameterList, jdbcParameterBinders, session.getFactory());
        }
        final SQLQueryParser parser = new SQLQueryParser(this.sql, null, session.getSessionFactory());
        final JdbcOperationQueryMutation jdbcMutation = new JdbcOperationQueryMutationNative(parser.process(), jdbcParameterBinders, this.affectedTableNames);
        return session.getJdbcServices().getJdbcMutationExecutor().execute(jdbcMutation, jdbcParameterBindings, sql -> session.getJdbcCoordinator().getStatementPreparer().prepareStatement(sql), (integer, preparedStatement) -> {}, (ExecutionContext)SqmJdbcExecutionContextAdapter.usingLockingAndPaging(executionContext));
    }
}
