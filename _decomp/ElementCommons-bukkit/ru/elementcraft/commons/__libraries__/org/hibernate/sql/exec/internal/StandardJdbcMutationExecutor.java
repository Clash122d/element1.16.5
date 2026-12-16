// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.LogicalConnectionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.ConstraintViolationException;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import java.util.function.BiConsumer;
import java.sql.PreparedStatement;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcMutationExecutor;

public class StandardJdbcMutationExecutor implements JdbcMutationExecutor
{
    public static final StandardJdbcMutationExecutor INSTANCE;
    
    @Override
    public int execute(final JdbcOperationQueryMutation jdbcMutation, final JdbcParameterBindings jdbcParameterBindings, final Function<String, PreparedStatement> statementCreator, final BiConsumer<Integer, PreparedStatement> expectationCheck, final ExecutionContext executionContext) {
        final SharedSessionContractImplementor session = executionContext.getSession();
        session.autoFlushIfRequired(jdbcMutation.getAffectedTableNames());
        final LogicalConnectionImplementor logicalConnection = session.getJdbcCoordinator().getLogicalConnection();
        final JdbcServices jdbcServices = session.getJdbcServices();
        final QueryOptions queryOptions = executionContext.getQueryOptions();
        String finalSql;
        if (queryOptions == null) {
            finalSql = jdbcMutation.getSqlString();
        }
        else {
            finalSql = jdbcServices.getDialect().addSqlHintOrComment(jdbcMutation.getSqlString(), queryOptions, executionContext.getSession().getFactory().getSessionFactoryOptions().isCommentsEnabled());
        }
        try {
            final PreparedStatement preparedStatement = statementCreator.apply(finalSql);
            try {
                if (executionContext.getQueryOptions().getTimeout() != null) {
                    preparedStatement.setQueryTimeout(executionContext.getQueryOptions().getTimeout());
                }
                int paramBindingPosition = 1;
                for (final JdbcParameterBinder parameterBinder : jdbcMutation.getParameterBinders()) {
                    parameterBinder.bindParameterValue(preparedStatement, paramBindingPosition++, jdbcParameterBindings, executionContext);
                }
                session.getEventListenerManager().jdbcExecuteStatementStart();
                final EventManager eventManager = session.getEventManager();
                final HibernateMonitoringEvent jdbcPreparedStatementExecutionEvent = eventManager.beginJdbcPreparedStatementExecutionEvent();
                try {
                    final int rows = preparedStatement.executeUpdate();
                    expectationCheck.accept(rows, preparedStatement);
                    return rows;
                }
                finally {
                    eventManager.completeJdbcPreparedStatementExecutionEvent(jdbcPreparedStatementExecutionEvent, finalSql);
                    session.getEventListenerManager().jdbcExecuteStatementEnd();
                }
            }
            finally {
                logicalConnection.getResourceRegistry().release(preparedStatement);
            }
        }
        catch (final SQLException e) {
            final JDBCException exception = jdbcServices.getSqlExceptionHelper().convert(e, "JDBC exception executing SQL [" + finalSql);
            if (exception instanceof ConstraintViolationException && jdbcMutation instanceof JdbcOperationQueryInsert) {
                final ConstraintViolationException constraintViolationException = (ConstraintViolationException)exception;
                if (constraintViolationException.getKind() == ConstraintViolationException.ConstraintKind.UNIQUE) {
                    final JdbcOperationQueryInsert jdbcInsert = (JdbcOperationQueryInsert)jdbcMutation;
                    final String uniqueConstraintNameThatMayFail = jdbcInsert.getUniqueConstraintNameThatMayFail();
                    if (uniqueConstraintNameThatMayFail != null) {
                        final String violatedConstraintName = constraintViolationException.getConstraintName();
                        if (constraintNameMatches(uniqueConstraintNameThatMayFail, violatedConstraintName)) {
                            return 0;
                        }
                    }
                }
            }
            throw exception;
        }
        finally {
            executionContext.afterStatement(logicalConnection);
        }
    }
    
    private static boolean constraintNameMatches(final String uniqueConstraintNameThatMayFail, final String violatedConstraintName) {
        return uniqueConstraintNameThatMayFail.isEmpty() || uniqueConstraintNameThatMayFail.equalsIgnoreCase(violatedConstraintName) || (violatedConstraintName != null && violatedConstraintName.indexOf(46) > 0 && uniqueConstraintNameThatMayFail.equalsIgnoreCase(violatedConstraintName.substring(violatedConstraintName.lastIndexOf(46) + 1)));
    }
    
    static {
        INSTANCE = new StandardJdbcMutationExecutor();
    }
}
