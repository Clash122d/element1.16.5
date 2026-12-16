// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.log;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Message;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.LogMessage;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.connections.access", description = "Used to log details around use of `JdbcConnectionAccess`")
@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 10001501, max = 10002000)
public interface ConnectionAccessLogger extends BasicLogger
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.connections.access";
    public static final ConnectionAccessLogger INSTANCE = Logger.getMessageLogger(ConnectionAccessLogger.class, "ru.elementcraft.commons.__libraries__.org.hibernate.orm.connections.access");
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Connection obtained from JdbcConnectionAccess [%s] for (non-JTA) DDL execution was not in auto-commit mode; the Connection 'local transaction' will be committed and the Connection will be set into auto-commit mode.", id = 10001501)
    void informConnectionLocalTransactionForNonJtaDdl(final JdbcConnectionAccess p0);
}
