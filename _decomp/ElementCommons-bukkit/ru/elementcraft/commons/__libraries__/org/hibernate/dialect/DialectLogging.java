// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Message;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.LogMessage;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.dialect", description = "Logging related to the dialects of SQL implemented by particular RDBMS")
@ValidIdRange(min = 35001, max = 36000)
@MessageLogger(projectCode = "HHH")
public interface DialectLogging
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.dialect";
    public static final Logger DIALECT_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.dialect");
    public static final DialectLogging DIALECT_MESSAGE_LOGGER = Logger.getMessageLogger(DialectLogging.class, "ru.elementcraft.commons.__libraries__.org.hibernate.orm.dialect");
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Using dialect: %s", id = 35001)
    void usingDialect(final Dialect p0);
}
