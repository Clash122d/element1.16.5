// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import org.apache.log4j.NDC;
import java.util.Collections;
import java.util.Map;
import org.apache.log4j.MDC;

public final class Log4jLoggerProvider implements LoggerProvider
{
    @Override
    public Logger getLogger(final String name) {
        return new Log4jLogger("".equals(name) ? "ROOT" : name);
    }
    
    @Override
    public void clearMdc() {
        MDC.clear();
    }
    
    @Override
    public Object getMdc(final String key) {
        return MDC.get(key);
    }
    
    @Override
    public Map<String, Object> getMdcMap() {
        final Map<String, Object> map = MDC.getContext();
        return (map == null) ? Collections.emptyMap() : map;
    }
    
    @Override
    public Object putMdc(final String key, final Object val) {
        try {
            return MDC.get(key);
        }
        finally {
            MDC.put(key, val);
        }
    }
    
    @Override
    public void removeMdc(final String key) {
        MDC.remove(key);
    }
    
    @Override
    public void clearNdc() {
        NDC.remove();
    }
    
    @Override
    public String getNdc() {
        return NDC.get();
    }
    
    @Override
    public int getNdcDepth() {
        return NDC.getDepth();
    }
    
    @Override
    public String peekNdc() {
        return NDC.peek();
    }
    
    @Override
    public String popNdc() {
        return NDC.pop();
    }
    
    @Override
    public void pushNdc(final String message) {
        NDC.push(message);
    }
    
    @Override
    public void setNdcMaxDepth(final int maxDepth) {
        NDC.setMaxDepth(maxDepth);
    }
}
