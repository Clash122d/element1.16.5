// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.reflect;

import java.lang.reflect.InvocationTargetException;
import eu.decentsoftware.holograms.api.utils.Log;
import java.lang.reflect.Constructor;

public class ReflectConstructor
{
    private final Class<?> clazz;
    private final Class<?>[] parameterTypes;
    private Constructor<?> constructor;
    
    public ReflectConstructor(final Class<?> clazz, final Class<?>... parameterTypes) {
        this.clazz = clazz;
        this.parameterTypes = parameterTypes;
    }
    
    private void init() {
        if (this.constructor != null) {
            return;
        }
        try {
            (this.constructor = this.clazz.getDeclaredConstructor(this.parameterTypes)).setAccessible(true);
        }
        catch (final NoSuchMethodException e) {
            Log.error("Failed to find constructor for class %s with parameter types %s", e, this.clazz.getName(), this.parameterTypesToString());
        }
    }
    
    public <T> T newInstance(final Object... args) {
        this.init();
        Object object = null;
        try {
            object = this.constructor.newInstance(args);
        }
        catch (final IllegalAccessException | InvocationTargetException | InstantiationException e) {
            Log.error("Failed to create new instance of class %s with parameter types %s", e, this.clazz.getName(), this.parameterTypesToString());
        }
        return (T)((object == null) ? null : object);
    }
    
    private String parameterTypesToString() {
        final StringBuilder builder = new StringBuilder();
        for (final Class<?> parameterType : this.parameterTypes) {
            builder.append(parameterType.getName()).append(", ");
        }
        return builder.toString();
    }
}
