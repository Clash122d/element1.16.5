// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Message;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.LogMessage;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.ormbytecode.interceptor", description = "Logging related to bytecode-based interception")
@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 90005901, max = 90006000)
public interface BytecodeInterceptorLogging extends BasicLogger
{
    public static final String SUB_NAME = "interceptor";
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.ormbytecode.interceptor";
    public static final Logger LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.ormbytecode.interceptor");
    public static final BytecodeInterceptorLogging MESSAGE_LOGGER = Logger.getMessageLogger(BytecodeInterceptorLogging.class, "ru.elementcraft.commons.__libraries__.org.hibernate.ormbytecode.interceptor");
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 90005901, value = "`%s#%s` was mapped with explicit lazy-group (`%s`).  Hibernate will ignore the lazy-group - this is generally not a good idea for to-one associations as it would lead to 2 separate SQL selects to initialize the association.  This is expected to be improved in future versions of Hibernate")
    void lazyGroupIgnoredForToOne(final String p0, final String p1, final String p2);
}
