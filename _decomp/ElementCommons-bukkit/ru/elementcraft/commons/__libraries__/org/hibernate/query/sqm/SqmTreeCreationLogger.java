// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryLogging;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public interface SqmTreeCreationLogger
{
    public static final String LOGGER_NAME = QueryLogging.subLoggerName("sqm.creation");
    public static final Logger LOGGER = Logger.getLogger(SqmTreeCreationLogger.LOGGER_NAME);
    public static final boolean TRACE_ENABLED = SqmTreeCreationLogger.LOGGER.isTraceEnabled();
    public static final boolean DEBUG_ENABLED = SqmTreeCreationLogger.LOGGER.isDebugEnabled();
}
