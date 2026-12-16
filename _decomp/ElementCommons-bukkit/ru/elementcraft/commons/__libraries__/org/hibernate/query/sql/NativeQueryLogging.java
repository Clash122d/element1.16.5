// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sql;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryLogging;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class NativeQueryLogging
{
    public static final Logger LOGGER;
    public static final boolean DEBUG_ENABLED;
    public static final boolean TRACE_ENABLED;
    
    static {
        LOGGER = QueryLogging.subLogger("native");
        DEBUG_ENABLED = NativeQueryLogging.LOGGER.isDebugEnabled();
        TRACE_ENABLED = NativeQueryLogging.LOGGER.isTraceEnabled();
    }
}
