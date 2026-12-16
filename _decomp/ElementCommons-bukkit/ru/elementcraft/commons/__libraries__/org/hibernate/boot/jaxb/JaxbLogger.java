// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.boot.jaxb", description = "Logging related to JAXB processing")
@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 90005501, max = 90005600)
public interface JaxbLogger extends BasicLogger
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.boot.jaxb";
    public static final JaxbLogger JAXB_LOGGER = Logger.getMessageLogger(JaxbLogger.class, "ru.elementcraft.commons.__libraries__.org.hibernate.orm.boot.jaxb");
}
