// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Message;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.LogMessage;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Cause;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.query.hql", description = "Logging related to HQL parsing")
@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 90003501, max = 90004000)
public interface HqlLogging extends BasicLogger
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.query.hql";
    public static final HqlLogging QUERY_LOGGER = Logger.getMessageLogger(HqlLogging.class, "ru.elementcraft.commons.__libraries__.org.hibernate.orm.query.hql");
    
    default String subLoggerName(final String subName) {
        return "ru.elementcraft.commons.__libraries__.org.hibernate.orm.query.hql." + subName;
    }
    
    default Logger subLogger(final String subName) {
        return Logger.getLogger(subLoggerName(subName));
    }
    
    default <T> T subLogger(final String subName, final Class<T> loggerJavaType) {
        return Logger.getMessageLogger(loggerJavaType, subLoggerName(subName));
    }
    
    @LogMessage(level = Logger.Level.ERROR)
    @Message(value = "Error in named query: %s", id = 90003501)
    void namedQueryError(final String p0, @Cause final HibernateException p1);
}
