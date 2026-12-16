// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ExceptionHelper;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.ConnectionAccessLogger;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.JdbcContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.DdlTransactionIsolator;

public class DdlTransactionIsolatorNonJtaImpl implements DdlTransactionIsolator
{
    private final JdbcContext jdbcContext;
    private Connection jdbcConnection;
    private boolean unsetAutoCommit;
    
    public DdlTransactionIsolatorNonJtaImpl(final JdbcContext jdbcContext) {
        this.jdbcContext = jdbcContext;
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
                try {
                    if (this.jdbcConnection.getAutoCommit() != autocommit) {
                        try {
                            if (autocommit) {
                                ConnectionAccessLogger.INSTANCE.informConnectionLocalTransactionForNonJtaDdl(this.jdbcContext.getJdbcConnectionAccess());
                                this.jdbcConnection.commit();
                            }
                            this.jdbcConnection.setAutoCommit(autocommit);
                            this.unsetAutoCommit = true;
                        }
                        catch (final SQLException e) {
                            throw this.jdbcContext.getSqlExceptionHelper().convert(e, "Unable to set JDBC Connection auto-commit mode in preparation for DDL execution");
                        }
                    }
                }
                catch (final SQLException e) {
                    throw this.jdbcContext.getSqlExceptionHelper().convert(e, "Unable to check JDBC Connection auto-commit in preparation for DDL execution");
                }
            }
            catch (final SQLException e) {
                throw this.jdbcContext.getSqlExceptionHelper().convert(e, "Unable to open JDBC Connection for DDL execution");
            }
        }
        return this.jdbcConnection;
    }
    
    @Override
    public void release() {
        if (this.jdbcConnection != null) {
            Throwable originalException = null;
            try {
                if (this.unsetAutoCommit) {
                    try {
                        this.jdbcConnection.setAutoCommit(!this.jdbcConnection.getAutoCommit());
                    }
                    catch (final SQLException e) {
                        originalException = this.jdbcContext.getSqlExceptionHelper().convert(e, "Unable to unset auto-commit mode for JDBC Connection used for DDL execution");
                    }
                    catch (final Throwable t1) {
                        originalException = t1;
                    }
                }
            }
            finally {
                Throwable suppressed = null;
                try {
                    this.jdbcContext.getJdbcConnectionAccess().releaseConnection(this.jdbcConnection);
                }
                catch (final SQLException e2) {
                    suppressed = this.jdbcContext.getSqlExceptionHelper().convert(e2, "Unable to release JDBC Connection used for DDL execution");
                }
                catch (final Throwable t2) {
                    suppressed = t2;
                }
                this.jdbcConnection = null;
                if (suppressed != null) {
                    if (originalException == null) {
                        originalException = suppressed;
                    }
                    else {
                        originalException.addSuppressed(suppressed);
                    }
                }
            }
            if (originalException != null) {
                ExceptionHelper.doThrow(originalException);
            }
        }
    }
}
