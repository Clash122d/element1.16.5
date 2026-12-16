// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.results", description = "Logging related to `DomainResult` graphs which build individual parts of the domain model from JDBC or from cache")
@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 90005001, max = 90005100)
public interface ResultsLogger extends BasicLogger
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.results";
    public static final Logger RESULTS_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.results");
    public static final ResultsLogger RESULTS_MESSAGE_LOGGER = Logger.getMessageLogger(ResultsLogger.class, "ru.elementcraft.commons.__libraries__.org.hibernate.orm.results");
    
    default String subLoggerName(final String subName) {
        return "ru.elementcraft.commons.__libraries__.org.hibernate.orm.results." + subName;
    }
    
    default Logger subLogger(final String subName) {
        return Logger.getLogger(subLoggerName(subName));
    }
}
