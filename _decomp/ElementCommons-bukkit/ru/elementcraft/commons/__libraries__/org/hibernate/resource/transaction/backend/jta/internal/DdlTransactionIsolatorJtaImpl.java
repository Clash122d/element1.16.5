// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.SystemException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatform;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Transaction;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.JdbcContext;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.DdlTransactionIsolator;

public class DdlTransactionIsolatorJtaImpl implements DdlTransactionIsolator
{
    private static final Logger log;
    private final JdbcContext jdbcContext;
    private final Transaction suspendedTransaction;
    private Connection jdbcConnection;
    
    public DdlTransactionIsolatorJtaImpl(final JdbcContext jdbcContext) {
        this.jdbcContext = jdbcContext;
        try {
            final JtaPlatform jtaPlatform = jdbcContext.getServiceRegistry().requireService(JtaPlatform.class);
            DdlTransactionIsolatorJtaImpl.log.tracef("DdlTransactionIsolatorJtaImpl#prepare: JtaPlatform -> %s", jtaPlatform);
            final TransactionManager tm = jtaPlatform.retrieveTransactionManager();
            if (tm == null) {
                throw new HibernateException("DdlTransactionIsolatorJtaImpl could not locate TransactionManager to suspend any current transaction; base JtaPlatform impl (" + jtaPlatform.toString() + ")?");
            }
            DdlTransactionIsolatorJtaImpl.log.tracef("DdlTransactionIsolatorJtaImpl#prepare: TransactionManager -> %s", tm);
            this.suspendedTransaction = tm.suspend();
            DdlTransactionIsolatorJtaImpl.log.tracef("DdlTransactionIsolatorJtaImpl#prepare: suspended Transaction -> %s", this.suspendedTransaction);
        }
        catch (final SystemException e) {
            throw new HibernateException("Unable to suspend current JTA transaction in preparation for DDL execution");
        }
    }
    
    @Override
    public JdbcContext getJdbcContext() {
        return this.jdbcContext;
    }
    
    @Override
    public Connection getIsolatedConnection() {
        return this.getIsolatedConnection(true);
    }
    
    @Override
    public Connection getIsolatedConnection(final boolean autocommit) {
        if (this.jdbcConnection == null) {
            try {
                this.jdbcConnection = this.jdbcContext.getJdbcConnectionAccess().obtainConnection();
            }
            catch (final SQLException e) {
                throw this.jdbcContext.getSqlExceptionHelper().convert(e, "Unable to open JDBC Connection for DDL execution");
            }
            try {
                if (this.jdbcConnection.getAutoCommit() != autocommit) {
                    this.jdbcConnection.setAutoCommit(autocommit);
                }
            }
            catch (final SQLException e) {
                throw this.jdbcContext.getSqlExceptionHelper().convert(e, "Unable set JDBC Connection for DDL execution to autocommit");
            }
        }
        return this.jdbcConnection;
    }
    
    @Override
    public void release() {
        if (this.jdbcConnection != null) {
            try {
                this.jdbcContext.getJdbcConnectionAccess().releaseConnection(this.jdbcConnection);
            }
            catch (final SQLException e) {
                throw this.jdbcContext.getSqlExceptionHelper().convert(e, "Unable to release JDBC Connection used for DDL execution");
            }
        }
        if (this.suspendedTransaction != null) {
            try {
                this.jdbcContext.getServiceRegistry().requireService(JtaPlatform.class).retrieveTransactionManager().resume(this.suspendedTransaction);
            }
            catch (final Exception e2) {
                throw new HibernateException("Unable to resume JTA transaction after DDL execution");
            }
        }
    }
    
    static {
        log = Logger.getLogger(DdlTransactionIsolatorJtaImpl.class);
    }
}
