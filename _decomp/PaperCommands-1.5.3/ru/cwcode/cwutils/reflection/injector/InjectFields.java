// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.reflection.injector;

import org.jetbrains.annotations.Nullable;
import java.util.HashMap;

public class InjectFields
{
    HashMap<Class<?>, Object> fields;
    
    public InjectFields(final Object... objects) {
        this.fields = new HashMap<Class<?>, Object>();
        for (final Object object : objects) {
            this.fields.put(object.getClass(), object);
        }
    }
    
    public <T> InjectFields bind(final T object, final Class<T> as) {
        this.fields.put(as, object);
        return this;
    }
    
    @Nullable
    public Object getFieldValue(final Class<?> classInfo) {
        return this.fields.get(classInfo);
    }
}
