// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Message;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.LogMessage;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc", description = "Logging related to JDBC interactions")
@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 100001, max = 100500)
public interface JdbcLogging extends BasicLogger
{
    public static final String NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc";
    public static final Logger JDBC_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc");
    public static final JdbcLogging JDBC_MESSAGE_LOGGER = Logger.getMessageLogger(JdbcLogging.class, "ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc");
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 100001, value = "JDBC driver did not return the expected number of row counts (%s) - expected %s, but received %s")
    void unexpectedRowCounts(final String p0, final int p1, final int p2);
}
