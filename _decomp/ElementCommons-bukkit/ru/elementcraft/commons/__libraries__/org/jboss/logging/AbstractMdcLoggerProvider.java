// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.util.HashMap;
import java.util.Collections;
import java.util.Map;

abstract class AbstractMdcLoggerProvider extends AbstractLoggerProvider
{
    private final ThreadLocal<Map<String, Object>> mdcMap;
    
    AbstractMdcLoggerProvider() {
        this.mdcMap = new ThreadLocal<Map<String, Object>>();
    }
    
    public void clearMdc() {
        final Map<String, Object> map = this.mdcMap.get();
        if (map != null) {
            map.clear();
        }
    }
    
    public Object getMdc(final String key) {
        return (this.mdcMap.get() == null) ? null : this.mdcMap.get().get(key);
    }
    
    public Map<String, Object> getMdcMap() {
        final Map<String, Object> map = this.mdcMap.get();
        return (map == null) ? Collections.emptyMap() : map;
    }
    
    public Object putMdc(final String key, final Object value) {
        Map<String, Object> map = this.mdcMap.get();
        if (map == null) {
            map = new HashMap<String, Object>();
            this.mdcMap.set(map);
        }
        return map.put(key, value);
    }
    
    public void removeMdc(final String key) {
        final Map<String, Object> map = this.mdcMap.get();
        if (map == null) {
            return;
        }
        map.remove(key);
    }
}
