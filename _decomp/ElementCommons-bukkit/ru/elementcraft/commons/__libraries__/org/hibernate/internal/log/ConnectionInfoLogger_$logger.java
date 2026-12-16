// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.log;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Locale;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.DelegatingBasicLogger;

public class ConnectionInfoLogger_$logger extends DelegatingBasicLogger implements ConnectionInfoLogger, BasicLogger, Serializable
{
    private static final long serialVersionUID = 1L;
    private static final String FQCN;
    private static final Locale LOCALE;
    
    public ConnectionInfoLogger_$logger(final Logger log) {
        super(log);
    }
    
    protected Locale getLoggingLocale() {
        return ConnectionInfoLogger_$logger.LOCALE;
    }
    
    @Override
    public final void usingHibernateBuiltInConnectionPool() {
        super.log.logf(ConnectionInfoLogger_$logger.FQCN, Logger.Level.WARN, null, this.usingHibernateBuiltInConnectionPool$str(), new Object[0]);
    }
    
    protected String usingHibernateBuiltInConnectionPool$str() {
        return "HHH10001002: Using built-in connection pool (not intended for production use)";
    }
    
    @Override
    public final void logConnectionInfoDetails(final String databaseConnectionInfo) {
        super.log.logf(ConnectionInfoLogger_$logger.FQCN, Logger.Level.INFO, null, this.logConnectionInfoDetails$str(), databaseConnectionInfo);
    }
    
    protected String logConnectionInfoDetails$str() {
        return "HHH10001005: Database info:\n%s";
    }
    
    @Override
    public final void jdbcDriverNotSpecified() {
        super.log.logf(ConnectionInfoLogger_$logger.FQCN, Logger.Level.WARN, null, this.jdbcDriverNotSpecified$str(), new Object[0]);
    }
    
    protected String jdbcDriverNotSpecified$str() {
        return "HHH10001006: No JDBC Driver class was specified by property `jakarta.persistence.jdbc.driver`, `hibernate.driver` or `javax.persistence.jdbc.driver`";
    }
    
    @Override
    public final void cleaningUpConnectionPool(final String info) {
        super.log.logf(ConnectionInfoLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.cleaningUpConnectionPool$str(), info);
    }
    
    protected String cleaningUpConnectionPool$str() {
        return "HHH10001008: Cleaning up connection pool [%s]";
    }
    
    @Override
    public final void unableToClosePooledConnection(final SQLException e) {
        super.log.logf(ConnectionInfoLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToClosePooledConnection$str(), new Object[0]);
    }
    
    protected String unableToClosePooledConnection$str() {
        return "HHH10001009: Problem closing pooled connection";
    }
    
    @Override
    public final void unableToDestroyConnectionPool(final Exception e) {
        super.log.logf(ConnectionInfoLogger_$logger.FQCN, Logger.Level.WARN, e, this.unableToDestroyConnectionPool$str(), new Object[0]);
    }
    
    protected String unableToDestroyConnectionPool$str() {
        return "HHH10001010: Could not destroy connection pool";
    }
    
    @Override
    public final void unableToInstantiateConnectionPool(final Exception e) {
        super.log.logf(ConnectionInfoLogger_$logger.FQCN, Logger.Level.DEBUG, e, this.unableToInstantiateConnectionPool$str(), new Object[0]);
    }
    
    protected String unableToInstantiateConnectionPool$str() {
        return "HHH10001011: Could not instantiate connection pool";
    }
    
    @Override
    public final void configureConnectionPool(final String type) {
        super.log.logf(ConnectionInfoLogger_$logger.FQCN, Logger.Level.DEBUG, null, this.configureConnectionPool$str(), type);
    }
    
    protected String configureConnectionPool$str() {
        return "HHH10001012: Configuring connection pool [%s]";
    }
    
    static {
        FQCN = ConnectionInfoLogger_$logger.class.getName();
        LOCALE = Locale.ROOT;
    }
}
