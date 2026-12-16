// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.util.LinkedHashMap;
import java.util.Collections;
import java.util.Map;
import org.slf4j.MDC;
import org.slf4j.spi.LocationAwareLogger;
import org.slf4j.LoggerFactory;

public final class Slf4jLoggerProvider extends AbstractLoggerProvider implements LoggerProvider
{
    @Override
    public Logger getLogger(final String name) {
        final org.slf4j.Logger l = LoggerFactory.getLogger(name);
        if (l instanceof LocationAwareLogger) {
            return new Slf4jLocationAwareLogger(name, (LocationAwareLogger)l);
        }
        return new Slf4jLogger(name, l);
    }
    
    @Override
    public void clearMdc() {
        MDC.clear();
    }
    
    @Override
    public Object putMdc(final String key, final Object value) {
        try {
            return MDC.get(key);
        }
        finally {
            if (value == null) {
                MDC.remove(key);
            }
            else {
                MDC.put(key, String.valueOf(value));
            }
        }
    }
    
    @Override
    public Object getMdc(final String key) {
        return MDC.get(key);
    }
    
    @Override
    public void removeMdc(final String key) {
        MDC.remove(key);
    }
    
    @Override
    public Map<String, Object> getMdcMap() {
        final Map<String, String> copy = MDC.getCopyOfContextMap();
        return (copy == null) ? Collections.emptyMap() : new LinkedHashMap<String, Object>(copy);
    }
}
