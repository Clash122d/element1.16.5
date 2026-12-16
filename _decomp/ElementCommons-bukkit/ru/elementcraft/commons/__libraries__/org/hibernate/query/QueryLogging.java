// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Message;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.LogMessage;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Cause;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.query", description = "Logging related to Query processing")
@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 90003001, max = 90003500)
public interface QueryLogging extends BasicLogger
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.query";
    public static final Logger QUERY_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.query");
    public static final QueryLogging QUERY_MESSAGE_LOGGER = Logger.getMessageLogger(QueryLogging.class, "ru.elementcraft.commons.__libraries__.org.hibernate.orm.query");
    
    default String subLoggerName(final String subName) {
        return "ru.elementcraft.commons.__libraries__.org.hibernate.orm.query." + subName;
    }
    
    default Logger subLogger(final String subName) {
        return Logger.getLogger(subLoggerName(subName));
    }
    
    default <T> T subLogger(final String subName, final Class<T> loggerJavaType) {
        return Logger.getMessageLogger(loggerJavaType, subLoggerName(subName));
    }
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Error in named query: %s", id = 90003001)
    void namedQueryError(final String p0, @Cause final HibernateException p1);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Unable to determine lock mode value : %s -> %s", id = 90003002)
    void unableToDetermineLockModeValue(final String p0, final Object p1);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(value = "Ignoring unrecognized query hint [%s]", id = 90003003)
    void ignoringUnrecognizedQueryHint(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "firstResult/maxResults specified with collection fetch; applying in memory", id = 90003004)
    void firstOrMaxResultsSpecifiedWithCollectionFetch();
}
