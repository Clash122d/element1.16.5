// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Message;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.LogMessage;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.boot", description = "Logging related to ")
@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 10010001, max = 10010050)
public interface LobCreationLogging extends BasicLogger
{
    public static final String NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc.lob";
    public static final Logger LOB_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc.lob");
    public static final LobCreationLogging LOB_MESSAGE_LOGGER = Logger.getMessageLogger(LobCreationLogging.class, "ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc.lob");
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Disabling contextual LOB creation as %s is true", id = 10010001)
    void disablingContextualLOBCreation(final String p0);
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Disabling contextual LOB creation as connection was null", id = 10010002)
    void disablingContextualLOBCreationSinceConnectionNull();
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Disabling contextual LOB creation as JDBC driver reported JDBC version [%s] less than 4", id = 10010003)
    void nonContextualLobCreationJdbcVersion(final int p0);
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Disabling contextual LOB creation as Dialect reported it is not supported", id = 10010004)
    void nonContextualLobCreationDialect();
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Disabling contextual LOB creation as createClob() method threw error : %s", id = 10010005)
    void contextualClobCreationFailed(final Throwable p0);
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(value = "Disabling contextual NCLOB creation as createNClob() method threw error : %s", id = 10010006)
    void contextualNClobCreationFailed(final Throwable p0);
}
