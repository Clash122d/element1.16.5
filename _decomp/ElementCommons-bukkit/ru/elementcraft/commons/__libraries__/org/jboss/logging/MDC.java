// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.util.Map;

public final class MDC
{
    private MDC() {
    }
    
    public static Object put(final String key, final Object val) {
        return LoggerProviders.PROVIDER.putMdc(key, val);
    }
    
    public static Object get(final String key) {
        return LoggerProviders.PROVIDER.getMdc(key);
    }
    
    public static void remove(final String key) {
        LoggerProviders.PROVIDER.removeMdc(key);
    }
    
    public static Map<String, Object> getMap() {
        return LoggerProviders.PROVIDER.getMdcMap();
    }
    
    public static void clear() {
        LoggerProviders.PROVIDER.clearMdc();
    }
}
