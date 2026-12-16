// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.reflect;

import eu.decentsoftware.holograms.api.utils.Log;
import java.lang.reflect.Field;

public class ReflectField<T>
{
    private final Class<?> clazz;
    private final String name;
    private Field field;
    
    public ReflectField(final Class<?> clazz, final String name) {
        this.clazz = clazz;
        this.name = name;
    }
    
    public ReflectField(final Field field) {
        this.field = field;
        this.clazz = field.getDeclaringClass();
        this.name = field.getName();
        this.field.setAccessible(true);
    }
    
    private void init() throws Exception {
        if (this.field == null) {
            try {
                this.field = this.clazz.getDeclaredField(this.name);
            }
            catch (final Exception e) {
                this.field = this.clazz.getField(this.name);
            }
            this.field.setAccessible(true);
        }
    }
    
    public T getValue(final Object object) {
        try {
            this.init();
            return (T)this.field.get(object);
        }
        catch (final Exception e) {
            Log.error("Failed to get field value: %s", e, this.name);
            return null;
        }
    }
    
    public void setValue(final Object object, final Object value) {
        try {
            this.init();
            this.field.set(object, value);
        }
        catch (final Exception e) {
            Log.error("Failed to set field value: %s", e, this.name);
        }
    }
}
