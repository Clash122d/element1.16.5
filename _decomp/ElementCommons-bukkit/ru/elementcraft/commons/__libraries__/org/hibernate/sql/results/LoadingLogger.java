// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.results.loading", description = "Logging related to building parts of the domain model from JDBC or from cache")
@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 90005801, max = 90005900)
public interface LoadingLogger extends BasicLogger
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.results.loading";
    public static final Logger LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.results.loading");
    public static final LoadingLogger MESSAGE_LOGGER = Logger.getMessageLogger(LoadingLogger.class, "ru.elementcraft.commons.__libraries__.org.hibernate.orm.results.loading");
    public static final boolean TRACE_ENABLED = LoadingLogger.LOGGER.isTraceEnabled();
    public static final boolean DEBUG_ENABLED = LoadingLogger.LOGGER.isDebugEnabled();
    
    default String subLoggerName(final String subName) {
        return "ru.elementcraft.commons.__libraries__.org.hibernate.orm.results.loading." + subName;
    }
    
    default Logger subLogger(final String subName) {
        return Logger.getLogger(subLoggerName(subName));
    }
}
