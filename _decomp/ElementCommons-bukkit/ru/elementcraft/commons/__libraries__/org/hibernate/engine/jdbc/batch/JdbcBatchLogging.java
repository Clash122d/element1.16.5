// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Message;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.LogMessage;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc.batch", description = "Logging related to JDBC batch execution")
@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 100501, max = 101000)
public interface JdbcBatchLogging extends BasicLogger
{
    public static final String NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc.batch";
    public static final Logger BATCH_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc.batch");
    public static final JdbcBatchLogging BATCH_MESSAGE_LOGGER = Logger.getMessageLogger(JdbcBatchLogging.class, "ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc.batch");
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 100502, value = "Unable to release batch statement...")
    void unableToReleaseBatchStatement();
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(id = 100503, value = "On release of batch it still contained JDBC statements")
    void batchContainedStatementsOnRelease();
}
