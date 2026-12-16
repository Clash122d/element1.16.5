// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.sql.exec", description = "Logging related to the execution of SQL statements")
@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 90004001, max = 90005000)
public interface SqlExecLogger extends BasicLogger
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.sql.exec";
    public static final SqlExecLogger SQL_EXEC_LOGGER = Logger.getMessageLogger(SqlExecLogger.class, "ru.elementcraft.commons.__libraries__.org.hibernate.orm.sql.exec");
}
