// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanContainer;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Message;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.LogMessage;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.beans", description = "Logging related to Hibernate's support for managed beans (CDI, etc)")
@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 10005001, max = 10010000)
public interface BeansMessageLogger
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.beans";
    public static final BeansMessageLogger BEANS_MSG_LOGGER = Logger.getMessageLogger(BeansMessageLogger.class, "ru.elementcraft.commons.__libraries__.org.hibernate.orm.beans");
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 10005001, value = "An explicit CDI BeanManager reference [%s] was passed to Hibernate, but CDI is not available on the Hibernate ClassLoader.  This is likely going to lead to exceptions later on in bootstrap")
    void beanManagerButCdiNotAvailable(final Object p0);
    
    @LogMessage(level = Logger.Level.INFO)
    @Message(id = 10005002, value = "No explicit CDI BeanManager reference was passed to Hibernate, but CDI is available on the Hibernate ClassLoader.")
    void noBeanManagerButCdiAvailable();
    
    @LogMessage(level = Logger.Level.DEBUG)
    @Message(id = 10005004, value = "Stopping BeanContainer: %s")
    void stoppingBeanContainer(final BeanContainer p0);
}
