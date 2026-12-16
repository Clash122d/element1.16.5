// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryLogging;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public interface SqmTreeTransformationLogger
{
    public static final String LOGGER_NAME = QueryLogging.subLoggerName("sqm.transform");
    public static final Logger LOGGER = Logger.getLogger(SqmTreeTransformationLogger.LOGGER_NAME);
    public static final boolean TRACE_ENABLED = SqmTreeTransformationLogger.LOGGER.isTraceEnabled();
    public static final boolean DEBUG_ENABLED = SqmTreeTransformationLogger.LOGGER.isDebugEnabled();
}
