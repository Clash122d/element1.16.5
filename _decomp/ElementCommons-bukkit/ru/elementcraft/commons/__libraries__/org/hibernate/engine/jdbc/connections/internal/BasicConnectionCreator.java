// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import java.sql.Statement;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.ViolatedConstraintNameExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.JDBCConnectionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.internal.SQLStateConversionDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConversionDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ValueHolder;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;

public abstract class BasicConnectionCreator implements ConnectionCreator
{
    private final ServiceRegistryImplementor serviceRegistry;
    private final String url;
    private final Properties connectionProps;
    private final boolean autoCommit;
    private final Integer isolation;
    private final String initSql;
    private final ValueHolder<SQLExceptionConversionDelegate> simpleConverterAccess;
    
    public BasicConnectionCreator(final ServiceRegistryImplementor serviceRegistry, final String url, final Properties connectionProps, final boolean autocommit, final Integer isolation, final String initSql) {
        this.simpleConverterAccess = new ValueHolder<SQLExceptionConversionDelegate>(() -> new SQLExceptionConversionDelegate() {
            private final SQLStateConversionDelegate sqlStateDelegate;
            
            {
                this.sqlStateDelegate = new SQLStateConversionDelegate(() -> {
                    throw new HibernateException("Unexpected call to ConversionContext.getViolatedConstraintNameExtractor");
                });
            }
            
            @Override
            public JDBCException convert(final SQLException sqlException, final String message, final String sql) {
                JDBCException exception = this.sqlStateDelegate.convert(sqlException, message, sql);
                if (exception == null) {
                    exception = new JDBCConnectionException(message, sqlException, sql);
                }
                return exception;
            }
        });
        this.serviceRegistry = serviceRegistry;
        this.url = url;
        this.connectionProps = connectionProps;
        this.autoCommit = autocommit;
        this.isolation = isolation;
        this.initSql = initSql;
    }
    
    @Override
    public String getUrl() {
        return this.url;
    }
    
    @Override
    public Connection createConnection() {
        final Connection conn = this.makeConnection(this.url, this.connectionProps);
        if (conn == null) {
            throw new HibernateException("Unable to make JDBC Connection [" + this.url);
        }
        try {
            try {
                if (this.isolation != null) {
                    conn.setTransactionIsolation(this.isolation);
                }
            }
            catch (final SQLException e) {
                throw this.convertSqlException("Unable to set transaction isolation (" + this.isolation, e);
            }
            try {
                if (conn.getAutoCommit() != this.autoCommit) {
                    conn.setAutoCommit(this.autoCommit);
                }
            }
            catch (final SQLException e) {
                throw this.convertSqlException("Unable to set auto-commit (" + this.autoCommit, e);
            }
            if (this.initSql != null && !this.initSql.trim().isEmpty()) {
                try (final Statement s = conn.createStatement()) {
                    s.execute(this.initSql);
                }
                catch (final SQLException e) {
                    throw this.convertSqlException("Unable to execute initSql (" + this.initSql, e);
                }
            }
        }
        catch (final RuntimeException | Error e2) {
            try {
                conn.close();
            }
            catch (final SQLException ex) {
                e2.addSuppressed(ex);
            }
            throw e2;
        }
        return conn;
    }
    
    protected JDBCException convertSqlException(final String message, final SQLException e) {
        final String fullMessage = message + " [" + e.getMessage();
        try {
            final JdbcServices jdbcServices = this.serviceRegistry.getService(JdbcServices.class);
            if (jdbcServices != null && jdbcServices.getSqlExceptionHelper() != null) {
                return jdbcServices.getSqlExceptionHelper().convert(e, fullMessage);
            }
        }
        catch (final ServiceException ex) {}
        return this.simpleConverterAccess.getValue().convert(e, fullMessage, null);
    }
    
    protected abstract Connection makeConnection(final String p0, final Properties p1);
    
    public Properties getConnectionProperties() {
        return new Properties(this.connectionProps);
    }
}
