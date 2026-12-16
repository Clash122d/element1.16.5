// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.app;

import java.util.HashMap;
import java.util.Map;

public abstract class Application
{
    private final Map<Class<?>, Object> facadeMapping;
    
    public Application() {
        this.facadeMapping = new HashMap<Class<?>, Object>();
    }
    
    protected final <T, U extends T> T registerFacade(final Class<T> clazz, final U t) {
        final Object obj = this.facadeMapping.put(clazz, t);
        if (obj != null && !clazz.isAssignableFrom(obj.getClass())) {
            throw new IllegalStateException("Previous facade value did not conform to type restriction!");
        }
        return (T)obj;
    }
    
    public final <T> T getFacade(final Class<T> clazz) {
        final Object obj = this.facadeMapping.get(clazz);
        if (obj == null) {
            return null;
        }
        if (!clazz.isAssignableFrom(obj.getClass())) {
            throw new IllegalStateException("Current facade value does not conform to type restriction!");
        }
        return (T)obj;
    }
    
    public boolean start() {
        return false;
    }
    
    public boolean stop() {
        return false;
    }
}
