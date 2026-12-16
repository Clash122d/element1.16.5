// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.util.HashMap;
import java.util.Map;
import org.apache.logging.log4j.ThreadContext;

public final class Log4j2LoggerProvider implements LoggerProvider
{
    @Override
    public Log4j2Logger getLogger(final String name) {
        return new Log4j2Logger(name);
    }
    
    @Override
    public void clearMdc() {
        ThreadContext.clearMap();
    }
    
    @Override
    public Object putMdc(final String key, final Object value) {
        try {
            return ThreadContext.get(key);
        }
        finally {
            ThreadContext.put(key, String.valueOf(value));
        }
    }
    
    @Override
    public Object getMdc(final String key) {
        return ThreadContext.get(key);
    }
    
    @Override
    public void removeMdc(final String key) {
        ThreadContext.remove(key);
    }
    
    @Override
    public Map<String, Object> getMdcMap() {
        return new HashMap<String, Object>(ThreadContext.getImmutableContext());
    }
    
    @Override
    public void clearNdc() {
        ThreadContext.clearStack();
    }
    
    @Override
    public String getNdc() {
        return ThreadContext.peek();
    }
    
    @Override
    public int getNdcDepth() {
        return ThreadContext.getDepth();
    }
    
    @Override
    public String popNdc() {
        return ThreadContext.pop();
    }
    
    @Override
    public String peekNdc() {
        return ThreadContext.peek();
    }
    
    @Override
    public void pushNdc(final String message) {
        ThreadContext.push(message);
    }
    
    @Override
    public void setNdcMaxDepth(final int maxDepth) {
        ThreadContext.trim(maxDepth);
    }
}
