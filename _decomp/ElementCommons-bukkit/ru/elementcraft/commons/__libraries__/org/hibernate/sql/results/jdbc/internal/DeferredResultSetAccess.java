// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionEventListenerManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.LogicalConnectionImplementor;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcLockStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.NoopLimitHandler;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.LimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlStatementLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcSelectExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class DeferredResultSetAccess extends AbstractResultSetAccess
{
    private static final CoreMessageLogger LOG;
    private final JdbcOperationQuerySelect jdbcSelect;
    private final JdbcParameterBindings jdbcParameterBindings;
    private final ExecutionContext executionContext;
    private final JdbcSelectExecutor.StatementCreator statementCreator;
    private final SqlStatementLogger sqlStatementLogger;
    private final String finalSql;
    private final Limit limit;
    private final LimitHandler limitHandler;
    private final boolean usesFollowOnLocking;
    private final int resultCountEstimate;
    private PreparedStatement preparedStatement;
    private ResultSet resultSet;
    
    public DeferredResultSetAccess(final JdbcOperationQuerySelect jdbcSelect, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext, final JdbcSelectExecutor.StatementCreator statementCreator, final int resultCountEstimate) {
        super(executionContext.getSession());
        this.jdbcParameterBindings = jdbcParameterBindings;
        this.executionContext = executionContext;
        this.jdbcSelect = jdbcSelect;
        this.statementCreator = statementCreator;
        this.sqlStatementLogger = executionContext.getSession().getJdbcServices().getSqlStatementLogger();
        this.resultCountEstimate = resultCountEstimate;
        final QueryOptions queryOptions = executionContext.getQueryOptions();
        if (queryOptions == null) {
            this.finalSql = jdbcSelect.getSqlString();
            this.limit = null;
            this.limitHandler = NoopLimitHandler.NO_LIMIT;
            this.usesFollowOnLocking = false;
        }
        else {
            final Dialect dialect = executionContext.getSession().getJdbcServices().getDialect();
            this.limit = queryOptions.getLimit();
            String sql;
            if (this.limit == null || this.limit.isEmpty() || jdbcSelect.usesLimitParameters()) {
                sql = jdbcSelect.getSqlString();
                this.limitHandler = NoopLimitHandler.NO_LIMIT;
            }
            else {
                this.limitHandler = dialect.getLimitHandler();
                sql = this.limitHandler.processSql(jdbcSelect.getSqlString(), this.limit, queryOptions);
            }
            final LockOptions lockOptions = queryOptions.getLockOptions();
            final JdbcLockStrategy jdbcLockStrategy = jdbcSelect.getLockStrategy();
            if (jdbcLockStrategy != JdbcLockStrategy.NONE && lockOptions != null && !lockOptions.isEmpty()) {
                this.usesFollowOnLocking = useFollowOnLocking(jdbcLockStrategy, sql, queryOptions, lockOptions, dialect);
                if (this.usesFollowOnLocking) {
                    final LockMode lockMode = this.determineFollowOnLockMode(lockOptions);
                    if (lockMode != LockMode.UPGRADE_SKIPLOCKED) {
                        if (lockOptions.getLockMode() != LockMode.NONE) {
                            DeferredResultSetAccess.LOG.usingFollowOnLocking();
                        }
                        final LockOptions lockOptionsToUse = new LockOptions(lockMode);
                        lockOptionsToUse.setTimeOut(lockOptions.getTimeOut());
                        lockOptionsToUse.setScope(lockOptions.getScope());
                        executionContext.getCallback().registerAfterLoadAction((entity, persister, session) -> session.asSessionImplementor().lock(persister.getEntityName(), entity, lockOptionsToUse));
                    }
                }
                else {
                    sql = dialect.applyLocksToSql(sql, lockOptions, Collections.emptyMap());
                }
            }
            else {
                this.usesFollowOnLocking = false;
            }
            this.finalSql = dialect.addSqlHintOrComment(sql, queryOptions, executionContext.getSession().getFactory().getSessionFactoryOptions().isCommentsEnabled());
        }
    }
    
    private static boolean useFollowOnLocking(final JdbcLockStrategy jdbcLockStrategy, final String sql, final QueryOptions queryOptions, final LockOptions lockOptions, final Dialect dialect) {
        switch (jdbcLockStrategy) {
            case FOLLOW_ON: {
                return true;
            }
            case AUTO: {
                return (lockOptions.getFollowOnLocking() == null) ? dialect.useFollowOnLocking(sql, queryOptions) : lockOptions.getFollowOnLocking();
            }
            default: {
                return false;
            }
        }
    }
    
    public LimitHandler getLimitHandler() {
        return this.limitHandler;
    }
    
    public Limit getLimit() {
        return this.limit;
    }
    
    @Override
    public ResultSet getResultSet() {
        if (this.resultSet == null) {
            this.executeQuery();
        }
        return this.resultSet;
    }
    
    @Override
    public SessionFactoryImplementor getFactory() {
        return this.executionContext.getSession().getFactory();
    }
    
    public String getFinalSql() {
        return this.finalSql;
    }
    
    public boolean usesFollowOnLocking() {
        return this.usesFollowOnLocking;
    }
    
    protected void bindParameters(final PreparedStatement preparedStatement) throws SQLException {
        final QueryOptions queryOptions = this.executionContext.getQueryOptions();
        if (queryOptions != null) {
            if (queryOptions.getFetchSize() != null) {
                preparedStatement.setFetchSize(queryOptions.getFetchSize());
            }
            if (queryOptions.getTimeout() != null) {
                preparedStatement.setQueryTimeout(queryOptions.getTimeout());
            }
        }
        int paramBindingPosition = 1;
        paramBindingPosition += this.limitHandler.bindLimitParametersAtStartOfQuery(this.limit, preparedStatement, paramBindingPosition);
        for (final JdbcParameterBinder parameterBinder : this.jdbcSelect.getParameterBinders()) {
            parameterBinder.bindParameterValue(preparedStatement, paramBindingPosition++, this.jdbcParameterBindings, this.executionContext);
        }
        paramBindingPosition += this.limitHandler.bindLimitParametersAtEndOfQuery(this.limit, preparedStatement, paramBindingPosition);
        if (!this.jdbcSelect.usesLimitParameters() && this.limit != null && this.limit.getMaxRows() != null) {
            this.limitHandler.setMaxRows(this.limit, preparedStatement);
        }
        else {
            final int maxRows = this.jdbcSelect.getMaxRows();
            if (maxRows != Integer.MAX_VALUE) {
                preparedStatement.setMaxRows(maxRows);
            }
        }
    }
    
    private void executeQuery() {
        final LogicalConnectionImplementor logicalConnection = this.getPersistenceContext().getJdbcCoordinator().getLogicalConnection();
        final SharedSessionContractImplementor session = this.executionContext.getSession();
        try {
            DeferredResultSetAccess.LOG.tracef("Executing query to retrieve ResultSet : %s", this.finalSql);
            this.bindParameters(this.preparedStatement = this.statementCreator.createStatement(this.executionContext, this.finalSql));
            final SessionEventListenerManager eventListenerManager = session.getEventListenerManager();
            long executeStartNanos = 0L;
            if (this.sqlStatementLogger.getLogSlowQuery() > 0L) {
                executeStartNanos = System.nanoTime();
            }
            final EventManager eventManager = session.getEventManager();
            final HibernateMonitoringEvent jdbcPreparedStatementExecutionEvent = eventManager.beginJdbcPreparedStatementExecutionEvent();
            try {
                eventListenerManager.jdbcExecuteStatementStart();
                this.resultSet = this.wrapResultSet(this.preparedStatement.executeQuery());
            }
            finally {
                eventManager.completeJdbcPreparedStatementExecutionEvent(jdbcPreparedStatementExecutionEvent, this.finalSql);
                eventListenerManager.jdbcExecuteStatementEnd();
                this.sqlStatementLogger.logSlowQuery(this.finalSql, executeStartNanos, this.context());
            }
            this.skipRows(this.resultSet);
            logicalConnection.getResourceRegistry().register(this.resultSet, this.preparedStatement);
        }
        catch (final SQLException e) {
            try {
                this.release();
            }
            catch (final RuntimeException e2) {
                e.addSuppressed(e2);
            }
            throw session.getJdbcServices().getSqlExceptionHelper().convert(e, "JDBC exception executing SQL [" + this.finalSql);
        }
    }
    
    private JdbcSessionContext context() {
        return this.executionContext.getSession().getJdbcCoordinator().getJdbcSessionOwner().getJdbcSessionContext();
    }
    
    protected void skipRows(final ResultSet resultSet) throws SQLException {
        int rowsToSkip;
        if (!this.jdbcSelect.usesLimitParameters() && this.limit != null && this.limit.getFirstRow() != null && !this.limitHandler.supportsLimitOffset()) {
            rowsToSkip = this.limit.getFirstRow();
        }
        else {
            rowsToSkip = this.jdbcSelect.getRowsToSkip();
        }
        if (rowsToSkip != 0) {
            try {
                resultSet.absolute(rowsToSkip);
            }
            catch (final SQLException ex) {
                try {
                    resultSet.next();
                }
                catch (final SQLException ex2) {
                    throw ex;
                }
                for (int i = 1; i < rowsToSkip && resultSet.next(); ++i) {}
            }
        }
    }
    
    protected ResultSet wrapResultSet(final ResultSet resultSet) throws SQLException {
        return resultSet;
    }
    
    protected LockMode determineFollowOnLockMode(final LockOptions lockOptions) {
        final LockMode lockModeToUse = lockOptions.findGreatestLockMode();
        if (lockOptions.hasAliasSpecificLockModes()) {
            if (lockOptions.getLockMode() == LockMode.NONE && lockModeToUse == LockMode.NONE) {
                return lockModeToUse;
            }
            DeferredResultSetAccess.LOG.aliasSpecificLockingWithFollowOnLocking(lockModeToUse);
        }
        return lockModeToUse;
    }
    
    @Override
    public void release() {
        final LogicalConnectionImplementor logicalConnection = this.getPersistenceContext().getJdbcCoordinator().getLogicalConnection();
        if (this.resultSet != null) {
            logicalConnection.getResourceRegistry().release(this.resultSet, this.preparedStatement);
            this.resultSet = null;
        }
        if (this.preparedStatement != null) {
            logicalConnection.getResourceRegistry().release(this.preparedStatement);
            this.preparedStatement = null;
        }
        logicalConnection.afterStatement();
    }
    
    @Override
    public int getResultCountEstimate() {
        if (this.limit != null && this.limit.getMaxRows() != null) {
            return this.limit.getMaxRows();
        }
        if (this.jdbcSelect.getLimitParameter() != null) {
            return (int)this.jdbcParameterBindings.getBinding(this.jdbcSelect.getLimitParameter()).getBindValue();
        }
        if (this.resultCountEstimate > 0) {
            return this.resultCountEstimate;
        }
        return super.getResultCountEstimate();
    }
    
    static {
        LOG = CoreLogging.messageLogger(DeferredResultSetAccess.class);
    }
}
