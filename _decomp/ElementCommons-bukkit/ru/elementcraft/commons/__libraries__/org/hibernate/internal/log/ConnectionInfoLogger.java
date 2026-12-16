// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.log;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Cause;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Message;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.LogMessage;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.connections.pooling", description = "Logging related to connection pooling")
@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 10001001, max = 10001500)
public interface ConnectionInfoLogger extends BasicLogger
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.connections.pooling";
    public static final ConnectionInfoLogger INSTANCE = Logger.getMessageLogger(ConnectionInfoLogger.class, "ru.elementcraft.commons.__libraries__.org.hibernate.orm.connections.pooling");
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Using built-in connection pool (not intended for production use)", id = 10001002)
    void usingHibernateBuiltInConnectionPool();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Database info:\n%s", id = 10001005)
    void logConnectionInfoDetails(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 10001006, value = "No JDBC Driver class was specified by property `jakarta.persistence.jdbc.driver`, `hibernate.driver` or `javax.persistence.jdbc.driver`")
    void jdbcDriverNotSpecified();
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Cleaning up connection pool [%s]", id = 10001008)
    void cleaningUpConnectionPool(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Problem closing pooled connection", id = 10001009)
    void unableToClosePooledConnection(@Cause final SQLException p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Could not destroy connection pool", id = 10001010)
    void unableToDestroyConnectionPool(@Cause final Exception p0);
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Could not instantiate connection pool", id = 10001011)
    void unableToInstantiateConnectionPool(@Cause final Exception p0);
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Configuring connection pool [%s]", id = 10001012)
    void configureConnectionPool(final String p0);
}
