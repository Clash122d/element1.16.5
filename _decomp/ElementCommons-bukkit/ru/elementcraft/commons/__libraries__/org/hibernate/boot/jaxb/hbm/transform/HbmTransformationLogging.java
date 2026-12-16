// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.transform;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class HbmTransformationLogging
{
    public static final String TRANSFORMATION_LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.boot.jaxb.hbm-transformation";
    public static final Logger TRANSFORMATION_LOGGER;
    public static final boolean TRACE_ENABLED;
    public static final boolean DEBUG_ENABLED;
    
    static {
        TRANSFORMATION_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.boot.jaxb.hbm-transformation");
        TRACE_ENABLED = HbmTransformationLogging.TRANSFORMATION_LOGGER.isTraceEnabled();
        DEBUG_ENABLED = HbmTransformationLogging.TRANSFORMATION_LOGGER.isDebugEnabled();
    }
}
