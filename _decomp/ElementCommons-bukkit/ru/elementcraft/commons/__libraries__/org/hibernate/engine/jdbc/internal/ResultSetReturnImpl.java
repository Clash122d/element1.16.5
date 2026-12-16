// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlStatementLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.ResultSetReturn;

public class ResultSetReturnImpl implements ResultSetReturn
{
    private final JdbcCoordinator jdbcCoordinator;
    private final Dialect dialect;
    private final SqlStatementLogger sqlStatementLogger;
    private final SqlExceptionHelper sqlExceptionHelper;
    
    public ResultSetReturnImpl(final JdbcCoordinator jdbcCoordinator, final JdbcServices jdbcServices) {
        this.jdbcCoordinator = jdbcCoordinator;
        this.dialect = jdbcServices.getDialect();
        this.sqlStatementLogger = jdbcServices.getSqlStatementLogger();
        this.sqlExceptionHelper = jdbcServices.getSqlExceptionHelper();
    }
    
    @Override
    public ResultSet extract(final PreparedStatement statement, final String sql) {
        long executeStartNanos = 0L;
        if (this.sqlStatementLogger.getLogSlowQuery() > 0L) {
            executeStartNanos = System.nanoTime();
        }
        try {
            final EventManager eventManager = this.jdbcCoordinator.getJdbcSessionOwner().getEventManager();
            final HibernateMonitoringEvent jdbcPreparedStatementExecutionEvent = eventManager.beginJdbcPreparedStatementExecutionEvent();
            ResultSet rs;
            try {
                this.jdbcExecuteStatementStart();
                rs = statement.executeQuery();
            }
            finally {
                eventManager.completeJdbcPreparedStatementExecutionEvent(jdbcPreparedStatementExecutionEvent, sql);
                this.jdbcExecuteStatementEnd();
                this.sqlStatementLogger.logSlowQuery(sql, executeStartNanos, this.context());
            }
            this.postExtract(rs, statement);
            return rs;
        }
        catch (final SQLException e) {
            throw this.sqlExceptionHelper.convert(e, "could not extract ResultSet", sql);
        }
    }
    
    private JdbcSessionContext context() {
        return this.jdbcCoordinator.getJdbcSessionOwner().getJdbcSessionContext();
    }
    
    private void jdbcExecuteStatementEnd() {
        this.jdbcCoordinator.getJdbcSessionOwner().getJdbcSessionContext().getObserver().jdbcExecuteStatementEnd();
    }
    
    private void jdbcExecuteStatementStart() {
        this.jdbcCoordinator.getJdbcSessionOwner().getJdbcSessionContext().getObserver().jdbcExecuteStatementStart();
    }
    
    @Override
    public ResultSet extract(final Statement statement, final String sql) {
        this.sqlStatementLogger.logStatement(sql);
        long executeStartNanos = 0L;
        if (this.sqlStatementLogger.getLogSlowQuery() > 0L) {
            executeStartNanos = System.nanoTime();
        }
        try {
            final EventManager eventManager = this.jdbcCoordinator.getJdbcSessionOwner().getEventManager();
            final HibernateMonitoringEvent jdbcPreparedStatementExecutionEvent = eventManager.beginJdbcPreparedStatementExecutionEvent();
            ResultSet rs;
            try {
                this.jdbcExecuteStatementStart();
                rs = statement.executeQuery(sql);
            }
            finally {
                eventManager.completeJdbcPreparedStatementExecutionEvent(jdbcPreparedStatementExecutionEvent, sql);
                this.jdbcExecuteStatementEnd();
                this.sqlStatementLogger.logSlowQuery(sql, executeStartNanos, this.context());
            }
            this.postExtract(rs, statement);
            return rs;
        }
        catch (final SQLException e) {
            throw this.sqlExceptionHelper.convert(e, "could not extract ResultSet", sql);
        }
    }
    
    @Override
    public ResultSet execute(final PreparedStatement statement, final String sql) {
        long executeStartNanos = 0L;
        if (this.sqlStatementLogger.getLogSlowQuery() > 0L) {
            executeStartNanos = System.nanoTime();
        }
        try {
            final EventManager eventManager = this.jdbcCoordinator.getJdbcSessionOwner().getEventManager();
            final HibernateMonitoringEvent jdbcPreparedStatementExecutionEvent = eventManager.beginJdbcPreparedStatementExecutionEvent();
            ResultSet rs;
            try {
                this.jdbcExecuteStatementStart();
                if (!statement.execute()) {
                    while (!statement.getMoreResults() && statement.getUpdateCount() != -1) {}
                }
                rs = statement.getResultSet();
            }
            finally {
                eventManager.completeJdbcPreparedStatementExecutionEvent(jdbcPreparedStatementExecutionEvent, sql);
                this.jdbcExecuteStatementEnd();
                this.sqlStatementLogger.logSlowQuery(sql, executeStartNanos, this.context());
            }
            this.postExtract(rs, statement);
            return rs;
        }
        catch (final SQLException e) {
            throw this.sqlExceptionHelper.convert(e, "could not execute statement", sql);
        }
    }
    
    @Override
    public ResultSet execute(final Statement statement, final String sql) {
        this.sqlStatementLogger.logStatement(sql);
        long executeStartNanos = 0L;
        if (this.sqlStatementLogger.getLogSlowQuery() > 0L) {
            executeStartNanos = System.nanoTime();
        }
        try {
            final EventManager eventManager = this.jdbcCoordinator.getJdbcSessionOwner().getEventManager();
            final HibernateMonitoringEvent jdbcPreparedStatementExecutionEvent = eventManager.beginJdbcPreparedStatementExecutionEvent();
            ResultSet rs;
            try {
                this.jdbcExecuteStatementStart();
                if (!statement.execute(sql)) {
                    while (!statement.getMoreResults() && statement.getUpdateCount() != -1) {}
                }
                rs = statement.getResultSet();
            }
            finally {
                eventManager.completeJdbcPreparedStatementExecutionEvent(jdbcPreparedStatementExecutionEvent, sql);
                this.jdbcExecuteStatementEnd();
                this.sqlStatementLogger.logSlowQuery(sql, executeStartNanos, this.context());
            }
            this.postExtract(rs, statement);
            return rs;
        }
        catch (final SQLException e) {
            throw this.sqlExceptionHelper.convert(e, "could not execute statement", sql);
        }
    }
    
    @Override
    public int executeUpdate(final PreparedStatement statement, final String sql) {
        assert statement != null;
        long executeStartNanos = 0L;
        if (this.sqlStatementLogger.getLogSlowQuery() > 0L) {
            executeStartNanos = System.nanoTime();
        }
        final EventManager eventManager = this.jdbcCoordinator.getJdbcSessionOwner().getEventManager();
        final HibernateMonitoringEvent jdbcPreparedStatementExecutionEvent = eventManager.beginJdbcPreparedStatementExecutionEvent();
        try {
            this.jdbcExecuteStatementStart();
            return statement.executeUpdate();
        }
        catch (final SQLException e) {
            throw this.sqlExceptionHelper.convert(e, "could not execute statement", sql);
        }
        finally {
            eventManager.completeJdbcPreparedStatementExecutionEvent(jdbcPreparedStatementExecutionEvent, sql);
            this.jdbcExecuteStatementEnd();
            this.sqlStatementLogger.logSlowQuery(sql, executeStartNanos, this.context());
        }
    }
    
    @Override
    public int executeUpdate(final Statement statement, final String sql) {
        this.sqlStatementLogger.logStatement(sql);
        long executeStartNanos = 0L;
        if (this.sqlStatementLogger.getLogSlowQuery() > 0L) {
            executeStartNanos = System.nanoTime();
        }
        final EventManager eventManager = this.jdbcCoordinator.getJdbcSessionOwner().getEventManager();
        final HibernateMonitoringEvent jdbcPreparedStatementExecutionEvent = eventManager.beginJdbcPreparedStatementExecutionEvent();
        try {
            this.jdbcExecuteStatementStart();
            return statement.executeUpdate(sql);
        }
        catch (final SQLException e) {
            throw this.sqlExceptionHelper.convert(e, "could not execute statement", sql);
        }
        finally {
            eventManager.completeJdbcPreparedStatementExecutionEvent(jdbcPreparedStatementExecutionEvent, sql);
            this.jdbcExecuteStatementEnd();
            this.sqlStatementLogger.logSlowQuery(sql, executeStartNanos, this.context());
        }
    }
    
    private void postExtract(final ResultSet rs, final Statement st) {
        if (rs != null) {
            this.jdbcCoordinator.getLogicalConnection().getResourceRegistry().register(rs, st);
        }
    }
}
