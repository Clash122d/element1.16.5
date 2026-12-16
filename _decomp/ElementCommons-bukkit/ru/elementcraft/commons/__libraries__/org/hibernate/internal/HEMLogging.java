// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class HEMLogging
{
    private HEMLogging() {
    }
    
    public static EntityManagerMessageLogger messageLogger(final Class<?> classNeedingLogging) {
        return messageLogger(classNeedingLogging.getName());
    }
    
    public static EntityManagerMessageLogger messageLogger(final String loggerName) {
        return Logger.getMessageLogger(EntityManagerMessageLogger.class, loggerName);
    }
    
    public static Logger logger(final Class<?> classNeedingLogging) {
        return Logger.getLogger(classNeedingLogging);
    }
    
    public static Logger logger(final String loggerName) {
        return Logger.getLogger(loggerName);
    }
}
