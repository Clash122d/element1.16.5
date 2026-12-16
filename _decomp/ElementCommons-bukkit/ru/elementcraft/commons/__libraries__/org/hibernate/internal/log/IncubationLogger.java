// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.log;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Message;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.LogMessage;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;

@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 90006001, max = 90007000)
public interface IncubationLogger
{
    public static final String CATEGORY = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.incubating";
    public static final IncubationLogger INCUBATION_LOGGER = Logger.getMessageLogger(IncubationLogger.class, "ru.elementcraft.commons.__libraries__.org.hibernate.orm.incubating");
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 90006001, value = "Encountered incubating setting [%s].  See javadoc on corresponding `org.hibernate.cfg.AvailableSettings` constant for details.")
    void incubatingSetting(final String p0);
}
